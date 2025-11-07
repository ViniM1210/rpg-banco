package org.example;

import org.example.FirebaseManager;
import org.example.Item;

public class Main {
    public static void main(String[] args) throws Exception {
        FirebaseManager firebase = new FirebaseManager();

        Item espada = new Item("Espada Longa", "Uma espada poderosa", 50, "Arma", 100);
        firebase.salvarItem(espada);
    }
}
