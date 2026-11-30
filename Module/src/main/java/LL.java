public record LL<T>(T first,LL rest ) {
    public static <T> int length(LL <T> list){
        if (list==null){
            return 0;
        }
        return 1+(length(list.rest));
    }

    public static <T> LL<T> addToFront(T value, LL <T> list){
        return new LL<>(value,list);
    }

    public static <T> LL<T> append(LL<T> a, LL<T> b){
        if(a==null){
            return b;
        }
        return new LL<>(a.first(), append(a.rest(),b));
    }
}
