package service;

import model.Utilisateur;
import service.impl.UtilisateurServiceImpl;

public class AuthService {
    private UtilisateurService userService = new UtilisateurServiceImpl();

    public Utilisateur login(String username, String password) {
        Utilisateur u = userService.trouverParUsername(username);
        if (u != null && u.getPassword().equals(password)) {
            return u;
        }
        return null;
    }
}

