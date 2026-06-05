SRCS := $(shell find ./com/enigma/emailDispatch -name "*.java")
PARTITION_CLASSPATH=../../../lib/log4j-1.2.17.jar:../../../lib/java-mail-1.4.jar:../../../dist/Data.jar:../../../dist/BoUtilities.jar
PARTITION_CLASSPATH_LIB=./lib/log4j-1.2.17.jar ./lib/java-mail-1.4.jar ./dist/Data.jar ./dist/BoUtilities.jar .

all:
	@echo Compiling Reporter application... 
	open_javac -cp ${PARTITION_CLASSPATH} ${SRCS}
	@echo "Manifest-Version: 1.0" > Manifest.txt
	@echo "Class-Path: ${PARTITION_CLASSPATH_LIB}" >> Manifest.txt
	@echo "Main-Class: com.enigma.emailDispatch.MainEmail" >> Manifest.txt
	@echo "" >> Manifest.txt
	open_jar -cfm /bo/ice_custom/apps/ice_bo_factura_venta/dist/EmailDispatch.jar Manifest.txt -C . com/enigma/emailDispatch
	@echo emailDispatch application compilation finished.
	
clean:
	@echo Cleaning emailDispatch application files...
	find . -name "*.class" -print -exec rm {} \;
	rm -f /bo/ice_custom/apps/ice_bo_factura_venta/dist/EmailDispatch.jar
	rm -f Manifest.txt
	@echo emailDispatch application cleaned.
	