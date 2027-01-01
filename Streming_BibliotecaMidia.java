package orientacao1;
import java.util.ArrayList;
import java.util.Scanner;
 interface Reproduzivel{
	
	 void reproduzir();
	 String getDetalhes();
 }
 

 abstract class Midia implements Reproduzivel{
	private String titulo;
	private int duracaoSegundos;
	
	public Midia(String titulo,int duracaoSegundos) {
		this.titulo = titulo;
		this.duracaoSegundos = duracaoSegundos;
	}
	public String getTitulo() {
		return titulo;
	}
	public int getDuracaoSegundos() {
		return duracaoSegundos;
	}
	
}
class Musica extends Midia{
	private String artista;
	
	public Musica(String titulo,String artista,int duracaoSegundos){
		super(titulo,duracaoSegundos);
		this.artista = artista;
	}
	@Override
	public void reproduzir(){
		System.out.println("🎵 Tocando a musica: "+getTitulo()+"-"+artista);
	}
	@Override
	public String getDetalhes() {
		return "[MUSICA]"+getTitulo()+" ("+artista+") -"+getDuracaoSegundos()+"s";
	}
	
}
class PodCast extends Midia{
	private String apresentador;
	public PodCast(String titulo,String apresentador,int duracaoSegundos){
		super(titulo,duracaoSegundos);
		this.apresentador = apresentador;
	}
    @Override
	public void reproduzir() {
		System.out.println("🎙️ Reproduzindo episódio: "+getTitulo()+" com "+apresentador);
	}
    @Override
	public String getDetalhes() {
		return "[PodCast]"+getTitulo()+" (Host: "+apresentador+" ) -"+getDuracaoSegundos()+"s";
	}
}
class playList{
	private String nome;
	private ArrayList<Midia> itens;
	private Midia midiaAtual;
	
   public playList(String nome) {
	   this.nome = nome;
	   this.itens = new ArrayList<>();
	   this.midiaAtual = null;
   }
   public void adicionarMidia(Midia M) {
	   itens.add(M);
	   System.out.println("Sua mídia "+M.getTitulo()+" foi adicionada com sucesso a playList "+this.nome+"!");
   }
   public void tocarPorTitulo(String titulo) {
	  
		  
		   for(int i = 0;i<itens.size();i++) {
			 if(itens.get(i).getTitulo().equalsIgnoreCase(titulo)) {
				 this.midiaAtual = itens.get(i);
				 this.midiaAtual.reproduzir();
				 return;
			 }
			 
	   }
		   System.out.println("Mídia não encontrada na playlist.");
	   
   }
   public void mostrarTocandoAgora() {
	   if(midiaAtual != null) {
		   System.out.println("Tocando agora: " + this.midiaAtual.getDetalhes());
	    } else {
	        System.out.println("Nenhuma mídia em reprodução no momento.");
	    }
	   }
   public int calculoTempoTotal() {
	 int tempoTotal = 0;
	 for(int i = 0;i<itens.size();i++) {
		
			 tempoTotal += itens.get(i).getDuracaoSegundos();
		 
	 }
	 System.out.println("Tempo total da playlist: " + tempoTotal + " segundos.");
	   return tempoTotal;
   }
   public void listarMidias() {
	   System.out.println("%n --- Playlist:" + this.nome +  "---");
	   
	   if(itens.isEmpty()) {
		   System.out.println("A playlist está vazia.");
	   }
	   else{
		   for(int i = 0;i<itens.size();i++) {
			   System.out.println((i + 1) + ". " + itens.get(i).getDetalhes());
		   }
	   }
   }
	
}
public class Streming_BibliotecaMidia {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		System.out.print("Digite o nome da sua Playlist: ");
	    String nomePlaylist = leia.nextLine();
	    playList minhaPlayList = new playList(nomePlaylist);
	    
        int contador = 0;
        while(contador != 6) {
        	System.out.println("Digte 1 para adicionar uma musica a playList.");
        	System.out.println("Digite 2 para adicionar um podCast a playList.");
        	System.out.println("Difite 3 para tocar uma midia(buscada pelo titulo).");
        	System.out.println("Digite 4 para ver oque esta tocando agora.");
        	System.out.println("Digite 5 para uma lista de todas as midias e o tempo total em segundos.");
        	System.out.println("Digite 6 para sair.");
        	System.out.println("opçao:");
        	contador = leia.nextInt();
        	leia.nextLine();
        	
        	if(contador == 1) {
        		System.out.println("Digite o titulo da faixa: ");
        		String titulo = leia.nextLine();
        		System.out.println("Digite o nome do artista: ");
        		String artista = leia.nextLine();
        		System.out.println("Digite o total de duraçao da faixa(em segundos): ");
        		int duracaoSegundos = leia.nextInt();
        		
        		Musica minhaMusica = new Musica(titulo,artista,duracaoSegundos);
        		minhaPlayList.adicionarMidia(minhaMusica);
        		
        		System.out.println("Sua musica foi adicionada a playList com sucesso!!");
        	}
        	else if(contador == 2) {
        		System.out.println("Digite o titulo do podCast: ");
        		String titulo = leia.nextLine();
        		System.out.println("Digite o nome do apresentador: ");
        		String apresentador = leia.nextLine();
        		System.out.println("Digite o total de duraçao do podCast(em segundos): ");
        		int duracaoSegundos = leia.nextInt();
        		
        		PodCast meuPodCast = new PodCast(titulo,apresentador,duracaoSegundos);
        		minhaPlayList.adicionarMidia(meuPodCast);
        		System.out.println("Seu PodCast foi adicionado com sucesso a playList!!");
        	}
        	else if(contador == 3) {
        		System.out.println("Digite o nome da midia procurada: ");
        		String titulo = leia.nextLine();
        		
        		minhaPlayList.tocarPorTitulo(titulo);
        		
        	}
        	else if(contador == 4 ) {
        		minhaPlayList.mostrarTocandoAgora();
        	}
        	else if(contador == 5) {
        		minhaPlayList.listarMidias();
        		minhaPlayList.calculoTempoTotal();
        	}
        }
	}

}
