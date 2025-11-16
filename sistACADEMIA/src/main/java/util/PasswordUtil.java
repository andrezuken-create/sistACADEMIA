/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Classe utilitária para hashing de senhas.
 * RF01: Armazenar senhas em hash (ex: SHA-256).
 */
public class PasswordUtil {

    /**
     * Gera um hash SHA-256 para uma senha fornecida.
     * * @param password A senha em texto puro.
     * @return O hash SHA-256 da senha em formato hexadecimal.
     */
    public static String hashPassword(String password) {
        try {
            // Obtém uma instância do algoritmo de hash SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            
            // Gera o hash dos bytes da senha (usando UTF-8)
            byte[] encodedhash = digest.digest(
                    password.getBytes(StandardCharsets.UTF_8));

            // Converte o array de bytes em uma representação hexadecimal
            return bytesToHex(encodedhash);
            
        } catch (NoSuchAlgorithmException e) {
            // Isso não deve acontecer se o SHA-256 for suportado
            throw new RuntimeException("Algoritmo SHA-256 não encontrado", e);
        }
    }

    /**
     * Converte um array de bytes em uma string hexadecimal.
     */
    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (int i = 0; i < hash.length; i++) {
            String hex = Integer.toHexString(0xff & hash[i]);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
    
    /**
     * Compara uma senha em texto puro com um hash armazenado.
     * * @param plainPassword A senha digitada pelo usuário.
     * @param hashedPassword O hash armazenado no banco de dados.
     * @return true se as senhas corresponderem, false caso contrário.
     */
    public static boolean checkPassword(String plainPassword, String hashedPassword) {
        String hashOfPlainPassword = hashPassword(plainPassword);
        return hashOfPlainPassword.equals(hashedPassword);
    }
}