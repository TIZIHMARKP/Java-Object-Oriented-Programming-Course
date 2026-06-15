package interfaces;

interface Bicycle {

    // N|B: Interfaces are only for contracts or specifications
    // In abstract class, we can write/define a concrate behavior or method

    void applyBrake(int decrement);

    void speedUp(int increment);
}
