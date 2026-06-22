//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int numToExamine = 17;
    int remainder = numToExamine % 2;;

    System.out.println("Number to examine: " + numToExamine);

    if (remainder == 0) {
        System.out.println(numToExamine + " is Even");
    } else {
        System.out.println(numToExamine + " is odd");
    }
}
