# Set up register A
add 0 A
add 1 A
add 0 A
add 0 A
add 1 A
add 1 A

# Set up register B
add 1 B
add 0 B
add 0 B
add 0 B
add 1 B

# Loop over the whole A register to count its zeros
LOOP_START jmp 0 A A_ZERO
jmp 1 A A_ONE
jmp CHECK_B # The register A is empty -- check the register B

A_ZERO add 0 H # Helper register to count zeros in A
A_ONE del A
jmp LOOP_START

CHECK_B jmp 0 B B_ZERO
jmp 1 B B_ONE
jmp B_EMPTY

B_ZERO jmp 0 H B_H_ZERO
jmp ERROR # B has more zeros than A

B_H_ZERO del H
B_ONE del B
jmp CHECK_B

B_EMPTY jmp 0 H ERROR # A has more zeros than B
add 1 R
continue

ERROR add 0 R
continue