num=int(input("Enter the number: "))
Small=9
while num>0:
    digit=num%10
    if Small>digit:
        Small=digit
    num//=10
print("Smallest value is: ",Small)