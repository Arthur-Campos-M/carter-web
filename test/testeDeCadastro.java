/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import carterweb.usuario;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Arthur
 */
public class testeDeCadastro {
    
    public testeDeCadastro() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    // TODO add test methods here.
    // The methods must be annotated with annotation @Test. For example:
    //
    // @Test
    // public void hello() {}
    
    @Test
    public void testaCadastro() throws Exception{
        usuario usuario = new usuario();
        usuario.setNome("João");
        usuario.setEmail("Joaomunizmuniz@gmail.com");
        usuario.setCpf("111.222.333-44");
        usuario.setDataNascimento("20/07/1972");
        usuario.setTelefone("11 95870-3224");
        usuario.setSenha("batista"); 

        usuario.adicionarUsuario(usuario);
        assertEquals("João", usuario.getNome());
    }
}
