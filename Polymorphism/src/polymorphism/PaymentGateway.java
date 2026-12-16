package polymorphism;

public class PaymentGateway {
	
	void pay(double amount) {
		System.out.println(" payament initilized....");
	}
}
	
	class CODPayment extends PaymentGateway{
		void pay(double amount) {
		System.out.println(" payment done with COD:"+ amount);
	    }
	}
	
	class CardPayment extends PaymentGateway{
		void pay(double amount) {
		System.out.println(" payment successful with Card:"+ amount);
	    }
    }
	class UpiPayment extends PaymentGateway {
		void pay(double amount) {
		System.out.println(" payment successful with Upi:"+ amount);
		}
    }
	class NetBankingPayment extends PaymentGateway {
		void pay(double amount) {
		System.out.println(" payment successful with NetBanking:"+ amount);
		}
	}
	class WalletPayment extends PaymentGateway {
		void pay(double amount) {
		System.out.println(" payment successful with Wallet:"+ amount);
		}
	}

    class PaymentTest{
	public static void main(String[] args) {
		 PaymentGateway p;
		 
		 p = new CODPayment();
		 p.pay(1000);
		 
		p = new CardPayment();
		p.pay(15000);
	
		p = new UpiPayment();
		p.pay(20000);
		
		p = new NetBankingPayment();
		p.pay(30000);
		
		p = new WalletPayment();
		p.pay(50000);
	}
}
