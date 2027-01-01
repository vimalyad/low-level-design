public class Memory {

    private String heap;
    // part of memory that stores all Java Objects and JVM allocates space for them in the runtime
    // It is shared memory space , meaning that all threads in your application can access objects stored there


    private String stack;
    // The stack is where local variables and methods are stored
    // It stores the reference of memory/heap address of objects



    /*
    When we create a new object , JVM allocates a single , contiguous block of memory to store it
    The block contains:
       1. Object Header: contains metadata like object's class info , it's hash code , synchronization lock data
       2. Instance Data: object's attribute are stored (if the attribute is primitive data types
                         then it's value is stored directly else their memory address is stored referring to heap)
       3. Padding: JVM adds some extra bytes to maintain the alignment so that when it is cached then the complete
                   value can be read in a single memory access else it will cause extra memory reads
    */
}
