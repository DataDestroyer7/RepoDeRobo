package org.firstinspires.ftc.teamcode.subsystem;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public class position {
    private final PoseFactory p = PoseFactory.degrees();
    private final Pose startPose = p.of(0, 0, 0);
    public Pose savedPose = p.of(0, 0, 0);
    public void storePose(Pose input){
        savedPose = input;
    }
}
