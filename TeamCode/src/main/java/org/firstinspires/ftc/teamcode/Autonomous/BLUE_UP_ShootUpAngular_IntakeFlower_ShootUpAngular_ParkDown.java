/* ============================================================= *
 *                 Turtle Tracer — Auto-Generated                *
 *                                                               *
 *  Version: 2.7.1.                                              *
 *  Copyright (c) 2026 Matthew Allen                             *
 *                                                               *
 *  THIS FILE IS AUTO-GENERATED — DO NOT EDIT MANUALLY.          *
 *  Changes will be overwritten when regenerated.                *
 * ============================================================= */

package org.firstinspires.ftc.teamcode.Commands.AutoCommands;

import static com.pedropathing.api.Paths.curve;
import static com.pedropathing.api.Paths.line;
import static com.pedropathing.api.Paths.path;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Disabled
@Autonomous(
  name = "BLUE_UP_ShootUpAngular_IntakeFlower_ShootUpAngular_ParkDown",
  group = "Autonomous"
)
@Configurable // Panels
public class BLUE_UP_ShootUpAngular_IntakeFlower_ShootUpAngular_ParkDown
  extends OpMode
{

  private TelemetryManager panelsTelemetry; // Panels Telemetry instance
  public Follower follower; // Pathing follower instance
  private final PoseFactory p = PoseFactory.degrees();
  private int pathState; // Current autonomous path state (state machine)
  private ElapsedTime pathTimer; // Timer for path state machine
  private Paths paths; // Paths defined in the Paths class

  @Override
  public void init() {
    panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    // ...
    panelsTelemetry.debug("Status", "Initialized");
    panelsTelemetry.update(telemetry);

    follower = Constants.create(hardwareMap);
    follower.setPose(p.of(37.000, 134.600, -90.000));

    pathTimer = new ElapsedTime();
    paths = new Paths(follower); // Build paths
  }

  @Override
  public void loop() {
    follower.update(); // Update follower
    pathState = autonomousPathUpdate(); // Update autonomous state machine

    // Log values to Panels and Driver Station
    panelsTelemetry.debug("Path State", pathState);
    panelsTelemetry.debug("X", follower.pose().x());
    panelsTelemetry.debug("Y", follower.pose().y());
    panelsTelemetry.debug("Heading", follower.pose().heading());
    panelsTelemetry.update(telemetry);
  }

  public static class Paths {

    private static final PoseFactory p = PoseFactory.degrees();
    public Path line1;
    public Path line2;
    public Path line3;
    public Path line4;

    public Paths(Follower follower) {
      // Max speeds are set through Constants.foresightConfig (Pedro's "Modifying Constants").
      // If the build fails with "cannot find symbol ... foresightConfig", your Constants class needs a public static ForesightConfig foresightConfig that your Follower is built from.
      line1 = curve(
        p.of(37.000, 134.600, 0.0),
        p.of(37.000, 119.841, 0.0),
        p.of(44.868, 116.169, 0.0)
      )
        .linear(Math.toRadians(-90), Math.toRadians(-60))
        .with(Constants.foresightConfig.maxVelocityConstraint.at(31.0));

      line2 = line(
        p.of(44.868, 116.169, 0.0),
        p.of(48.500, 128.176, 0.0)
      ).constant(Math.toRadians(90));

      line3 = line(
        p.of(48.500, 128.176, 0.0),
        p.of(44.868, 116.169, 0.0)
      ).constant(Math.toRadians(90));

      line4 = line(
        p.of(44.868, 116.169, 0.0),
        p.of(12.717, 92.000, 0.0)
      ).constant(Math.toRadians(-60));
    }
  }

  public int autonomousPathUpdate() {
    switch (pathState) {
      case 0:
        follower.follow(paths.line1);
        setPathState(1);
        break;
      case 1:
        if (!follower.isBusy()) {
          setPathState(2);
        }
        break;
      case 2:
        follower.hold(follower.pose().withHeading(-1.047));
        follower.algorithm().reset();
        setPathState(3);
        break;
      case 3:
        if (
          Math.abs(
            com.pedropathing.utils.Angle.error(
              follower.pose().heading(),
              -1.047
            )
          ) < 0.01
        ) {
          setPathState(4);
        }
        break;
      case 4:
        setPathState(5);
        break;
      case 5:
        if (pathTimer.milliseconds() > 3000) {
          setPathState(6);
        }
        break;
      case 6:
        follower.hold(follower.pose().withHeading(1.571));
        follower.algorithm().reset();
        setPathState(7);
        break;
      case 7:
        if (
          Math.abs(
            com.pedropathing.utils.Angle.error(follower.pose().heading(), 1.571)
          ) < 0.01
        ) {
          setPathState(8);
        }
        break;
      case 8:
        follower.follow(paths.line2);
        setPathState(9);
        break;
      case 9:
        if (!follower.isBusy()) {
          setPathState(10);
        }
        break;
      case 10:
        setPathState(11);
        break;
      case 11:
        if (pathTimer.milliseconds() > 3000) {
          setPathState(12);
        }
        break;
      case 12:
        follower.follow(paths.line3);
        setPathState(13);
        break;
      case 13:
        if (!follower.isBusy()) {
          setPathState(14);
        }
        break;
      case 14:
        follower.hold(follower.pose().withHeading(-1.047));
        follower.algorithm().reset();
        setPathState(15);
        break;
      case 15:
        if (
          Math.abs(
            com.pedropathing.utils.Angle.error(
              follower.pose().heading(),
              -1.047
            )
          ) < 0.01
        ) {
          setPathState(16);
        }
        break;
      case 16:
        setPathState(17);
        break;
      case 17:
        if (pathTimer.milliseconds() > 3000) {
          setPathState(18);
        }
        break;
      case 18:
        follower.follow(paths.line4);
        setPathState(19);
        break;
      case 19:
        if (!follower.isBusy()) {
          setPathState(20);
        }
        break;
      case 20:
        requestOpModeStop();
        pathState = -1;
        break;
    }
    return pathState;
  }

  public void setPathState(int pState) {
    pathState = pState;
    pathTimer.reset();
  }
}
