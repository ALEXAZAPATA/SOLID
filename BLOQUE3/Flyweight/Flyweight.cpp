#include <iostream>
#include<string>
#include<vector>

using namespace std;
class TipoArbol{
    public:
    string nombre;
    string color;
    string textura;

    TipoArbol(string nombre, string color, string texto){
        this-> nombre = nombre;
        this-> color = color;
        this-> textura = textura;

    }

    void dibujar(int x, int y){
        cout<< nombre <<" de color "<<color << "posicionado en (" << x << "," << y<<")\n";
    }

};

class Arbol{
    int x;
    int y;
    TipoArbol* tipo;
    Arbol(int x, int y, TipoArbol* tipo){
        this-> y = y;
        this-> x = x;
        this-> tipo = tipo;

    }
    void dibujar(int x, int y){
        tipo -> dibujar(x,y);
    }

};


class TipoArbolFactory{
    private:
    static map<striing, TipoArbol
}

