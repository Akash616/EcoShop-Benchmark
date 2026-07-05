import subprocess
import re
import time
import pandas as pd

# ==========================
# Configuration
# ==========================

PACKAGE_NAME = "io.akash.ecoshopcmp"
ACTIVITY_NAME = ".MainActivity"

# PACKAGE_NAME = input("Enter package name: ")
# ACTIVITY_NAME = input("Enter activity name: ")

RUNS = 30

results = []

print("=" * 50)
print("EcoShop Launch Time Benchmark")
print("=" * 50)

for run in range(1, RUNS + 1):

    print(f"\nRun {run}/{RUNS}")

    # Force stop app
    subprocess.run(
        f"adb shell am force-stop {PACKAGE_NAME}",
        shell=True,
        capture_output=True,
        text=True
    )

    time.sleep(2)

    # Launch app
    command = f"adb shell am start -W {PACKAGE_NAME}/{ACTIVITY_NAME}"

    output = subprocess.run(
        command,
        shell=True,
        capture_output=True,
        text=True
    ).stdout

    print(output)

    launch_state = re.search(r"LaunchState:\s*(\w+)", output)
    total_time = re.search(r"TotalTime:\s*(\d+)", output)
    wait_time = re.search(r"WaitTime:\s*(\d+)", output)

    results.append({
        "Run": run,
        "LaunchState": launch_state.group(1) if launch_state else "",
        "TotalTime(ms)": int(total_time.group(1)) if total_time else None,
        "WaitTime(ms)": int(wait_time.group(1)) if wait_time else None
    })

    time.sleep(2)

# ==========================
# Save CSV
# ==========================

df = pd.DataFrame(results)

df.to_csv("launch_time_cmp.csv", index=False)

print("\nBenchmark Completed Successfully!")

print("\nResults:")
print(df)

print("\nStatistics")
print("-----------------------------")
print(f"Average Total Time : {df['TotalTime(ms)'].mean():.2f} ms")
print(f"Minimum Total Time : {df['TotalTime(ms)'].min()} ms")
print(f"Maximum Total Time : {df['TotalTime(ms)'].max()} ms")
print(f"Standard Deviation : {df['TotalTime(ms)'].std():.2f} ms")