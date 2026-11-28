package com.NcartDAO;

public interface DBInfo {

	 String driver = "oracle.jdbc.OracleDriver";
	 String dburl ="jdbc:oracle:thin:@localhost:1521:xe";
	 String dbuname =System.getenv("NCART_DB_USERNAME");
	 String dbpwd =System.getenv("NCART_DB_PASSWORD");
}
