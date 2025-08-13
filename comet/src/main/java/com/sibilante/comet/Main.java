package com.sibilante.comet;

import java.util.Random;
import ml.comet.experiment.ExperimentBuilder;
import ml.comet.experiment.OnlineExperiment;

public class Main {


  public static void main(String[] args) {
    try (OnlineExperiment experiment = ExperimentBuilder.OnlineExperiment()
        .withProjectName("someProject")
        .withWorkspace("someWorkspace")
        .withApiKey("someApiKey")
        .build()) {
      experiment.logParameter("batch_size", "532");
      experiment.logParameter("learning_rate", "0.0001");

      Random random = new Random();

      for (int step = 0; step < 100; step++) {
        double rand_val = random.nextDouble() * (0.4 - (-0.4)) + (-0.4);
        double value = 1 + step + rand_val;

        // Calculate metrics
        double accuracy = Math.log(value) / 5.0;
        double loss = 5.0 - Math.log(value);

        experiment.logMetric("accuracy", accuracy, step);
        experiment.logMetric("loss", loss, step);

        //exp.log_metrics({'accuracy': accuracy, 'loss': loss}, step=step)
      }
    } catch (Exception e) {
      e.printStackTrace();
    }


  }
}