package com.innerclasses01;

public class State {
	private String stateName;

	public State(String stateName) {
		this.stateName = stateName;
	}

	class District {
		private String districtName;

		public District(String districtName) {
			this.districtName = districtName;
		}

		void showDetails() {
			System.out.println("State : " + stateName + ", District :  " + districtName);
		}

	}

	public static void main(String[] args) {
		State state = new State("Telangana");

		State.District district = state.new District("Hyderabad");
		district.showDetails();

	}
}
