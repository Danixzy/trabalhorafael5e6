#include <stdio.h>

typedef struct {
    char titulo[60];
    char autor[60];
    int anoPublicacao;
} Livro;

int main() {
    int numeros[5] = {1, 2, 3, 4, 5};
    Livro l = {"Clean Code", "Robert C. Martin", 2008};
    printf("%s\n", l.titulo);
    return 0;
}
