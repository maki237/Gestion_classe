	package Gestion_classe;
	import java.util.Scanner;
	public class Matiere {

	
	private String code;
	private String libelle;
	private int coefficient;
	
	public Matiere() {
			
		             }
	
	public void matiere( String code, String libelle , int coefficient) {
		
		this.code = code;
		this.libelle = libelle;
		this.coefficient = coefficient;
	}
	 public String getCode() {
	        return code;
	    }

	    // SETTER matricule
	    public void setlibelle(String Libelle) {
	        this.code = code;
	    }
	    public String getLibelle() {
	        return libelle;
	    }

	    // SETTER matricule
	    public void setLibelle(String Libelle) {
	        this.libelle = libelle ;
	    }
	    public String getcoefficient() {
	        return code;
	    }

	    // SETTER matricule
	    public void setCoefficient(int coefficient) {
	        this.coefficient = coefficient;
	    
	    }
	   // Remplacement de afficherInfos() par toString()
    @Override
    public String toString() {

        return "code : " + code +
               "\nlibelle : " + libelle +
               "\ncoefficient : " +coefficient;
    }

	public double getCoefficient() {
		// TODO Auto-generated method stub
		return 0;
	}
    }
	    
	
	
	
	
	
	

