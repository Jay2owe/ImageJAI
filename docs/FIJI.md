# AI Assistant

Turn an image-processing request into repeatable steps.

[Run in Fiji](#run-in-fiji) | [Read and save results](#read-and-save-results) | [Worked example](#worked-example) | [Automation](#automation) | [Numerical results and CSV](Analysis.md)

## Install

In Fiji open **Help > Update... > Manage update sites**. Enable the site at `https://sites.imagej.net/ImageJ-AI/` or add it with **Add unlisted site**. Apply changes and restart Fiji. Check for **Plugins > AI Assistant**.

## Prepare your data

Use a public sample image. Check the folder privacy setting and model destination before sharing image information with an assistant.

## Run in Fiji

1. Open **Plugins > AI Assistant**.
2. Choose a configured provider under Settings > Models & Agents.
3. Ask for one change at a time. Inspect the proposed action and the active window before continuing.

## Settings

Standard is the initial privacy setting. Pseudonymised masks supported identifiers. On-premises limits the available providers. Use an approved local setup for restricted material.

## Read and save results

Inspect the changed image and any Results table separately. Save a copy as TIFF and export measurements from the Results window. Save the session macro for repeat processing.

## Worked example

Open Fiji's Blobs sample. Ask 'Apply a Gaussian blur with sigma 3'. Compare the softened edges against an untouched copy and inspect the recorded blur setting.

### Example output

The word `practice` is the returned string. Time varies across runs. This tests local execution only. A macro that writes to Results can also populate the captured table.

| Output | Milliseconds |
| --- | --- |
| practice | 41 |

[Reproduce this table with the practice script](Analysis.md#worked-example).

## Automation

[Run a self-contained Groovy example and export measurements](Analysis.md).

Ask the assistant to save the successful steps as a macro. Review the commands and replay them on a fresh sample in the Fiji macro editor. There is no documented single macro call for reproducing a conversation. See the [assistant guide](USER_GUIDE.md).

## Troubleshooting

If a provider disappears, check folder privacy and local availability before changing any privacy controls.

## Command reference

- **Plugins > AI Assistant**
