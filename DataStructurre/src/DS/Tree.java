package DS;

public interface Tree<T> {

    void add(T data);

    boolean update(T oldData, T newData);

    boolean delete(T data);

    boolean search(T data);

    String print();
}
