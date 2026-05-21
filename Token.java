public class Token {
	public TokenType type;
	public String text;
	public int level;

	public Token(TokenType type, String text) {
		this.type = type;
		this.text = text;
		this.level = 0;
	}

	public Token(TokenType type, String text,int level) {
		this.type = type;
		this.text = text;
		this.level = level;
	}

	@Override
	public String toString() {
		if (type==TokenType.HEADING) {
			return "Token(" + type + ", level=" + level + ",text=" + text + ")";
		}
		return "Token(" + type +", text=" + text + ")";
	}
}
