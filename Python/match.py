a=int(input("Enter the number A: "))
b=int(input("Enter the number B: "))
print("1 is for Addition.")
print("2 is for Subraction.")
print("3 is for Multipilcation.")
print("4 is for Division.")
print("5 is for Modulus.")
choice=int(input("Enter the number 1 to 5:"))

match choice:
    case 1:
        print("The addition for those value is",a+b)
    case 2:
        print("The subraction for those value is",a-b)
    case 3:
        print("The multiplication for those value is",a*b)
    case 4:
        print("The division for those value is",a/b)
    case 5:
        print("The modulus for those value is",a%b)
    case _:
        print("OOPS,Enter the number within the range of 1 to 5.")
print("Using MATCH CASE")

if choice==1:
    print("The addition for those value is",a+b)
elif choice==2:
    print("The subraction for those value is",a-b)
elif choice==3:
    print("The multiplication for those value is",a*b)
elif choice==4:
    print("The division for those value is",a/b)
elif choice==5:
    print("The modulus for those value is",a%b)
else:
    print("OOPS,Enter the number within the range of 1 to 5.")
print("Using IF ELSE")