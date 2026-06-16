package calculator;

public class Add implements Operate {

    // @Override is an annotation (hint to compiler) that we are overriding a method
    // And this tells the compila: "I'm implementing the method from the interface"
    @Override
    public Double getResult(Double... numbers){
        Double sum = 0.0;

        for(Double num : numbers){
            sum += num;
        }

        return sum;
    }

}
