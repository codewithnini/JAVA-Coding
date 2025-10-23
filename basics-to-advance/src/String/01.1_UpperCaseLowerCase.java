package String;

// Write a java programm to convert lowercase to upercase and uppercase to lowercase by not using in-built methods.

class UperCaseLowerCase {
    public static void main(String[] args) {
        String strl = "codewithnini";
        String stru = "CODEWITHNINI";
        // Convert lower-case to upper-case
        String stl = "";
        for(int i =0 ;i<strl.length(); i++){
            int ascii = (int) strl.charAt(i);
            if(ascii>=97 && ascii<=122 ){
                stl+= (char) (ascii-32);
            }
            else{
                stl+=strl.charAt(i);
            }
        }
        System.out.println(stl);

        // Convert upper-case to lower-case
        String stu = "";
        for(int j =0 ;j<stru.length(); j++){
            int ascii = (int) stru.charAt(j);
            if(ascii>=65 && ascii<=90 ){
                stu+= (char) (ascii+32);
            }
            else{
                stu+=stru.charAt(j);
            }
        }
        System.out.println(stu);
    }
}
