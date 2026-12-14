# AI Assistant | Run a local macro and capture its output

[Use the Fiji interface](FIJI.md) | [Arguments](#arguments) | [Result object](#result-object) | [Worked example](#worked-example) | [Export CSV](#export-csv)

## Quick example

[Install the plugin](FIJI.md#install). [Download Practice.groovy](https://raw.githubusercontent.com/Jay2owe/ImageJAI/main/demo/Practice.groovy) with **Save link as**. Open the file in the Fiji Script Editor, select **Language > Groovy** and click **Run**. The script creates its own input and prints the row count and first row. It requires no plots.

The script defines `analyze(macro)`. To change settings, edit its opening lines. This is the complete wrapper around the plugin call.

```groovy
def analyze(macro) {
    def result = new imagejai.engine.CommandEngine().executeMacro(macro)
    if (!result.isSuccess()) throw new IllegalStateException(result.getError())
    def table = new ij.measure.ResultsTable()
    table.incrementCounter()
    table.addValue("Output", result.getOutput())
    table.addValue("Milliseconds", result.getExecutionTimeMs())
    return [result: result, table: table]
}
```

## Arguments

These are the settings used in this example. Optional alternatives are marked separately.

| Input or setting | Meaning |
| --- | --- |
| `macro` | Trusted ImageJ macro source as a string. The example only returns text. |
| `executeMacro(macro)` | Local execution with the standard 30 second timeout. No model, network request or open image is needed for this example. |

## Result object

`run.table` is an ImageJ ResultsTable ready for export. It has **1 rows** in this run. `run.result` holds the plugin output, including details outside the table. The following names apply to `r = run.result` unless stated otherwise. Optional outputs may be empty or unavailable.

| Member | Meaning |
| --- | --- |
| `isSuccess(), getError()` | Execution status and diagnostic text. The wrapper raises an exception for failure. |
| `getOutput()` | Text returned by the macro. |
| `getResultsTable()` | Captured Results data, separate from the example summary. |
| `isResultsTableTruncated()` | True when the captured table is incomplete. |
| `getResultsTableOriginalBytes(), getResultsTableReturnedBytes()` | Table byte counts before and after limiting. |
| `getResultsTableTotalRows(), getResultsTableReturnedRows()` | Compare to find omitted rows. |
| `getNewImages()` | Images created during execution. |
| `getExecutionTimeMs()` | Elapsed milliseconds. |

## Accessing results

Insert these lines immediately after `def run = analyze('return "practice";')` in [the script](../demo/Practice.groovy). Row indices start at zero. Use the exact column heading, including spaces and units.

```groovy
def r = run.result
println r.getOutput()
println r.isResultsTableTruncated()
println run.table.getHeadings()
if (run.table.size()) {
    println run.table.getValue("Milliseconds", 0)
}
```

## Worked example

The word `practice` is the returned string. Time varies across runs. This tests local execution only. A macro that writes to Results can also populate the captured table.

Selected columns from the practice CSV. For longer tables the first two rows and last row are shown.

| Output | Milliseconds |
| --- | --- |
| practice | 36 |

To inspect all rows, uncomment `table.show("Measurements")` in the script.

## Export CSV

Insert this after the analysis call. The temporary filename prevents overwriting earlier results. The printed path identifies the saved file.

```groovy
def csv = File.createTempFile("measurements-", ".csv", new File(System.getProperty("user.home")))
run.table.saveAs(csv.path)
println csv.path
```

## Use your own data

Save the downloaded script in your home folder. In a **new** Groovy script, load its method without running the practice input. Replace the text with your trusted macro.

```groovy
def script = new GroovyShell(this.class.classLoader).parse(new File(System.getProperty("user.home"), "Practice.groovy"))

def run = script.analyze('return "practice";')
def r = run.result
println run.table.size()
```

## Troubleshooting

A successful text return can have an empty Results capture. Check the output string first. Only run macros you trust.
