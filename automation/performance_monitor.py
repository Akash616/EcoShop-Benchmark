import subprocess
import time
import re
import pandas as pd

# ==========================
# Configuration
# ==========================

PACKAGE_NAME = "com.ecoshoprn"

SAMPLE_INTERVAL = 1      # seconds
DURATION = 120           # seconds

results = []

print("=" * 60)
print("Performance Monitor")
print("=" * 60)

# --------------------------
# Find App PID
# --------------------------

pid_result = subprocess.run(
    f"adb shell pidof {PACKAGE_NAME}",
    shell=True,
    capture_output=True,
    text=True
)

PID = pid_result.stdout.strip()

if PID == "":
    print("App is not running!")
    exit()

print(f"PID : {PID}")
print()

# --------------------------
# Start Sampling
# --------------------------

for second in range(DURATION):

    # ----------------------
    # CPU
    # ----------------------

    cpu_output = subprocess.run(
        f'adb shell top -b -n 1 | findstr {PID}',
        shell=True,
        capture_output=True,
        text=True
    ).stdout

    cpu = 0.0

    parts = cpu_output.split()

    if len(parts) >= 9:
        try:
            cpu = float(parts[8])
        except:
            cpu = 0.0

    # ----------------------
    # Memory
    # ----------------------

    mem_output = subprocess.run(
        f"adb shell dumpsys meminfo {PACKAGE_NAME}",
        shell=True,
        capture_output=True,
        text=True
    ).stdout

    mem_match = re.search(r'TOTAL PSS:\s+([\d,]+)', mem_output)

    memory = 0

    if mem_match:
        memory = int(
            mem_match.group(1).replace(",", "")
        ) / 1024

    print(
        f"{second+1:03d} | CPU: {cpu:.1f}% | Memory: {memory:.2f} MB"
    )

    results.append({
        "Second": second + 1,
        "CPU (%)": cpu,
        "Memory (MB)": round(memory, 2)
    })

    time.sleep(SAMPLE_INTERVAL)

# --------------------------
# Save CSV
# --------------------------

df = pd.DataFrame(results)

df.to_csv("performance_rn.csv", index=False)

print("\nSaved -> performance_rn.csv")

print("\nStatistics")
print("--------------------------------------")

print(f"Average CPU       : {df['CPU (%)'].mean():.2f} %")
print(f"Peak CPU          : {df['CPU (%)'].max():.2f} %")

print()

print(f"Average Memory    : {df['Memory (MB)'].mean():.2f} MB")
print(f"Peak Memory       : {df['Memory (MB)'].max():.2f} MB")