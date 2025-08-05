//public class BCTest {
//    int valor = 42;
//    public BCTest(){
//        int resultado;
//        resultado = suma(5,valor);
//    }
//    public int suma(int a, int b){
//        return a+b;
//    }
//}
public class BCTest {
    public int bifurcacion(int a, int b)
    {
        if(a<b)
            return 1;
        else
            return 2;
    }
}

/*
* PS C:\Users\Josec\OneDrive\Escritorio\ATLAcademy\Java\ByteCode\src> javap -c BCTest.class
Compiled from "BCTest.java"
public class BCTest {
  public BCTest();
    Code:
         0: aload_0
         1: invokespecial #1                  // Method java/lang/Object."<init>":()V
         4: return

  public int bifurcacion(int, int);
    Code:
         0: iload_1
         1: iload_2
         2: if_icmpge     7
         5: iconst_1
         6: ireturn
         7: iconst_2
         8: ireturn
}
*
*
*
*
* PS C:\Users\Josec\OneDrive\Escritorio\ATLAcademy\Java\ByteCode\src> javap -c -v BCTest.class
Classfile /C:/Users/Josec/OneDrive/Escritorio/ATLAcademy/Java/ByteCode/src/BCTest.class
  Last modified 30 may. 2025; size 288 bytes
  SHA-256 checksum 7578a8d481d86c1f40d64b01830bb4771365c1af4aa75ddaf37be2d9ef353a68
  Compiled from "BCTest.java"
public class BCTest
  minor version: 0
  major version: 68
  flags: (0x0021) ACC_PUBLIC, ACC_SUPER
  this_class: #7                          // BCTest
  super_class: #2                         // java/lang/Object
  interfaces: 0, fields: 0, methods: 2, attributes: 1
Constant pool:
   #1 = Methodref          #2.#3          // java/lang/Object."<init>":()V
   #2 = Class              #4             // java/lang/Object
   #3 = NameAndType        #5:#6          // "<init>":()V
   #4 = Utf8               java/lang/Object
   #5 = Utf8               <init>
   #6 = Utf8               ()V
   #7 = Class              #8             // BCTest
   #8 = Utf8               BCTest
   #9 = Utf8               Code
  #10 = Utf8               LineNumberTable
  #11 = Utf8               bifurcacion
  #12 = Utf8               (II)I
  #13 = Utf8               StackMapTable
  #14 = Utf8               SourceFile
  #15 = Utf8               BCTest.java
{
  public BCTest();
    descriptor: ()V
    flags: (0x0001) ACC_PUBLIC
    Code:
      stack=1, locals=1, args_size=1
         0: aload_0
         1: invokespecial #1                  // Method java/lang/Object."<init>":()V
         4: return
      LineNumberTable:
        line 11: 0

  public int bifurcacion(int, int);
    descriptor: (II)I
    flags: (0x0001) ACC_PUBLIC
    Code:
      stack=2, locals=3, args_size=3
         0: iload_1
         1: iload_2
         2: if_icmpge     7
         5: iconst_1
         6: ireturn
         7: iconst_2
         8: ireturn
      LineNumberTable:
        line 14: 0
        line 15: 5
        line 17: 7
      StackMapTable: number_of_entries = 1
        frame_type = 7 /* same
//SourceFile: "BCTest.java"
}
 */
