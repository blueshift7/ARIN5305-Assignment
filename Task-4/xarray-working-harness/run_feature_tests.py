"""
Harness script: Run focused regression & dictionary tests for xarray feature implementation.
"""
import subprocess
import sys

def main():
    test_targets = [
        "xarray/tests/test_dataset.py::TestDataset::test_to_and_from_dict",
        "xarray/tests/test_dataarray.py::TestDataArray::test_to_and_from_dict",
        "xarray/tests/test_dataset.py::TestDataset::test_constructor_with_coords",
    ]
    cmd = [sys.executable, "-m", "pytest", "-q"] + test_targets
    print(f"Running focused tests: {' '.join(cmd)}")
    res = subprocess.run(cmd)
    sys.exit(res.returncode)

if __name__ == "__main__":
    main()