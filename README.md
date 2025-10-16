Metro Route Optimizer — Java (JavaFX) GUI
========================================

This project is a full Java reimplementation of the "Metro Route Optimiser" backend plus a simple JavaFX GUI.
It includes:
- metro.model.{Station,Edge}
- metro.data.MetroData (sample network)
- metro.alg.RouteCalculator (Dijkstra + utilities)
- metro.ui.MainApp (JavaFX GUI)
- pom.xml (Maven build file)
- run.sh (helper to run)

How to build & run (requires Java 17+ and Maven)
1. mvn clean package
2. mvn javafx:run
or run with the run.sh script: ./run.sh

Note: If you prefer Gradle or an IDE project (IntelliJ/Eclipse), import the pom.xml into your IDE.
