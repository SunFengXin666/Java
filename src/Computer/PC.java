package Computer;

public class PC {
   private CPU cpu;
   private HardDisk HD;

    public CPU getCpu() {
        return cpu;
    }

    public void setCpu(CPU c) {
        this.cpu = c;
    }

    public HardDisk getHD() {
        return HD;
    }

    public void setHD(HardDisk h) {
        this.HD = h;
    }
    public PC(){

    }
    public void show(){
        System.out.println("cpu速度为："+cpu.getSpeed());
        System.out.println("硬盘速度为："+HD.getAmount());
    }
}
