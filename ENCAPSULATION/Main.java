//encapsulation is the process of wrapping the data (variables or method) in single unit (class) called encapsulation
//encapsulation ka main purpose hai data par restriction lagana or controlled access provide krna

//controlled access ka matlab ham data ko direct object se acess nhi kr skte 
// access krne ke liye getter or setter public method ka use krte hai
//Remember: Encapsulation = Data Hiding + Controlled Access.

//example:

//man lo tumahra bank account hai
//balance private hota hai , but isko private rakhte hai taki koi direct acces na kr paye or direct change na kr paye

//but ham deposite se chage kr skte hai or withdraw se dekh se nikla skte hai or getbalence se dekh skte hai to ye sare public method hote hai 

class BankAccount{
    private double balance=10000;


    //public method to deposite money;
    public void depositeMoney(double amount){
         if(amount>0){
            balance=balance+amount;
         }
    }

    //public method to withdraw money

    public void withdrawMoney(double amount){
        if(amount>balance){
            System.out.println("ensufficient balance ");
        }
        if(amount>0 && amount<=balance){
            balance=balance-amount;
        }
    }

    //public method to getBalance

    public double getBalance(){
        return balance;
    }
}

public class Main{
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        //  System.out.println(b1.balance);               //direct access or balance is restricted
        
        //but we can access through the public method
        System.out.println(b1.getBalance());

        //deposite
        b1.depositeMoney(200.0);
        System.out.println(b1.getBalance());

        //withdraw money
        b1.withdrawMoney(20000.0);
        System.out.println(b1.getBalance());


    }
}

// Real-life bank example mein mapping dekho:
// Real life	Java
// Bank ka internal account balance	private double balance
// Customer	Main class / outside user
// Deposit facility	public depositMoney()
// Withdrawal facility	public withdrawMoney()
// Balance check facility	public getBalance()
// Ab tumhari baat ka sabse important part:

// Haan! Public methods bank ke customers ke liye available interfaces hain.

// Customer:
// - Deposit kar sakta hai, lekin valid amount.
// - Withdraw kar sakta hai, lekin available balance ke andar.
// - Balance check kar sakta hai.
// - Directly internal balance change nahi kar sakta.
// Ek aur important baat:

// Public ka matlab hai accessible, not unrestricted.