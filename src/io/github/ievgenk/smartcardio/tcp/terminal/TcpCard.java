package io.github.ievgenk.smartcardio.tcp.terminal;

import io.github.ievgenk.smartcardio.tcp.transport.ApduTcpTransport;
import javax.smartcardio.ATR;
import javax.smartcardio.Card;
import javax.smartcardio.CardChannel;
import javax.smartcardio.CardException;

/** TCP-backed virtual smart card. */
public final class TcpCard extends Card {

  private static final byte[] DEFAULT_ATR = {
      (byte) 0x3B, (byte) 0x9F, (byte) 0x96, (byte) 0x81, (byte) 0x31,
      (byte) 0xFE, (byte) 0x45, (byte) 0x4F, (byte) 0x52, (byte) 0x43,
      (byte) 0x4C, (byte) 0x2D, (byte) 0x4A, (byte) 0x43, (byte) 0x33,
      (byte) 0x2E, (byte) 0x32, (byte) 0x47, (byte) 0x50, (byte) 0x32,
      (byte) 0x2E, (byte) 0x33, (byte) 0x23
  };

  private final ApduTcpTransport transport;
  private final TcpCardChannel channel;

  public TcpCard() {
    this(new ApduTcpTransport(
        System.getProperty("smartcardio.tcp.host", "127.0.0.1"),
        Integer.parseInt(System.getProperty("smartcardio.tcp.port", "10000"))));
  }

  public TcpCard(ApduTcpTransport transport) {
    this.transport = transport;
    this.channel = new TcpCardChannel(this, transport);
  }

  @Override
  public ATR getATR() {
    return new ATR(DEFAULT_ATR.clone());
  }

  @Override
  public String getProtocol() {
    return "T=1";
  }

  @Override
  public CardChannel getBasicChannel() {
    return channel;
  }

  @Override
  public CardChannel openLogicalChannel() {
    return channel;
  }

  @Override
  public void beginExclusive() {}

  @Override
  public void endExclusive() {}

  @Override
  public byte[] transmitControlCommand(int controlCode, byte[] command)
      throws CardException {
    return new byte[0];
  }

  @Override
  public void disconnect(boolean reset) {
    transport.close();
  }
}
