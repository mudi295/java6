package tugas_pbo;

public class MacBook implements Laptop {
    private int volume;
    private boolean isPowerOn;

    public MacBook() {
        this.volume = 50;
        this.isPowerOn = false;
    }

    @Override
    public void powerOn() {
        isPowerOn = true;
        System.out.println("MacBook Menyala... Dinggg!");
    }

    @Override
    public void powerOff() {
        isPowerOn = false;
        System.out.println("MacBook Dimatikan.");
    }

    @Override
    public void volumeUp() {
        if (isPowerOn) {
            if (this.volume == MAX_VOLUME) {
                System.out.println("Volume MacBook sudah maksimal (100%)");
            } else {
                this.volume += 10;
                System.out.println("Volume MacBook sekarang: " + this.volume + "%");
            }
        } else {
            System.out.println("Nyalakan MacBook terlebih dahulu!");
        }
    }

    @Override
    public void volumeDown() {
        if (isPowerOn) {
            if (this.volume == MIN_VOLUME) {
                System.out.println("Volume MacBook sunyi (0%)");
            } else {
                this.volume -= 10;
                System.out.println("Volume MacBook sekarang: " + this.volume + "%");
            }
        } else {
            System.out.println("Nyalakan MacBook terlebih dahulu!");
        }
    }
}