clear

echo "<< curl application enpoint(s) >>"
echo " "
echo "curl -u tomcat:tomcat https://reel.jvmhost.net/operation_revelation/admin/operate/acct_login "
echo "       "

export CHECK_NOW
CHECK_NOW=$(date)

export ACCT_LOGIN
	ACCT_LOGIN=$(curl -u tomcat:tomcat https://reel.jvmhost.net/operation_revelation/admin/operate/acct_login)

export DETERMINE
	DETERMINE=$(curl -u tomcat:tomcat https://reel.jvmhost.net/operation_revelation/admin/determine)

export REVEAL
	REVEAL=$(curl -u tomcat:tomcat https://reel.jvmhost.net/operation_revelation/admin/reveal)

export OPERATE
	OPERATE=$(curl -u tomcat:tomcat https://reel.jvmhost.net/operation_revelation/admin/operate)

export ROOT
	ROOT=$(curl -o - -I tomcat:tomcat https://reel.jvmhost.net/operation_revelation)

#Write result;
echo "$CHECK_NOW" 	>> curl_status.txt
echo "$ROOT" 		>> curl_status.txt
echo "     "
echo "$ACCT_LOGIN" 	>> curl_status.txt
echo "$DETERMINE" 	>> curl_status.txt
echo "$REVEAL" 		>> curl_status.txt
echo "$OPERATE" 	>> curl_status.txt
echo "  ---  "		>> curl_status.txt

#Double check;
if [[ -f curl_status.txt ]] ; then
  echo "Check the curl_status file for results."
  echo 	"     "
fi

echo "uncurl."
cat curl_status.txt
echo "       "






