def analyze(macro) {
    def result = new imagejai.engine.CommandEngine().executeMacro(macro)
    if (!result.isSuccess()) throw new IllegalStateException(result.getError())
    def table = new ij.measure.ResultsTable()
    table.incrementCounter()
    table.addValue("Output", result.getOutput())
    table.addValue("Milliseconds", result.getExecutionTimeMs())
    return [result: result, table: table]
}



def run = analyze('return "practice";')
def result = run.result
def table = run.table
println table.size()
if (table.size()) println table.getRowAsString(0)
// Uncomment to display or export. Choose an unused filename.
// table.show("Measurements")
// table.saveAs(new File(System.getProperty("user.home"), "measurements.csv").path)
def output = System.getProperty("practice.csv")
if (output) table.saveAs(output)
return table
