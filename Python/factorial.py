num=int(input("Enter the number want to factorial: "))
fact=1
for i in range(1,num+1):
    fact=fact*i
print("Factorial of ",num," is ",fact)