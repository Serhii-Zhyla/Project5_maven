package project5;

import java.io.IOException;
public abstract class Operation {

    public abstract void apply(KeyValueManager manager, String... keys) throws IOException;
}
