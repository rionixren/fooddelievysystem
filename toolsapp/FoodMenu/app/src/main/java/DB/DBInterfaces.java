package DB;

public class DBInterfaces {
	//All tables in budget
	public static interface Tables{
		public static final String TESTTABLE = "tabletest";
		public static final String ORDERS = "orders";
		public static final String FAVORITE = "favorite";
	}

	// favorite table
	public static interface FAVORITE{
		public static final String ID = "id";
		public static final String NAME = "name";

	}

	//order table
	public static interface ORDERS{
		public static final String ID = "id";
		public static final String NAME = "name";
		public static final String PRICE = "price";
		public static final String IMAGE = "image";
		public static final String QUANTITY = "quantity";
	}

	//testTable
	public static interface TESTTABLE{
		public static final String ID = "id";
		public static final String NAME = "name";
		public static final String PRICE = "price";
		public static final String COUNTER = "counter";
		public static final String IMAGE = "image";
	}
}
