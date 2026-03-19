package frc.robot.Constants;


public final class Hopper {

    
    public static final int MOTOR1_MOTOR_CAN_ID = 62;

    public static final class Setpoints {
        public static final double UP = -.7;   
        public static final double dUP = 1.0;
         public static final double duUP = 1.3;
         public static final double duuUP = -1.7;
        public static final double DOWN = -.25; 
        public static final double STOP = 0.0;  
        private Setpoints() {
            
        }
    } 

    private Hopper() {
       
    }
}
