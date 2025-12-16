public class Main {
    public static void main(String[] args) {
        try { // used to run a risky code
    java.nio.file.Path path = java.nio.file.Paths.get("sample_data.csv");// means try to open file named data.csv
    java.util.List<String> lines = java.nio.file.Files.readAllLines(path);// reads each line as a string and stores inside List<String> 

    for (String line : lines) {
        System.out.println(line);
    }
    
    java.util.List<Integer> xValues = new java.util.ArrayList<>();
java.util.List<Integer> yValues = new java.util.ArrayList<>();

for (int i = 1; i < lines.size(); i++) {  // skip header "x,y"
    String line = lines.get(i);

    String[] parts = line.split(",");  // "10,3" -> ["10", "3"]

    int x = Integer.parseInt(parts[0]);
    int y = Integer.parseInt(parts[1]);// this line adds string of index 1 into integer

    xValues.add(x);
    yValues.add(y);
}

System.out.println("X values: " + xValues);
System.out.println("Y values: " + yValues);

// Compute sums and means for X and Y 
int sumX = 0;
int sumY = 0;

for (int x : xValues) sumX += x;
for (int y : yValues) sumY += y;

double meanX = (double) sumX / xValues.size();
double meanY = (double) sumY / yValues.size();

System.out.println("Mean X = " + meanX);
System.out.println("Mean Y = " + meanY);

//  Filtering (example: keep values >= 20) for both X and Y
java.util.List<Integer> filteredX = new java.util.ArrayList<>();
java.util.List<Integer> filteredY = new java.util.ArrayList<>();

for (int x : xValues) {
    if (x >= 20) filteredX.add(x);
}
for (int y : yValues) {
    if (y >= 20) filteredY.add(y);
}

System.out.println("Filtered X (>=20): " + filteredX);
System.out.println("Filtered Y (>=20): " + filteredY);

// ---- Population variance for X and Y ----
double varianceSumX = 0;
double varianceSumY = 0;

for (int x : xValues) {
    double dx = x - meanX;
    varianceSumX += dx * dx;
}

for (int y : yValues) {
    double dy = y - meanY;
    varianceSumY += dy * dy;
}

double varianceX = varianceSumX / xValues.size(); // divide by N
double varianceY = varianceSumY / yValues.size();

System.out.println("Population Variance X = " + varianceX);
System.out.println("Population Variance Y = " + varianceY);

//  Population covariance (X,Y) 
double covSum = 0;
for (int i = 0; i < xValues.size(); i++) {
    double dx = xValues.get(i) - meanX;
    double dy = yValues.get(i) - meanY;
    covSum += dx * dy;
}
double covariance = covSum / xValues.size(); // population covariance
System.out.println("Population Covariance (X,Y) = " + covariance);

// ---- Regression slope as per your formula: slope = Σ(x·y) / Σ(x²) ----
double sumXY = 0;
double sumX2 = 0;
for (int i = 0; i < xValues.size(); i++) {
    double x = xValues.get(i);
    double y = yValues.get(i);
    sumXY += x * y;    // Σ x·y
    sumX2 += x * x;    // Σ x²
}
double slope = sumXY / sumX2; // regression through origin per your formula
System.out.println("Regression slope (Σx·y / Σx²) = " + slope);

} catch (Exception e) { // if anything go wrong ,print an error message. 
    System.out.println("Error reading file: " + e.getMessage());
}
    }
   
}
