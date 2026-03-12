package SLIDE1;

public class Xe {
	private String hangXe;
    private int namSanXuat;
     public Xe() {}
    public Xe(String hangXe, int namSanXuat) {
		super();
		this.hangXe = hangXe;
		this.namSanXuat = namSanXuat;
	}
	public String getHangXe(){
        return this.hangXe;
    }
    public void setHangXe(String hangXe){
       this.hangXe =hangXe;
    }

    public int getNamSanXuat() {
        return namSanXuat;
    }

    public void setNamSanXuat(int namSanXuat) {
        this.namSanXuat = namSanXuat;
    }

    @Override
    public String toString() {
        return "Xe{" + "hangXe=" + hangXe + ", namSanXuat=" + namSanXuat + '}';
    }

}
