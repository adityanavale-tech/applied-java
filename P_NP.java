public class P_NP {
    public static void main(String[] args) {
        Kattio io = new Kattio();

        int cases = io.nextInt();
        //Num of caseds
        String input;
        String requiredOutput;
        //Real
        for(int i = 0; i < cases;i++){
            input = io.nextLine(); //P
            requiredOutput = io.nextLine(); //NP
            // char[] array1 = input.toCharArray();
            // char[] array2 = requiredOutput.toCharArray();
            // char[] array1Changed = new char[array2.length];
            long PS = input.chars().filter(ch -> ch == 'P').count();
            long PS2 = requiredOutput.chars().filter(ch -> ch == 'P').count();
            if(PS == PS2){
                io.print("YES");
            }else{
                io.print("NO");
            }
            if(input.indexOf('P') == -1 && requiredOutput.indexOf('P') == -1){
                io.print("NO");
            }
            if(requiredOutput.indexOf('P') < requiredOutput.indexOf('N')){
                io.print("NO");
            }
        }
        io.flush();
    }
}