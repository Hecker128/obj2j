#/bin/sh

if javac Main.java -d bin; then
	echo COMPILATION FINISHED
	echo --------------------
	java -cp bin Main input-example.obj
	echo --------------------
else
	echo COMPILATION FAILED
fi
