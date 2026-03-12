package model;

public class Livro {

   private Long id;
   private String titulo;
   private String autor;
   private int ano;
   private boolean disponivel;

     //construtor//

   public Livro(Long id, String titulo, String autor, int ano, boolean disponivel){
      this.id = id;
      this.titulo = titulo;
      this.autor = autor;
      this.ano = ano;
      this.disponivel = disponivel;
   }



      //getters//

   public Long getId() {
      return id;
   }
   public int getAno() {
      return ano;
   }
   public String getTitulo(){
      return titulo;
   }
   public String getAutor(){
      return autor;
   }
   public boolean isDisponivel(){
      return disponivel;
   }
      //setters//

   public void setId(Long id) {
      this.id = id;
   }

   public void setTitulo(String titulo) {
      this.titulo = titulo;
   }

   public void setAutor(String autor) {
      this.autor = autor;
   }

   public void setAno(int ano) {
      this.ano = ano;
   }

   public void setDisponivel(boolean disponivel) {
      this.disponivel = disponivel;
   }

   @Override
   public String toString() {
      return "Livro{" +
              "id=" + id +
              ", titulo='" + titulo + '\'' +
              ", autor='" + autor + '\'' +
              ", ano=" + ano +
              ", disponivel=" + disponivel +
              '}';
   }
}
