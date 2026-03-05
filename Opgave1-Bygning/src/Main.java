public class Main {
    public static void main(String[] args){

        //Bygning
        Building building = new Building("Hjem");

        // Rum 1
        Room Livingroom = new Room("Stue");
            Livingroom.addLamp(new Lamp(60, true));
            Livingroom.addLamp(new Lamp(60, true));
            Livingroom.addLamp(new Lamp(100, true));
            Livingroom.addWindow(new Window(120,250));
            Livingroom.addWindow(new Window(120, 90));

        // Rum 2
        Room Kitchen = new Room("Køkken");
            Kitchen.addLamp(new Lamp(40,false));
            Kitchen.addLamp(new Lamp(60, false));
            Kitchen.addLamp(new Lamp(40, false));
            Kitchen.addWindow(new Window(60,60));

        // Rum 3
        Room Bedroom = new Room("Soveværelse");
            Bedroom.addLamp(new Lamp(30, true));
            Bedroom.addLamp(new Lamp(30, true));
            Bedroom.addLamp(new Lamp(60, false));
            Bedroom.addWindow(new Window(100,120));
            Bedroom.addWindow(new Window(120,120));

        //Tilføj rum til bygningern
        building.addRoom(Livingroom);
        building.addRoom(Kitchen);
        building.addRoom(Bedroom);

        //Print hele bygningen
        building.printBuilding();

    }
}
