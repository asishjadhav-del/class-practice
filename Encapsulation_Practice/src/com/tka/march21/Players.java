package com.tka.march21;

public class Players {
	private int Runs;
	private int Wicket ;
	private int JerseyNo;
	private String TeamName;
	private int Matches ;
	

	public Players(int i, int j, String string, int k, int l) {
		// TODO Auto-generated constructor stubthis.Runs =Runs;
		this.Wicket =Wicket;
		this.TeamName =TeamName;
		this.JerseyNo =JerseyNo;
		this.Matches =Matches;
	}

	public void players(int Runs,int Wicket,String TeamName,int JerseyNo,int Matches) {
		this.Runs =Runs;
		this.Wicket =Wicket;
		this.TeamName =TeamName;
		this.JerseyNo =JerseyNo;
		this.Matches =Matches;
	}
	
	public int getRuns() {
		return Runs;
	}
	public int getWicket() {
		return Wicket;
	}
	public int getJerseyNo() {
		return JerseyNo;
	}
	public String getTeamName() {
		return TeamName;
	}
	public int getMatches() {
		return Matches;
	}
	public void setRuns(int runs) {
		Runs = runs;
	}
	public void setWicket(int wicket) {
		Wicket = wicket;
	}
	public void setJerseyNo(int jerseyNo) {
		JerseyNo = jerseyNo;
	}
	public void setTeamName(String teamName) {
		TeamName = teamName;
	}
	public void setMatches(int matches) {
		Matches = matches;
	}
	@Override
	public String toString() {
		return "Student [Runs=" + Runs + ", Wicket=" + Wicket + ", JerseyNo=" + JerseyNo + ", TeamName=" + TeamName
				+ ", Matches=" + Matches + "]";
	}
	
	
	
	
	
}
