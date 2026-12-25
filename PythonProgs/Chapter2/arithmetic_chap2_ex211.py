number_one = int(input('Enter a five digit number: '))

picked_number = number_one // 10000
number_one = number_one - picked_number * 10000
print(picked_number, end ='   ')

picked_number = number_one // 1000
number_one = number_one - picked_number * 1000
print(picked_number, end ='   ')

picked_number = number_one // 100
number_one = number_one - picked_number * 100
print(picked_number, end ='   ')

picked_number = number_one // 10
number_one = number_one - picked_number * 10
print(picked_number, end ='   ')

picked_number = number_one // 1
number_one = number_one - picked_number * 1

print(picked_number)



#or


number_one = int(input('Enter a five digit number: '))

picked_number = number_one // 10000
number_one = number_one % 10000
print(picked_number, end ='   ')

picked_number = number_one // 1000
number_one = number_one % 1000
print(picked_number, end ='   ')

picked_number = number_one // 100
number_one = number_one % 100
print(picked_number, end ='   ')

picked_number = number_one // 10
number_one = number_one % 10
print(picked_number, end ='   ')

picked_number = number_one // 1
number_one = number_one % 1

print(picked_number)
