num=int(input("Enter the number: "))
find=int(input("Enter the number to find: "))
count=0
while(num>0):
    digit=num%10
    if(find==digit):
        count+=1
    num//=10
print(count)