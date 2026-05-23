
#
echo ">> Replace the jakarta with the javax... to support Spring Boot 2.7 on Tomcat 9.x..."
if [[ $1 == "" ]] ; then
	echo "There needs to be an arg on the cmd_line."
	echo ""
fi

if [[ -f $1 ]] ; then
	echo ">> replace the jakarta... "
	cp $1 $1_migrated
	sed -i 's/jakarta/javax/g' $1
	echo ""

	grep -n jakarta $1
fi

