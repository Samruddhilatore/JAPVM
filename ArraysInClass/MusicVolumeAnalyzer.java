class MusicVolumeAnalyzer {

    private String user;
    private int volume[] = new int[5];

    public void setVolume(String user, int a,int b,int c,int d,int e){
        this.user = user;
        volume[0]=a; 
        volume[1]=b; 
        volume[2]=c; 
        volume[3]=d; 
        volume[4]=e;
    }

    public void maxVolume(){
        int max = volume[0];
        for(int i=1;i<volume.length;i++)
            if(volume[i]>max) max=volume[i];

        System.out.println("User: "+user);
        System.out.println("Max Volume = "+max);
    }


    public static void main(String[] args) {

        MusicVolumeAnalyzer m = new MusicVolumeAnalyzer(); // object

        m.setVolume("Sam", 30, 45, 25, 60, 40);
        m.maxVolume();
    }
}
