package vpn.core;

import java.io.IOException;

public interface PacketDevice extends AutoCloseable {
    byte[] readPacket() throws IOException;

    void writePacket(byte[] packet) throws IOException;

    @Override
    void close() throws IOException;
}
