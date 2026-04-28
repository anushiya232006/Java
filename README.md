# Java Programs Collection

---

## 1. Chocolate Wrapper Problem

### Problem
Rohit has N rupees. 1 chocolate costs 1 rupee.  
Shop gives 1 free chocolate for every 3 wrappers.

### Input
15

### Output
22

### Logic
First buy chocolates using money.  
Then use wrappers to get free chocolates.  
Repeat until wrappers are less than 3.

### Language
Java

---

## 2. Chickens and Rabbits Problem

### Problem
A farm has chickens and rabbits.  
Total number of heads and legs are given.  
Find how many chickens and rabbits are there.

### Input
Heads = 15  
Legs = 40  

### Output
Chickens: 10  
Rabbits: 5  

### Logic
- Chicken has 2 legs  
- Rabbit has 4 legs  

Formula used:  
rabbits = (legs - 2 * heads) / 2  
chickens = heads - rabbits  

### Validation
Only one check is used:  
- If legs is odd → Invalid Input  

### Example

Input:  
15 40  

Output:  
Chickens: 10  
Rabbits: 5  

Invalid Case:  

Input:  
15 55  

Output:  
Invalid Input  

### Language
Java

---

## 3. Palindrome Number Check

### Problem
Check whether a given number is a palindrome or not.

### Input
121

### Output
Palindrome

### Logic
- Take the number  
- Reverse the number using loop  
- Compare original and reversed number  
- If both are same → Palindrome  
- Else → Not Palindrome  

### Example

Input:  
121  

Output:  
Palindrome  

Input:  
123  

Output:  
Not Palindrome  

### Language
Java
