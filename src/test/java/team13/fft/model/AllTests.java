package team13.fft.model;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import team13.fft.datastore.TransactionWriterTest;

@Suite
@SelectClasses({BuyerListTest.class, CategoryListTest.class, TransactionListTest.class, 
				TransactionWriterTest.class, BuyerTest.class, CategoryTest.class, 
				TransactionTest.class, StoredTransactionTest.class})
class AllTests {
	
}
