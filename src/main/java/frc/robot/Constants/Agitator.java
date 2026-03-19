package frc.robot.Constants;


public final class Agitator {

    
    public static final int MOTOR2_MOTOR_CAN_ID = 21;

    public static final class Setpoints {
        public static final double UP = .4;   
        public static final double dUP = -.4;
        public static final double duUP = -.3;
        public static final double duuUP = 1.7;
        public static final double DOWN = -.25; 
        public static final double STOP = 0.0;  
        private Setpoints() {
            
        }
    }
    private Agitator() {
       
    }
}
