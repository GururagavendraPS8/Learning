num=int(input("ENter the number:"))
original=num
count=len(str(num))
sum=0
while num>0:
    digit=num%10
    sum+=digit**count
    num//=10
if sum==original:
    print("Its a amstrong number.")
else:
    print("Not a amstrong number.")