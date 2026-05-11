package io.github.ievgenk.smartcardio.tcp.transport;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

/**
 * Synchronous APDU-over-TCP transport.
 *
 * <p>Frame format: 4-byte big-endian unsigned length followed by APDU bytes.
 * The response uses the same framing.</p>
 */
public final class ApduTcpTransport implements AutoCloseable {

  private static final int MAX_FRAME_LENGTH = 65536;

  private final String host;
  private final int port;

  private Socket socket;
  private DataInputStream in;
  private DataOutputStream out;

  public ApduTcpTransport(String host, int port) {
    if (host == null || host.isBlank()) {
      throw new IllegalArgumentException("host must not be blank");
    }
    if (port < 1 || port > 65535) {
      throw new IllegalArgumentException("port must be in range 1..65535");
    }
    this.host = host;
    this.port = port;
  }

  public synchronized void connect() throws IOException {
    if (socket != null && socket.isConnected() && !socket.isClosed()) {
      return;
    }

    socket = new Socket(host, port);
    socket.setTcpNoDelay(true);
    socket.setKeepAlive(true);

    out = new DataOutputStream(socket.getOutputStream());
    in = new DataInputStream(socket.getInputStream());
  }

  public synchronized byte[] exchange(byte[] apdu) throws IOException {
    if (apdu == null) {
      throw new IllegalArgumentException("apdu must not be null");
    }
    if (apdu.length > MAX_FRAME_LENGTH) {
      throw new IOException("APDU frame is too large: " + apdu.length);
    }

    connect();

    out.writeInt(apdu.length);
    out.write(apdu);
    out.flush();

    int responseLength = in.readInt();
    if (responseLength < 0 || responseLength > MAX_FRAME_LENGTH) {
      throw new IOException("Invalid response frame length: " + responseLength);
    }

    byte[] response = new byte[responseLength];
    in.readFully(response);
    return response;
  }

  @Override
  public synchronized void close() {
    closeQuietly(in);
    closeQuietly(out);
    closeQuietly(socket);
    socket = null;
    in = null;
    out = null;
  }

  private static void closeQuietly(AutoCloseable closeable) {
    if (closeable == null) {
      return;
    }
    try {
      closeable.close();
    } catch (Exception ignored) {
    }
  }
}
