scalaVersion := "2.13.12"

libraryDependencies += "org.chipsalliance" %% "chisel" % "5.1.0"
libraryDependencies += "edu.berkeley.cs" %% "chiseltest" % "5.0.2" % "test"

addCompilerPlugin("org.chipsalliance" % "chisel-plugin" % "5.1.0" cross CrossVersion.full)