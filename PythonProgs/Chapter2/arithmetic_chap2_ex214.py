user_age = int(input('Enter your age in years: '))

max_hr = 220 - user_age
min_target_hr = max_hr * 0.50
max_target_hr = max_hr * 0.85

print('Maximum heart rate: ', max_hr, 'bpm')
print('Target heart-rate range: ', min_target_hr, 'to', max_target_hr, 'bpm')

