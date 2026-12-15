package common;

public class User {
	/** 名前 */
	private String name;

	/** 名前カナ */
	private String kana;

	/** 生年月日 */
	private String birthday;
	
	/** 血液型 */
	private String bloodType;
	
	/** 電話番号 */
	private String tel;

	public User() {

	}
	public User(String name, String kana, String birthday, String bloodType, String tel) {
		this.name = name;
		this.kana = kana;
		this.birthday = birthday;
		this.bloodType = bloodType;
		this.tel = tel;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getKana() {
		return kana;
	}
	public void setKana(String kana) {
		this.kana = kana;
	}
	public String getBirthday() {
		return birthday;
	}
	public void setBirthday(String birthday) {
		this.birthday = birthday;
	}
	public String getBloodType() {
		return bloodType;
	}
	public void setBloodType(String bloodType) {
		this.bloodType = bloodType;
	}
	public String getTel() {
		return tel;
	}
	public void setTel(String tel) {
		this.tel = tel;
	}
}