class JavaApplication{
	public static void execution(){
		Oracle oracle = new Oracle();
		oracle.url = "www.oracledb.com";
		oracle.username = "raja";
		oracle.password = "raja@123";
		oracle.displayOracleInfo();
		oracle.connection();
		oracle.crudOperation();
		oracle.disConnection();

		MySQL mySql = new MySQL();
		mySql.url = "www.mysqldb.com";
		mySql.username = "rani";
		mySql.password = "rani@123";
		mySql.displayMySQLInfo();
		mySql.connection();
		mySql.crudOperation();
		mySql.disConnection();
	}
}