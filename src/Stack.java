public class Stack {
    int [] arr;
    int top;
    int size;

    Stack(int size){
        this.size=size;
        arr =new int[size];
        top=-1;
    }
    void push(int val){
        if(top==-1){
            System.out.println("overflow");
            return;
        }
        top++;
        arr[top]=val;
    }
    void pop(){
        if(top==size-1){
            System.out.println("underflow");
            return;
        }
        top--;
    }
    boolean isEmpty(){
        return top == -1;
    }

    public static void main(String[] args) {
        Stack st=new Stack(150);
        st.push(10);
        st.push(20);
        st.push(40);
        st.push(30);
        st.pop();



    }
}
