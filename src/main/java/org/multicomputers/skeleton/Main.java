package org.multicomputers.skeleton;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.multicomputers.skeleton.hardware.CPU;
import org.multicomputers.skeleton.hardware.Computer;
import org.multicomputers.skeleton.hardware.GPU;
import org.multicomputers.skeleton.hardware.HDD;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public final static Logger LOGGER = LogManager.getLogger("multicomputers-skeleton");
    public static Path path = Path.of(System.getProperty("user.home"), ".multicomputers");

    public static void main(String[] args) {
        LOGGER.info("// MultiComputers -- Skeleton for Java 16+ //");

        if (args.length == 0) {
            LOGGER.info("No arguments! All disk data located at %s".formatted(path.toString()));
        } else {
            path = Path.of(args[0]);
            LOGGER.info("Setting disk data location to %s".formatted(path.toString()));
        }

        try {
            Files.createDirectories(path);
        } catch (IOException e) {
            LOGGER.fatal(e);
        }

        CPU CPU = new CPU("Saw Core 9");
        GPU GPU = new GPU("Saw 3090 Ti+");
        List<HDD> HDDs = new ArrayList<>();
        HDDs.add(new HDD("Saw Disk 512", 512));

        Computer computer = new Computer(CPU, GPU, 512, HDDs);

        LOGGER.info("CPU UUID: %s".formatted(computer.CPU.UUID));
        LOGGER.info("Where is disk data: %s".formatted(computer.HDDs.get(0).path));

        computer.EEPROM = "print(\"Hello, MultiComputers!\")";
        computer.run();
    }
}