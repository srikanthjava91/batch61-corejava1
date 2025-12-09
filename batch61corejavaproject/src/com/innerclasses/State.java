package com.innerclasses;

public class State {
	private String stateName;

	public State(String stateName) {
		this.stateName = stateName;
	}

	// Member Inner Class
	public class District {
		private String districtName;

		public District(String districtName) {
			this.districtName = districtName;
		}

		public void showDetails() {
			System.out.println("State: " + stateName + ", District: " + districtName);
		}
	}

	public static void main(String[] args) {
		System.out.println("maina method started from Outer class ");
		State state = new State("Telangana");
		State.District district = state.new District("Medchal");
		district.showDetails();

		System.out.println(state.stateName);
	}
}
