SRCS := $(shell find ./com/enigma/orquestrator -name "*.java")
PARTITION_CLASSPATH=../../../lib/log4j-1.2.17.jar:../../../lib/ojdbc8.jar:../../../dist/Data.jar:../../../dist/BoUtilities.jar:../../../dist/DbConnectionManager.jar:../../../dist/WSConsumer.jar:../../../dist/Scheduler.jar:../../../dist/EmailDispatch.jar
PARTITION_CLASSPATH_LIB=./lib/log4j-1.2.17.jar ./lib/ojdbc8.jar ./dist/Data.jar ./dist/BoUtilities.jar ./dist/DbConnectionManager.jar ./dist/WSConsumer.jar ./dist/Scheduler.jar ./dist/EmailDispatch.jar .

all:
	@echo Compiling Reporter application... 
	open_javac -cp ${PARTITION_CLASSPATH} ${SRCS}
	@echo "Manifest-Version: 1.0" > Manifest.txt
	@echo "Class-Path: ${PARTITION_CLASSPATH_LIB}" >> Manifest.txt
	@echo "Main-Class: com.enigma.orquestrator.Main" >> Manifest.txt
	@echo "" >> Manifest.txt
	open_jar -cfm /bo/ice_custom/apps/ice_bo_factura_venta/dist/OrquestratorFV.jar Manifest.txt -C . com/enigma/orquestrator
	@echo orquestrator application compilation finished.
	
clean:
	@echo Cleaning orquestrator application files...
	find . -name "*.class" -print -exec rm {} \;
	rm -f /bo/ice_custom/apps/ice_bo_factura_venta/dist/OrquestratorFV.jar
	rm -f Manifest.txt
	@echo orquestrator application cleaned.
	