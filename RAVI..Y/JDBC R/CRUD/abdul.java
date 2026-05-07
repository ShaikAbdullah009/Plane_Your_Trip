def modify_string(T):
    # Check if the string contains any numerical values
    if any(char.isdigit() for char in T):
        return T  # Return the string as is if it contains any numerical values
    
    if not T:
        return T  # Return the empty string if T is empty
    
    # Check the case of the first character
    first_char = T[0]
    
    if first_char.isupper():
        # Convert all subsequent characters to uppercase
        modified_string = first_char + T[1:].upper()
    else:
        # Convert all subsequent characters to lowercase
        modified_string = first_char + T[1:].lower()
    
    return modified_string

# Example usage:
T1 = "HelloWorld"
T2 = "helloWorld"
T3 = "Hello123"
T4 = "123Hello"
T5 = ""

print(modify_string(T1))  # Output: "HELLOWORLD"
print(modify_string(T2))  # Output: "helloworld"
print(modify_string(T3))  # Output: "Hello123"
print(modify_string(T4))  # Output: "123Hello"
print(modify_string(T5))  # Output: ""
