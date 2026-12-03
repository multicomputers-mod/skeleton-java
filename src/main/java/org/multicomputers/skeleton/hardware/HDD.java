package org.multicomputers.skeleton.hardware;

import org.multicomputers.skeleton.Main;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class HDD extends Component {
    public Path path;
    public int size;
    private int used;

    public HDD(String name, int size) {
        super(name);
        this.size = size;
        try {
            path = Main.path.resolve(UUID);
            Files.createDirectory(path);
        } catch (IOException e) {
           Main.LOGGER.fatal(e);
        }
    }

    public Boolean checkSpace(int file_size) {
        return used + file_size <= size;
    }

    public void writeFile() {
        //TODO
    }
}
