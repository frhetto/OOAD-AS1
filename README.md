# OOAD-AS1
### CSCI-3612-20966
### Nijat Alisoy 17366
---

## Assignment Overview

This project implements a Java program that generates random numbers using
different built-in Java random number generators and analyzes the generated
data using basic descriptive statistics.

The program compares the behavior of different random number generators as
the sample size increases.

---

## Random Number Generators Used

The program generates random double values in the range **[0, 1)** using:

1. java.util.Random
2. Math.random()
3. java.util.concurrent.ThreadLocalRandom

---

## Statistics Calculated

For each generated dataset, the following statistics are calculated:

- Number of elements (n)
- Mean
- Sample standard deviation
- Minimum value
- Maximum value

As the sample size increases:
- Minimum should approach 0
- Maximum should approach 1
- Mean should approach 0.5
- Sample standard deviation should approach approximately 0.29

---

## Program Structure

The program consists of **one Java class only**:

### Generator.java

This class includes the following methods:

- `populate(int n, int randNumGen)` 
  Generates n random values using the selected random number generator.

- `statistics(ArrayList<Double> randomValues)`  
  Calculates and returns the statistics in the order:  
  [n, mean, stddev, min, max]

- ``display(ArrayList<Double> results, boolean headerOn)``
  Displays the results in a formatted table in the console.

- `execute()`  
  Runs all combinations of sample sizes and random number generators
  (3 sample sizes × 3 generators = 9 outputs).

- `main(String[] args)`  
  Minimal main method that creates a `Generator` object and calls `execute()`.

---

## How to Compile

Make sure you are in the directory containing `Generator.java`, then run:

```bash
javac Generator.java

java Generator
```

## The output should look something like:
````
Generator: java.util.Random | n = 10
n            mean         std dev      min          max
------------------------------------------------------------    
10           0.474337     0.274880     0.042548     0.920823    

Generator: Math.random() | n = 10
10           0.577585     0.305677     0.001691     0.987985    

Generator: ThreadLocalRandom | n = 10
10           0.540291     0.238386     0.213816     0.863747   
````
## And include results for other sample sizes


### **Disclaimer:**

**For educational use only.**