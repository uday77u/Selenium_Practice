package scripts;

import generic.fetch_the_data;

public class enter_single_value {

	public static void main(String[] args) {
		for(int n=1;n<=13;n++) {
		fetch_the_data.get_data("Sheet1", n, 3);
		}

	}

}


