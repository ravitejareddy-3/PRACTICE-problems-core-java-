
public class Company {
	String manager ;
	String director;
	String hr;
	String team_leader ;
	String employe;
	String cleark;
	
	Company( String manager ,String director,String hr,
			String team_leader ,String employe,String cleark){
		this.manager=manager;
		this.director =director;
		this.hr=hr;
		this.team_leader=team_leader;
		this.employe=employe;
		this.cleark=cleark;
		
	}
	void show() {
		System.out.println(manager);
		System.out.println(director);
		System.out.println(hr);
		System.out.println(team_leader);
		System.out.println(employe);
		System.out.println(cleark);
		
	}
	
	Company(Company c2,String employe,String cleark){
		this.manager=c2.manager;
		this.director=c2.director;
		this.hr=c2.hr;
		this.team_leader=c2.team_leader;
		this.employe=employe;
		this.cleark=cleark;
	}
	

	public static void main(String[] args) {
		Company c= new Company("prabhas","rajamouli","rana",
				"baahu","balla","kattappa");
		c.show();
		Company c3= new Company(c,"naag","sandeep");
		c3.show();
	}

}
