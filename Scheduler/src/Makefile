SRCS := $(shell find ./com/enigma/scheduler -name "*.java")
PARTITION_CLASSPATH=../../../lib/log4j-1.2.17.jar:../../../dist/Data.jar:../../../dist/BoUtilities.jar:../../../lib/jackson-core-2.15.4.jar:../../../lib/jackson-databind-2.15.4.jar:../../../lib/jackson-annotations-2.15.4.jar:../../../lib/httpcore-4.4.16.jar:../../../lib/httpclient-4.5.14.jar
PARTITION_CLASSPATH_LIB=./lib/log4j-1.2.17.jar ./dist/Data.jar ./dist/BoUtilities.jar ./lib/jackson-core-2.15.4.jar ./lib/jackson-databind-2.15.4.jar ./lib/jackson-annotations-2.15.4.jar ./lib/httpcore-4.4.16.jar ./lib/httpclient-4.5.14.jar .

all:
	@echo Compiling Reporter application... 
	open_javac -cp ${PARTITION_CLASSPATH} ${SRCS}
	@echo "Manifest-Version: 1.0" > Manifest.txt
	@echo "Class-Path: ${PARTITION_CLASSPATH_LIB}" >> Manifest.txt
	@echo "Main-Class: com.enigma.scheduler.MainSchedule" >> Manifest.txt
	@echo "" >> Manifest.txt
	open_jar -cfm /bo/ice_custom/apps/ice_bo_factura_venta/dist/Scheduler.jar Manifest.txt -C . com/enigma/scheduler
	@echo scheduler application compilation finished.
	
clean:
	@echo Cleaning scheduler application files...
	find . -name "*.class" -print -exec rm {} \;
	rm -f /bo/ice_custom/apps/ice_bo_factura_venta/dist/Scheduler.jar
	rm -f Manifest.txt
	@echo scheduler application cleaned.
	