public class Cat {
	
	private String Color;
	
	public Cat() {
		this.Color="white";
	}
	public void setColor(String newColor) {
		this.Color = newColor;
	}
	public String getColor() {
		return this.Color;
	}
	public void pet() {
		System.out.println("the cat meows in enjoyment.");
	}
}