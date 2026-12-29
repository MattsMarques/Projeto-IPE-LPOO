class Repositorio<T>{
    T value;

    void set(T value){
        this.value = value;
    }

    T get() {
        return value;
    }
}