public class DoublyLinkedSortedList implements DoublyLinkedSortedListInterface {

    private Node first;
    private Node last;
    private int size;

    public DoublyLinkedSortedList() {
        first = null;
        last = null;
        size = 0;
    }

    public Node getFirst() {
        return first;
    }

    public Node getLast() {
        return last;
    }

    public int size() {
        return size;
    }

    public void insert(HurricaneRowData newValue) {
        Node newNode = new Node(newValue);

        if (first == null) {
            first = newNode;
            last = newNode;
            size++;
            return;
        }

        Node current = first;
        while (current != null && current.getValue().getAceIndex() > newValue.getAceIndex()) {
            current = current.getNext();
        }

        if (current == null) {
            newNode.setPrevious(last);
            last.setNext(newNode);
            last = newNode;
        } else if (current == first) {
            newNode.setNext(first);
            first.setPrevious(newNode);
            first = newNode;
        } else {
            Node before = current.getPrevious();
            before.setNext(newNode);
            newNode.setPrevious(before);
            newNode.setNext(current);
            current.setPrevious(newNode);
        }

        size++;
    }

    public Node remove(HurricaneRowData toRemove) {
        Node current = first;

        while (current != null) {
            if (current.getValue().getYear() == toRemove.getYear()
                    && current.getValue().getAceIndex() == toRemove.getAceIndex()) {

                if (current.hasPrevious()) {
                    current.getPrevious().setNext(current.getNext());
                } else {
                    first = current.getNext();
                }

                if (current.hasNext()) {
                    current.getNext().setPrevious(current.getPrevious());
                } else {
                    last = current.getPrevious();
                }

                size--;
                return current;
            }
            current = current.getNext();
        }

        return null;
    }

    public boolean contains(HurricaneRowData value) {
        return getByValue(value) != null;
    }

    public Node getByValue(HurricaneRowData value) {
        Node current = first;

        while (current != null) {
            if (current.getValue().getYear() == value.getYear()
                    && current.getValue().getAceIndex() == value.getAceIndex()) {
                return current;
            }
            current = current.getNext();
        }

        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node current = first;

        while (current != null) {
            sb.append(current.getValue().toString());
            if (current.hasNext()) {
                sb.append("\n");
            }
            current = current.getNext();
        }

        return sb.toString();
    }
}
