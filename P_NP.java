public class P_NP {
    public static void main(String[] args) {
        Kattio io = new Kattio();

        int cases = io.nextInt();
        String input;
        int check = 0;
        String requiredOutput;
        input = io.nextLine(); //p
        requiredOutput = io.nextLine(); //NP
        char[] array1 = input.toCharArray();
        char[] array2 = requiredOutput.toCharArray();
        if(input.length() <= 2 && requiredOutput.length()<=2){
            io.print("NO");
        }

        for(int i = 0; i < cases; i++){
            input = io.nextLine();
            requiredOutput = io.nextLine();
            array1 = input.toCharArray();
            array2 = requiredOutput.toCharArray();

                //CHECKING LOGIC:
                for(int j = 0; j < array2.length;j++){
                    if(array1[j] == array2[j]){
                        check++;
                    }
                    if(check == array2.length){
                        io.print("YES");
                    }
                }
            }
        io.flush();
        }
    }
