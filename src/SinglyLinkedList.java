public class SinglyLinkedList {
    //Instanciamos nuestra cabecera
    private Node head;

    //Creamos el método para añadir
    public void add(int data){
        //Creamos un nuevo Nodo
        Node newNode = new Node(data);
        //Verificamos si la cabeza esta vacia
        if(head == null){
            head = newNode;
            return;
        }
        //En caso de no estar vacia recorrera todos los nodos hasta encontrar la referencia(next)
        Node current = head;
        while (current.next!=null) {
            current = current.next;
        }
        //Se agrega el nuevo nodo en la referencia del ultimo nodo
        current.next = new Node(data);
    }

    //Método para buscar en la lista
    public boolean contains(int data){
        //Empezamos en el inicio
        Node current = head;
        while (current.next!=null) {
            if (current.data == data) return true;
            current = current.next;
        }
        return false;
    }

    //Método para eliminar elementos
    public void remove(int data){
        if(head == null) return;

        //Verifica si el dato a eliminar no es la cabecera
        if(head.data == data){
            head = head.next;
        }

        Node current = head;
        //Verifica si es diferente a null y si es diferente al dato buscado hasta hallarlo
        while (current.next!=null && current.next.data!=data) {
            current = current.next;
        }
        //Lo eliminamos con el siguiente del siguiente
        current.next = current.next.next;
    }

    //Imprimir lista
    public void print(){
        Node current = head;
        //Mientras current sea diferente de null imprime los datos
        while (current!=null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("null");
    }

    public Pair splitEvenOdd() {
        SinglyLinkedList evenList = new SinglyLinkedList();
        SinglyLinkedList oddList = new SinglyLinkedList();

        Node current = this.head;

        while (current != null) {
            if (current.data % 2 == 0) {
                evenList.add(current.data);
            } else {
                oddList.add(current.data);
            }
            current = current.next;
        }

        return new Pair(evenList, oddList);
    }
}
