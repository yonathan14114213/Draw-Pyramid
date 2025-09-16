class Main {
    public static void main(String[] args) {
        drowPyramid(100);
    }
    static private void drowPyramid(int mxLength){
        int c = mxLength;
        boolean isDown  = true;
        String msg = "";
        while (c<mxLength+1){
            for(int i = 0; i<Math.floor((mxLength-c)/2);i++){
                msg+=" ";
            }
            for(int i = 0; i<c;i+=1){
                msg+="*";
            }
            System.out.println(msg);
            msg = "";
            if(c<=2){
                isDown = false;
            } 
            if(isDown) {
                c-=2;
            } else {
                c+=2;
            }
        }
    }
}
