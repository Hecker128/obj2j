@javac Main.java -d bin
@if %errorlevel% neq 0 (
	echo COMPILATION FAILED
	exit -b %errorlevel%
)
@echo COMPILATION FINISHED
@echo --------------------
@java -cp bin Main input-example.obj
@echo --------------------
