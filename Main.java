class Nodo {
int valor;

    Nodo izquierda, derecha;

    Nodo(int valor) {
        this.valor = valor;
    }
}

class ArbolBST {
Nodo raiz;

    Nodo insertar(Nodo raiz, int valor) {
        if (raiz == null) return new Nodo(valor);

        if (valor < raiz.valor) {
            raiz.izquierda = insertar(raiz.izquierda, valor);
        } else if (valor > raiz.valor) {
            raiz.derecha = insertar(raiz.derecha, valor);
        }

        return raiz;
    }

    void INORDEN(Nodo raiz)  {

        if (raiz != null) {
           INORDEN(raiz.izquierda);
            System.out.print(raiz.valor + " ");
            INORDEN(raiz.derecha);
        }
    }

    int contarHojas(Nodo raiz)  {

        if (raiz == null) return 0;

        if (raiz.izquierda == null && raiz.derecha == null) return 1;

        return contarHojas(raiz.izquierda) + contarHojas(raiz.derecha);
    }

    Nodo minimo(Nodo raiz) {

        while (raiz.izquierda != null) 
            {
            raiz = raiz.izquierda;
        }
        return raiz;
    }

    Nodo eliminar(Nodo raiz, int valor) {

        if (raiz == null) return null;

        if (valor < raiz.valor)
             {
            raiz.izquierda = eliminar(raiz.izquierda, valor);
        } else if (valor > raiz.valor) 
            {
            raiz.derecha = eliminar(raiz.derecha, valor);
        } else {

            if (raiz.izquierda == null) return raiz.derecha;
            if (raiz.derecha == null) return raiz.izquierda;

            Nodo sucesor = minimo(raiz.derecha);

            raiz.valor = sucesor.valor;
            raiz.derecha = eliminar(raiz.derecha, sucesor.valor);
        }

        return raiz;
    }
}

public class Main {

    public static void main(String[] args) {

        ArbolBST arbol = new ArbolBST();

        int[] valores = {55, 25, 75, 15, 35, 65, 85};

        for (int v : valores) {
            arbol.raiz = arbol.insertar(arbol.raiz, v);
        }

        System.out.println("INORDEN:");
        arbol.INORDEN(arbol.raiz);

        System.out.println("\nHojas: " + arbol.contarHojas(arbol.raiz));

        arbol.raiz = arbol.insertar(arbol.raiz, 30);

        System.out.println("\nDespués de insertar el valor 30:");
        arbol.INORDEN(arbol.raiz);

        arbol.raiz = arbol.eliminar(arbol.raiz, 65);

        System.out.println("\nDespués de eliminar el valor 65:");
        arbol.INORDEN(arbol.raiz);
    }
}
