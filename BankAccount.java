public class BankAccount{


  public enum AccountType{
    CURRENT,
    SAVINGS
  }



  private AccountType acctType;
  private String acctID;
  private double balance;
  private int numWithdrawals;
  private boolean inTheRed;
  private double minBalance;
  private double interestRate;
  private double maintenanceFee;
  private int withdrawalLimit;


  private static final double CURRENT_ACCT_MIN_BALANCE = 70.0;
  private static final double SAVINGS_ACCT_MIN_BALANCE = 100.0;
  private static final double SAVINGS_ACCT_INTEREST_RATE = 0.05;
  private static final double CURRENT_ACCT_MAINTENANCE_FEE =20.0;
  private static final int SAVINGS_WITHDRAWAL_LIMIT = 4;


  public BankAccount(AccountType type, String id){
    this.acctType = type;
    this.acctID = id;
    this.balance = 0.0;
    this.numWithdrawals = 0;

    if(type == AccountType.CURRENT){
        this.minBalance = CURRENT_ACCT_MIN_BALANCE;
        this.interestRate = 0.0;
        this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
        this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
    }else{
        this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
        this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
        this.maintenanceFee = 0.0;
        this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
    }

    this.inTheRed = (this.balance < this.minBalance);
  }

  public BankAccount(AccountType type, String id, double openingBalance){
    this.acctType = type;
    this.acctID = id;
    this.balance = openingBalance;
    this.numWithdrawals = 0;

    if (type == AccountType.CURRENT){
        this.minBalance = CURRENT_ACCT_MIN_BALANCE;
        this.interestRate = 0.0;
        this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
        this.withdrawalLimit = -1;

    }else{
        this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
        this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
        this.maintenanceFee = 0.0;
        this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
    }

    this.inTheRed = (this.balance < this.minBalance);
  }


  public double getBalance(){
    return balance;
  }

  public AccountType getAccountType(){
    return acctType;
  }

  public String getAccountID(){
    return acctID;
  }

  public double getMinBalance(){
    return minBalance;
  }

  public boolean withdraw(double amount){
    if(withdrawalLimit !=-1 && numWithdrawals>= withdrawalLimit){
      System.out.println("Sorry, could not perform withdrawal: Withdrawal limit exceeded");
      return false;

    }
    if (inTheRed){
      System.out.println("Sorry, could not perform withdrawal: Account is in the red.");
      return false;
    }
    if(balance - amount < minBalance){
      System.out.println("Sorry, could not perform withdrawal: Insufficient balnce.");
      return false;
    }

    balance-= amount;
    numWithdrawals++;
    inTheRed = (balance < minBalance);
    System.out.println("Withdrawal of " + amount + ". New balance: " + balance);
    return true;
  }


  public void deposit(double amount){
    balance += amount;
    inTheRed = (balance < minBalance);
    System.out.println("Deposited " + amount + ". New balance: " + balance);
  }


  public void performMonthlyMaintenance(){
    double earnedInterest = (balance * (interestRate/12));
    balance += earnedInterest;
    balance -= maintenanceFee;

    inTheRed = (balance< minBalance);
    numWithdrawals = 0;

    System.out.println("Earned interest: " + earnedInterest);
    System.out.println("Maintenance fee: " + maintenanaceFee);
    System.out.println("Updated balance: " + balance);

    if (inTheRed) {
      System.out.println("WARNING: This account is in the red!");
    }
  }

  public bpplean transfer(boolean transferTo, BankAccount otherAccount, double amount){
    boolean success;

    if (transferTo){
      success = this.withdraw(amount);
      if (success){
        otherAccount.deposit(amount);
        System.out.println("Transfer successful: " + amount + " recieved from " + otherAccount.getAccountID());
        return true;

      }
    }

    System.out.println("Transfer failed.");
    return false;
  }

  
}