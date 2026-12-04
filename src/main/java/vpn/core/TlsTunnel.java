package vpn.core;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.SocketException;
import javax.net.ssl.SSLSocket;

public final class TlsTunnel implements Closeable {
    public static final int MTU = PacketFrames.MAX_PACKET_SIZE;

    private final SSLSocket socket;
    private final DataInputStream input;
    private final DataOutputStream output;

    TlsTunnel(SSLSocket socket) throws IOException {
        this.socket = socket;
        input = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
        output = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream()));
    }

    public String protocol() {
        return socket.getSession().getProtocol();
    }

    public String cipherSuite() {
        return socket.getSession().getCipherSuite();
    }

    public void setReadTimeout(int milliseconds) throws SocketException {
        socket.setSoTimeout(milliseconds);
    }

    public void send(byte[] packet) throws IOException {
        PacketFrames.write(output, packet);
    }

    public byte[] receive() throws IOException {
        return PacketFrames.read(input);
    }

    @Override
    public void close() throws IOException {
        socket.close();
    }
}
