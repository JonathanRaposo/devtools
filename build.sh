#!/bin/bash
set -e

# Create the necessary directories
mkdir -p build/classes build/fatjar

# Clean the staging directory
rm -rf build/fatjar/*

# Compile DevTools source files
javac -cp "lib/*" -d build/classes $(find src -name "*.java")

# Copy DevTools classes into the staging directory
cp -R build/classes/. build/fatjar/

# Extract dependencies
cd build/fatjar

for file in ../../lib/*.jar; do 
    jar xf "$file"
done

cd ../..

# Remove conflicting module descriptor and old manifest
rm -f build/fatjar/module-info.class
rm -f build/fatjar/META-INF/MANIFEST.MF

# Create the final DevTools JAR
jar -cf devtools-0.1.0.jar -C build/fatjar .