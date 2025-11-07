package WrapperClass;

// basically we are useing primitive data type because primitive type has fix size means primitive type size is pridifine but some time we work with obeject that time we use wraaper class .
public class wrapperClass {
    int num = 7;
    Integer num1 = new Integer(8); // when we store primitive value in a object type variable that is call boxing.
    Integer num2 = num; // when we store primitive value directly that is call autoboxing.
    int num4 = num2.intValue(); // store object value in a primitive type is called unboxing.
    int num5 = num2; // when we take out the value (primitive value) from the object is called auto-unboxing.
}
