SRCS := $(shell find ./com/enigma/boUtilities -name "*.java")
PARTITION_CLASSPATH=../../../lib/log4j-1.2.17.jar:../../../dist/Data.jar:../../../lib/jackson-core-2.15.4.jar:../../../lib/jackson-databind-2.15.4.jar:../../../lib/jackson-annotations-2.15.4.jar
PARTITION_CLASSPATH_LIB=./lib/log4j-1.2.17.jar ./dist/Data.jar ./lib/jackson-core-2.15.4.jar ./lib/jackson-databind-2.15.4.jar ./lib/jackson-annotations-2.15.4.jar .

all:
	@echo Compiling Reporter application... 
	open_javac -cp ${PARTITION_CLASSPATH} ${SRCS}
	@echo "Manifest-Version: 1.0" > Manifest.txt
	@echo "Class-Path: ${PARTITION_CLASSPATH_LIB}" >> Manifest.txt
	@echo "Main-Class: com.enigma.boUtilities.MainUtilities" >> Manifest.txt
	@echo "" >> Manifest.txt
	open_jar -cfm /bo/ice_custom/apps/ice_bo_factura_venta/dist/BoUtilities.jar Manifest.txt -C . com/enigma/boUtilities
	@echo BoUtilities application compilation finished.
	
clean:
	@echo Cleaning BoUtilities application files...
	find . -name "*.class" -print -exec rm {} \;
	rm -f /bo/ice_custom/apps/ice_bo_factura_venta/dist/BoUtilities.jar
	rm -f Manifest.txt
	@echo BoUtilities application cleaned.
	