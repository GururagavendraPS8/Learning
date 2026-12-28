num=int(input("Enter the nnumber: "))
remove=int(input("Enter the number to remove: "))
sum=0
while(num>0):
    digit=num%10
    if(digit!=remove):
        sum+=digit
    num//=10
print(sum)