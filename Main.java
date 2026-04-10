// ONLY main method
    public static void main(String[] args) {

        GoodsBogie rectangular = new RectangularBogie();
        GoodsBogie cylindrical = new CylindricalBogie();

        // Safe assignment
        cylindrical.assignCargo("Petroleum");

        // Unsafe assignment (handled)
        rectangular.assignCargo("Petroleum");

        // Program continues
        rectangular.assignCargo("Coal");

        System.out.println("Final Rectangular Cargo: " + rectangular.getCargoType());
        System.out.println("Final Cylindrical Cargo: " + cylindrical.getCargoType());
    }
}