public class DiynamicArray {
    private int[] array;
    private int index;
    public DiynamicArray(){
        array=new int[2];
        index=0;
    }
    public void add(int value){
        if(index==array.length){
            resaize();
        }
        array[index]=value;
        index++;
    }
    private void resaize(){
        int [] newArray=new int [array.length*2];
        for (int i = 0; i <array.length ; i++) {
            newArray[i]=array[i];

        }
        array=newArray;
    }

    public void print(){
        for (int i = 0; i < index; i++) {
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }
}
