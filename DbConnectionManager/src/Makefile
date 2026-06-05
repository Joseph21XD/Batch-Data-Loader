SRCS := $(shell find ./com/enigma/dbConnectionManager -name "*.java")
PARTITION_CLASSPATH=../../../lib/log4j-1.2.17.jar:../../../lib/ojdbc8.jar:../../../lib/HikariCP-3.4.5.jar:../../../dist/Data.jar:../../../dist/BoUtilities.jar
PARTITION_CLASSPATH_LIB=./lib/log4j-1.2.17.jar ./lib/ojdbc8.jar ./lib/HikariCP-3.4.5.jar ./dist/Data.jar ./dist/BoUtilities.jar .

all:
	@echo Compiling Reporter application... 
	open_javac -cp ${PARTITION_CLASSPATH} ${SRCS}
	@echo "Manifest-Version: 1.0" > Manifest.txt
	@echo "Class-Path: ${PARTITION_CLASSPATH_LIB}" >> Manifest.txt
	@echo "Main-Class: com.enigma.dbConnectionManager.MainDB" >> Manifest.txt
	@echo "" >> Manifest.txt
	open_jar -cfm /bo/ice_custom/apps/ice_bo_factura_venta/dist/DbConnectionManager.jar Manifest.txt -C . com/enigma/dbConnectionManager
	@echo dbConnectionManager application compilation finished.
	
clean:
	@echo Cleaning dbConnectionManager application files...
	find . -name "*.class" -print -exec rm {} \;
	rm -f /bo/ice_custom/apps/ice_bo_factura_venta/dist/DbConnectionManager.jar
	rm -f Manifest.txt
	@echo dbConnectionManager application cleaned.
	