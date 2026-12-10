class Basic{

	public static void Add1()
	{
		int x=10;
		int y=20;
		System.out.println(x+y);
        System.out.println("rishi");
		System.out.println("anshika");
		
	}
//_____________________________________________________
	public  void Comparison()
	{
		int t=15;
		int g=85;
		System.out.println(t>g);
        System.out.println("arjun ");
        System.out.println("arjun rajput ");
        System.out.println("yuvi rajput");
		system.out.println("yuvi       ");


	}


    //_________________________________________________


    public  void Assignment()
    {
        int t=15;
        t+=5;
        System.out.println(t);
    }
//_____________________________________________________
	public void  Sub()
	{
		int m=100;
		int n=50;
		int sum=m-n;
		System.out.println(sum);
	}
	//_____________________________________________________
	public void Dev()
	{
      int n1=50;
      int n2=2;
      int d=n1/n2;
      System.out.println(d);
	}
//_____________________________________________________
	public void Multiplication()
	{
		int n1=60;
		int n2=10;
		int m=n1*n2;
		System.out.println(m);
	}
//_____________________________________________________
	public void Conditional()
	{
		int n1=30;
		int n2=40;
		if(n1>n2)
		{
           System.out.println(n1);
		}
		else
		{
			System.out.println(n2);
		}
	}
//_____________________________________________________
    public void Sumof1toN()
    {
      int sum=0;
      for(int i=1;i<=10;i++)
      {
         sum=sum+i;
      }
      System.out.println(sum);
    }
//____________________________________________________
public void print1toN()
    {
      
      for(int i=1;i<=10;i++)
      {
         System.out.print(i);
      }
      
    }
//____________________________________________________
    public void printname()
    {
      String x="Ansh Pandey";
      System.out.println(x);
      System.out.println("pinki i love you");
    }
 //__________________________________________________
    public void getlength()
    {
      String x="Ansh Pandey";
      System.out.println(x.length());
    }
//__________________________________________________
    public void replacestr()
    {
      String x="Ansh Pandey";
      System.out.println(x.replace("Ansh","Ayush"));
    }
//_________________________________________________
   public  void even()
   {
   	for(int i=1;i<=10;i++)
   	{
       if(i%2==0)
       {
         System.out.print(i);
       }
   	}
   }
//_______________________________________________________

   public void divisibleby5()
   {
   	for(int i=1;i<=100;i++)
   	{
      if(i%5==0)
      {
      	System.out.print(i+" ");
      }
   	}
   }

 //______________________________________________________
    public void sumofeven()
   {
   	int sum=0,i;
   	for(i=1;i<=10;i++)
   	{
      if(i%2==0)
      {
      	sum=sum+i;
      }
   	}
   	System.out.println(i);
   }
  // _________________________________________________
      public void checkprime()
      {
      	int f=0,n=2;
      	for(int i=2;i<=n/2;i++)
      	{
         if(n%i==0)
         {
           f=1;
         }  
      	}
      	if(f==1)
      	{
           System.out.println( n+" Not  prime number ");
      	}
      	else
      	{
      		System.out.println(n+" prime number ");
      	}
      }
    //________________________________________________
     public void countDigits()
     {
        int n=12345,count=0,r;
        while(n!=0)
        {
           r=n%10;
           n=n/10;
           count++;
        }
        System.out.println(count);
     }
     //______________________________________________
      public void printDigits()
      {
        int n=12345,r;
        while(n!=0)
        {
           r=n%10;
           n=n/10;
           System.out.println(r+" ");
        }
        
     }
      //__________________________________________
     public void sumofDigit()
     {
        int n=12345,r ,sum=0;
        while(n!=0)
        {
          r=n%10;
          n=n/10;
          sum=sum+r;
        }
        System.out.println(sum);
     }
     //__________________________________________

     public void printevenDigit()
     {
        int n=12345,r ;
        while(n!=0)
        {
          r=n%10;
          n=n/10;
          if(r%2==0)
          {
            System.out.println(r);
          }
        }
        
     }
   //_________________________________________
     public void reverseDigits()
     {
        int n=12345,r,y=0 ;
        while(n!=0)
        {
          r=n%10;
          n=n/10;
          y=y*10+r;
        }
        System.out.println(y);
        
     }
     //________________________________________
     public void strprint()
     {
        String s="I hate you Rishi";
        System.out.println(s);
     }
   //_________________________________________
      public void getlengthofStr()
      {
        String s="I hate you Rishi";
        System.out.println(s.length());
     
      }
    //_____________________________________
    public void replaceStr()
      {
        String s="I hate you Rishi";
        System.out.println(s.replace("hate","love"));
     
      }   


     //___________________________________________


	public static void main(String [] args)
	{

	  Basic b1 = new Basic();		
		// b1.Add1();
      //b1.Comparison();
		// b1.Add2();
		// b1.Sub();
		// b1.Dev();
		// b1.Multiplication();
		// b1.Conditional();
		//b1.Sumof1toN();
	    //b1.print1toN();
	    //b1.printname();
	    // b1.getlength();
	    //b1.replacestr();
	     //b1.even();
        //b1.divisibleby5();
	     //b1.sumofeven();
         //b1.checkprime();
         //b1.countDigits();
	    //b1.printDigits();
        //b1.sumofDigit();
        //b1.printevenDigit();
        //b1.Assignment();
        //b1.reverseDigits();
         //b1.strprint();
         //b1.getlengthofStr();
          b1.replaceStr();
	}
}

