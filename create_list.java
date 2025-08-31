import java.util.*;
public class create_list {
    class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    public void Addfirst(int data){
        Node newNode= new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    public void Addlast(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail= newNode;
    }
    public void Addmiddle(int data,int idx){
        if(idx==0){
            Addfirst(data);
            return;
        }
        Node newNode=new Node(data);
        size++;
        Node temp=head;
        int i=0;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }
        newNode.next=temp.next;
        temp.next=newNode;
    }
    public int removefirst(){
        if(size==0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val = head.data;
            head = tail = null;
            size=0;
            return val;
        }
        int val = head.data;
        head=head.next;
        size--;
        return val;

    }
    public int removelast(){
        if(size==0){
           System.out.println("ll is not found");
            return Integer.MIN_VALUE;
        }else if(size==1){
            int val=head.data;
            head= tail= null;
            size= 0;
            return val;
        }
        // prev=size-2;
        Node prev =head;
        for(int i=0; i<size-2; i++){
            prev=prev.next;
        }
        int val=tail.data;
        prev.next=null;
        tail=prev;
        size--;
        return val;
    }
    public int itersearch(int target){
        Node temp = head;
        int i=0;
        while(temp != null){
            if(temp.data==target){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;

    }
    public int recursive(int target,Node head){
        if(head==null){
            return -1;
        }
        if(head.data==target){
            return 0;
        }
        int idx=recursive(target, head.next);
        if(idx==-1){
            return -1;
        }
        return idx+1;
    }
    public int helper(int target){
        return recursive(target, head);
    }

    public void print(){
        if(head==null){
            System.out.println("ll is empty ");
            return;
        }
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public void reverse(){
        Node prev=null;
        Node curr=head;
        Node next;
        while(curr != null){
            next =curr.next;
            curr.next=prev;

            prev=curr;
            curr=next;

        }
        head=prev;
    }
    public static void main(String[] args) {
        create_list ll=new create_list();
        ll.print();
        ll.Addfirst(1);
        ll.Addfirst(2);
        ll.print();
        ll.Addlast(3);
        ll.Addlast(4);
        ll.print();
        ll.Addmiddle(5, 2);
        ll.print();
        // System.out.println(  ll.itersearch(4));
        // System.out.println(  ll.itersearch(10));
        // System.out.println(ll.helper(5));
        // System.out.println(ll.helper(10));
        ll.reverse();
        ll.print();
        
        // ll.removefirst();
        // ll.print();
        // ll.removelast();
        // ll.print();
       
    
       
    }
}
