#include <stdio.h>

void contador(void) {
    int a = 0;
    static int b = 0; 
    a++; b++;
    printf("a=%d, b=%d\n", a, b);
}

int main(void) {
    contador(); 
    contador();
    contador();
    return 0;
}
