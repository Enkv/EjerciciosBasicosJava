public class Ejercicio3 {
    public static void main(String[] args) {
        int x=3366321;
        int y=76543234;
        int z=324665454;


        if (x==y||x==z||y==z){
            if (x==y && x==z){
            System.out.println("Los tres valores son iguales("+z+")");
                } else if (x==y && x>z) {
                System.out.println("X e Y son los numeros mayores("+x+")");
                    } else if (x==z && x>y) {
                    System.out.println("X y Z son los numeros mayores("+x+")");
                        } else if (y==z && z>x) {
                        System.out.println("Z e Y son losnumeros mayores("+z+")");
                            }
        }else{
            if (x>y && x>z){
                System.out.println(x+"(x) es el numero mayor");
                }else{
                    if(y>z){
                        System.out.println(y+"(y) es el numero mayor");
                            }else{
                            System.out.println(z+"(z) es el numero mayor");}
            }
        }
    }
}






