public record BT<T>(T val, BT left, BT right) {

    public static <T> int countNodes(BT<T> tree){

       if (tree==null){
           return 0;
       }
       return 1+ countNodes(tree.left())+ countNodes(tree.right());
    }

    public static <T> BT<T> mirror(BT<T> tree){
        if (tree==null){
            return null;
        }
        return new BT<>(tree.val,mirror(tree.right()),mirror(tree.left()));
    }

    public static <T> LL<T> preorder(BT<T> tree){
        if (tree==null){
            return null;
        }

        LL<T> leftl= preorder(tree.left());
        LL<T> rightl= preorder((tree.right()));
        LL<T> combine= LL.append(leftl, rightl);
        return LL.addToFront(tree.val(),combine);
    }

    public static <T> LL<String> findpath(BT<T> tree, T target){
        if(tree.val().equals(target)){
            return new LL<>("here",null);
        }
        LL <String> Leftp= findpath(tree.left(), target);
        if (Leftp != null){
            return LL.addToFront("left",Leftp);
        }
        LL <String> Rightp= findpath(tree.right(), target);
        if (Rightp != null){
            return LL.addToFront("right",Rightp);
        }
        return null;
    }


}
