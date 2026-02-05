/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carterweb;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author Arthur
 */
public class compras {
    private int id;
    private int usuarioId;
    private int produtoId;
    private String preco;
    private List<compras> listaCompras;
    

    public compras() {
        listaCompras = new ArrayList();
    }
    
    public void adicionarCompra(compras cp){
        listaCompras.add(cp);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(int produtoId) {
        this.produtoId = produtoId;
    }

    public String getPreco() {
        return preco;
    }

    public void setPreco(String preco) {
        this.preco = preco;
    }
}
