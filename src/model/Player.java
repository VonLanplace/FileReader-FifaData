package model;

public class Player {
	private String name;
	private int age;
	private int overall;

	public Player() {
		super();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getOverall() {
		return overall;
	}

	public void setOverall(int overall) {
		this.overall = overall;
	}

	@Override
	public String toString() {
		StringBuffer text = new StringBuffer();
		text.append("Player [");

		if (!name.isEmpty())
			text.append("name=").append(name);
		if (age != 0)
			text.append(", age=").append(age);
		if (overall != 0)
			text.append(", overall=").append(overall);

		text.append("]");
		return text.toString();
	}
}
