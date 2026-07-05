# EcoShop Benchmark: Cross-Platform Framework Performance Dataset

## Overview
Replication package for "Comparative Performance Evaluation of Modern 
Cross-Platform Mobile Development Frameworks".

## Device Under Test
- Samsung Galaxy M35 5G (SM-M356B/DS)
- Android 16, One UI 8.5
- Exynos 1380, 6GB RAM, 128GB storage

## Framework Versions
- Compose Multiplatform: 1.7.x
- Kotlin Multiplatform: 2.0.x  
- Flutter: 3.24.x
- React Native: 0.75.x (Hermes enabled)

## How to Replicate
1. Clone this repository
2. Install framework-specific tooling (see /apps/*/README.md)
3. Build release APKs: `./scripts/build-all.sh`
4. Run UIAutomator: `./scripts/run-benchmark.sh`
5. Process results: `python3 scripts/analyze.py`

## Data
- `/data/`: 30 iterations × 4 frameworks = 120 raw data files
- `/data/`: Statistical summaries (mean, std, CV, etc.)
- `/figures/`: Publication-quality charts with source code

## Citation

If you use this dataset or code in your research, please cite:

**IEEE:**
A. Gupta, "EcoShop Benchmark: Cross-Platform Framework Performance Dataset," 
GitHub Repository, 2026. [Online]. Available: https://github.com/Akash616/EcoShop-Benchmark

**BibTeX:**
@misc{sharma2026ecoshop,
  author = {Gupta, Akash},
  title = {EcoShop Benchmark: Cross-Platform Framework Performance Dataset},
  year = {2026},
  howpublished = {\url{https://github.com/Akash616/EcoShop-Benchmark}}
}
