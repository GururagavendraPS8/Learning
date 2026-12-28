num=int(input("Enter the number to sum: "))
remove=int(input("Number want to remove: "))
sum=0;
while num>0:
    digit=num%10
    if digit!=remove:
        sum+=digit
    num//=10
print("Sum: ",sum)