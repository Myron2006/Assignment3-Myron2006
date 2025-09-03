rootProject.name = "SillyMethods"
include("src:test:edu.bsu.cs")
findProject(":src:test:edu.bsu.cs")?.name = "edu.bsu.cs"
