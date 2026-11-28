public class BooleanCharacterBoxing {
    public static void main(String[] args) {
        Boolean flag = true;
        Character ch = 'x';

        boolean plainFlag = flag;
        char plainCh = ch;

        System.out.println("flag      : " + flag);
        System.out.println("plainFlag : " + plainFlag);
        System.out.println("ch        : " + ch);
        System.out.println("plainCh   : " + plainCh);

        Boolean fromText = Boolean.valueOf("false");
        System.out.println("valueOf(\"false\") : " + fromText);

        Character upper = Character.valueOf((char) (ch - 32));
        System.out.println("uppercase : " + upper);
        System.out.println("isLetter  : " + Character.isLetter(ch));
        System.out.println("flag && !fromText : " + (flag && !fromText));
    }
}
