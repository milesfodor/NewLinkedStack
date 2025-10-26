import ch02.stacks.LinkedStack;
import ch02.stacks.StackUnderflowException;
import support.LLNode;

public class NewLinkedStack<T> extends LinkedStack<T> {
    public NewLinkedStack() {
        super();
    }

    @Override
    public String toString() {
        LLNode<T> current = top;
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        while (current != null) {
            sb.append(current.getInfo());
            if (current.getLink() != null) {
                sb.append(", ");
            }
            current = current.getLink();
        }
        sb.append("]");
        return sb.toString();
    }

    public int size() {
        int count = 0;
        LLNode<T> current = top;
        while (current != null) {
            count++;
            current = current.getLink();
        }
        return count;
    }

    public void popSome(int count) {
        if (top == null) {
            throw new StackUnderflowException("Pop attempted on an empty stack.");
        } else {
            for (int i = 0; i < count; i++) {
                if (top == null) {
                    throw new StackUnderflowException("Pop attempted on an empty stack.");
                }
                top = top.getLink();
            }
        }
    }

    public boolean swapStart() {
        int count = this.size();
        if (count < 2) {
            return false;
        } else if (count == 2) {
            LLNode<T> current = top;
            LLNode<T> start = current;
            current = current.getLink();
            top = current;
            current.setLink(start);
            start.setLink(null);
            return true;
        } else {
            LLNode<T> current = top;
            LLNode<T> start = current;
            LLNode<T> prev = null;
            while (current.getLink() != null) {
                prev = current;
                current = current.getLink();
            }
            top = current;
            top.setLink(start.getLink());
            prev.setLink(start);
            start.setLink(null);
            return true;
        }
    }

    public T poptop() {
        if (isEmpty()) {
            throw new StackUnderflowException("Pop attempted on an empty stack.");
        }
        else if (top.getLink().getLink() == top) {
            T topOfStack = top.getInfo();
            top.getLink().setLink(null);
            top = top.getLink();
            return topOfStack;
        } else {
            T topOfStack = top.getInfo();
            top = top.getLink();
            return topOfStack;
        }
    }

    public T inspector(int index) {
        LLNode<T> current = top;
        if (index > this.size()) {
            return null;
        }
        for (int i = 0; i < index; i++) {
            current = current.getLink();
        }
        return current.getInfo();
    }
}
