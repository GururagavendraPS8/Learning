class Numoper:
    def oddoreven(self,num):
        if num%2==0:
            print("Even")
        else:
            print("Odd")
    def Primenumber(self,num):
        if(num<=1):print("Not a prime number")
        for i in range(2,num):
            if num%i==0:
                print("Not a prime number")

        print("is a prime number")
        obj=Numoper()
        number=int(input("Enter the number: "))
        obj.oddoreven(number)
        obj.Primenumber(number)