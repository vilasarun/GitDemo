package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks {
@Before("@NetBanking")
     public void netBankingSetup() {
	  System.out.println("***************************");
	  System.out.println("net banking entries are set in database");
	  }
@Before("@Mortgage")
public void mortgageSetup() {
	System.out.println("mortgage user banking entries are set in database");

}
@After
public void tearDown() {
	System.out.println("close the entries");
}
}
