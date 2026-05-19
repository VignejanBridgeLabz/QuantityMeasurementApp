package org.example;

public class QuantityMeasurementApp {

    public static class Feet {

        private final double value;
        public Feet(double value) {
            this.value = value;
        }
        public double getValue() {
            return value;
        }

        @Override
        public boolean equals(Object obj) {
            if(this == obj){
                return true;
            }
            if(obj == null || this.getClass() != obj.getClass()){
                return false;
            }

            Feet feet = (Feet) obj;
            return Double.compare(feet.value, value) == 0;
        }
    }

    public static class Inches{
        private final double value;
        public Inches(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }
        @Override
        public boolean equals(Object obj) {
            if(this == obj){
                return true;
            }
            if(obj == null || this.getClass() != obj.getClass()){
                return false;
            }
            Inches inches = (Inches) obj;
            return Double.compare(inches.value, value) == 0;
        }
    }

    public static boolean demonstrateFeetEquality(double value1,double value2){
         Feet feet1 = new Feet(value1);
         Feet feet2 = new Feet(value2);
         return feet1.equals(feet2);
    }
    public static boolean demonstrateInchesEquality(double value1,double value2){
        Inches inches1 = new Inches(value1);
        Inches inches2 = new Inches(value2);
        return inches1.equals(inches2);
    }

    public static void main(String[] args) {
        QuantityMeasurementApp.Feet feet1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet feet2= new QuantityMeasurementApp.Feet(1.0);

        System.out.println(feet1.equals(feet2));

        QuantityMeasurementApp.Inches inches = new QuantityMeasurementApp.Inches(1.0);
        QuantityMeasurementApp.Inches inches2 = new QuantityMeasurementApp.Inches(1.0);
        System.out.println(inches.equals(inches2));

        System.out.println("Feet Equality: " + demonstrateFeetEquality(2.0,2.0));
        System.out.println("Feet Equality: " + demonstrateFeetEquality(1.0,2.0));
        System.out.println("Inches Equality: " + demonstrateInchesEquality(2.0,2.0));
        System.out.println("Inches Equality: " + demonstrateInchesEquality(2.0,1.0));
    }
}
