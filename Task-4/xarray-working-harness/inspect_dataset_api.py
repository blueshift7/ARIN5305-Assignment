"""
Harness tool: Fast AST inspector to locate methods/properties in xarray source files without full file reads.
"""
import ast
import sys
from pathlib import Path

def inspect_file(filepath: str, class_name: str = "Dataset"):
    path = Path(filepath)
    if not path.is_file():
        print(f"Error: {filepath} not found.")
        return
    tree = ast.parse(path.read_text(encoding="utf-8"))
    for node in ast.walk(tree):
        if isinstance(node, ast.ClassDef) and node.name == class_name:
            methods = [n.name for n in node.body if isinstance(n, (ast.FunctionDef, ast.AsyncFunctionDef))]
            properties = [n.name for n in node.body if isinstance(n, ast.FunctionDef) and any(
                isinstance(d, ast.Name) and d.id == "property" for d in n.decorator_list
            )]
            print(f"Class: {class_name} in {filepath}")
            print(f"  Properties ({len(properties)}): {', '.join(properties[:10])} ...")
            print(f"  Methods ({len(methods)}): {', '.join(methods[:15])} ...")
            return
    print(f"Class {class_name} not found in {filepath}")

if __name__ == "__main__":
    target_class = sys.argv[1] if len(sys.argv) > 1 else "Dataset"
    inspect_file("xarray/core/dataset.py", target_class)