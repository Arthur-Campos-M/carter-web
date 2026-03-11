/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package carterweb;

/**
 *
 * @author Arthur
 */
public class CarterWeb {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        usuario usuario = new usuario();
        usuario.setNome("Arthur");
        usuario.setEmail("Arthurmuniz@gmail.com");
        usuario.setCpf("234.765.890-51");
        usuario.setDataNascimento("13/04/2009");
        usuario.setTelefone("11 98907-3224");
        usuario.setSenha("ferrari"); 
        
        usuario.adicionarUsuario(usuario);
        System.out.println("Usuário cadastrado com sucesso");
        
        cartoesSalvos cartao = new cartoesSalvos();
        cartao.setId(1);
        cartao.setNumeroCartao("Arthur Muniz");
        cartao.setNomeCartao("4444 7777 9999 4797");
        cartao.setValidade("12/30");
        cartao.setCvv("566");

        cartao.adicionarCartao(cartao);
        System.out.println("Cartão cadastrado com sucesso");
    }
    
}
