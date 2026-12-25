number_one = int(input('Enter first number: '))
number_two = int(input('Enter second number: '))
number_three = int(input('Enter third number: '))

sum_of_numbers = number_one + number_two + number_three
average_of_numbers = sum_of_numbers / 3
product_of_numbers = number_one * number_two * number_three

minimum_number = number_one
if (number_two < minimum_number):
    minimum_number = number_two
if (number_three < minimum_number):
    minimum_number = number_three

maximum_number = number_one
if (number_two > maximum_number):
    maximum_number = number_two
if (number_three > maximum_number):
    maximum_number = number_three

print('Sum of numbers is ', sum_of_numbers)
print('Average of numbers is ', average_of_numbers)
print('Product of numbers is ', product_of_numbers)
print('Minimum numbers is ', minimum_number)
print('Maximum numbers is ', maximum_number)
