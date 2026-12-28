num=int(input("Enter the number: "))
odd_sum=0
while(num>0):
    digit=num%10
    if digit%2!=0:
        odd_sum+=digit
    num//=10
print(odd_sum)