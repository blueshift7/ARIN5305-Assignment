# Agent Guidelines for xarray Feature Development

## Runtime Environment
- Always execute commands using the project's dedicated conda environment: `G:\software\anaconda\envs\arin-stage3\python.exe` (or activate `arin-stage3`).
- Do not use system Python 3.12/NumPy 2.x which breaks with older xarray checkouts.

## Architecture Map
- `xarray/core/dataset.py`: Defines `Dataset`, coordinates mapping, variable views (`DatasetCoordinates`, `DataVariables`), and property definitions.
- `xarray/core/variable.py`: Contains `Variable` serialization logic and underlying data storage (`_data` vs `values`).

## Verification Workflow
- Use `python run_feature_tests.py` to quickly run regression and feature unit tests without executing the entire 1300+ test suite.
- Ensure all public APIs retain backward compatibility.