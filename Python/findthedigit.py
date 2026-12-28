num=int(input("Enter the nummber: "))
position=int(input("Enter the position number: "))

for i in range(1,position):
    num//=10
digit=num%10
print(digit)