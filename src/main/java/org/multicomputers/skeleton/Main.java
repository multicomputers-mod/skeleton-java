package org.multicomputers.skeleton;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.multicomputers.skeleton.hardware.CPU;
import org.multicomputers.skeleton.hardware.Computer;
import org.multicomputers.skeleton.hardware.GPU;

public class Main {
    public static void main(String[] args) {
        final Logger LOGGER = LogManager.getLogger("multicomputers-skeleton");

        LOGGER.info("// MultiComputers -- Skeleton for Java 16+ //");

        CPU CPU = new CPU("Saw Core 9");
        GPU GPU = new GPU("Saw 3090 Ti+");
        Computer computer = new Computer(CPU, GPU, 512);

        LOGGER.info("CPU UUID: %s".formatted(computer.CPU.UUID));
    }
}