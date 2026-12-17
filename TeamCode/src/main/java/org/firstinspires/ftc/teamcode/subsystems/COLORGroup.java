package org.firstinspires.ftc.teamcode.subsystems;

import static org.firstinspires.ftc.teamcode.subsystems.Constants.IntakeConstants.counter;
import static org.firstinspires.ftc.teamcode.subsystems.Constants.IntakeConstants.previous;

import dev.nextftc.control.filters.Debouncer;
import dev.nextftc.control.filters.EdgeCounterFilter;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.telemetry.Telemetry;

public class COLORGroup implements Mechanism {
    private final colorSensor colorsensor;
    private final aShooter aShooter;

    public COLORGroup( colorSensor colorsensor, aShooter aShooter) {
            this.colorsensor = colorsensor;
            this.aShooter = aShooter;
    }

    public boolean isRedDetected() {
        return colorsensor.redDetected(colorsensor.getHue());
    }


    @Override
    public void periodic() {
        Debouncer debouncer = new Debouncer(2, Debouncer.DebounceType.RISING );
       boolean filteredRed = debouncer.calculate(isRedDetected());
       if (isRedDetected() == true && previous == false) {
           counter = counter + 1;
           previous = true;
       }
       if (isRedDetected() == false && previous == true) {
           previous = false;
       }

       Telemetry.log("counter ", counter);
       Telemetry.log("is red detected, ", isRedDetected());
       Telemetry.log("filtered ", filteredRed);
       Telemetry.log("filteredRed and previous",filteredRed == true && previous == false );
    }



    public void Display(){
        if(colorsensor.redDetected(colorsensor.getHue())){
            aShooter.adjustHoodtoNectar(0.5).schedule();
        } else if (colorsensor.yellowDetected(colorsensor.getHue())){
            aShooter.adjustHoodtoPollen(0.9).schedule();
        } else {
            aShooter.adjusttoZero().schedule();
        }
    }

}
