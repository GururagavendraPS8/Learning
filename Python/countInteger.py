num=int(input("Enter the number: "))
count=0
while num>0:
    digit=num%10
    num//=10
    count+=1
print(count)