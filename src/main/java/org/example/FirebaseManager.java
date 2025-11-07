package org.example;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.*;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import java.util.concurrent.ExecutionException;

public class FirebaseManager {
    private final Firestore firestore;

    public FirebaseManager() throws Exception {
        if (FirebaseApp.getApps().isEmpty()) {
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(getClass()
                            .getResourceAsStream("/rpg1-24cad-firebase-adminsdk-fbsvc-fd7a2e0fd3.json")))
                    .build();

            FirebaseApp.initializeApp(options);
        }
        firestore = FirestoreClient.getFirestore();
    }

    public String salvarItem(Item item) throws ExecutionException, InterruptedException {
        if (item == null) return null;

        DocumentReference docRef = firestore.collection("itens").document();
        item.setId(docRef.getId());
        docRef.set(item).get();
        System.out.println("Item salvo com sucesso. ID: " + item.getId());
        return item.getId();
    }

    public Item buscarItem(String itemId) throws ExecutionException, InterruptedException {
        if (itemId == null || itemId.trim().isEmpty()) {
            System.out.println("ID do item inválido");
            return null;
        }

        DocumentSnapshot document = firestore.collection("itens").document(itemId).get().get();
        if (document.exists()) {
            Item item = document.toObject(Item.class);
            System.out.println("Item encontrado: " + item.getNome());
            return item;
        } else {
            System.out.println("Item não encontrado");
            return null;
        }
    }
}