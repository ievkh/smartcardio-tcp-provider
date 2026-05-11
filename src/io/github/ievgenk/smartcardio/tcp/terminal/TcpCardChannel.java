package io.github.ievgenk.smartcardio.tcp.terminal;

import io.github.ievgenk.smartcardio.tcp.transport.ApduTcpTransport;
import java.nio.ByteBuffer;
import javax.smartcardio.Card;
import javax.smartcardio.CardChannel;
import javax.smartcardio.CardException;
import javax.smartcardio.CommandAPDU;
import javax.smartcardio.ResponseAPDU;

/** Basic channel implementation backed by synchronous APDU-over-TCP exchange. */
public final class TcpCardChannel extends CardChannel {

  private final Card card;
  private final ApduTcpTransport transport;

  public TcpCardChannel(Card card, ApduTcpTransport transport) {
    this.card = card;
    this.transport = transport;
  }

  @Override
  public Card getCard() {
    return card;
  }

  @Override
  public int getChannelNumber() {
    return 0;
  }

  @Override
  public ResponseAPDU transmit(CommandAPDU command) throws CardException {
    try {
      return new ResponseAPDU(transport.exchange(command.getBytes()));
    } catch (Exception e) {
      throw new CardException("TCP APDU exchange failed", e);
    }
  }

  @Override
  public int transmit(ByteBuffer command, ByteBuffer response) throws CardException {
    byte[] commandBytes = new byte[command.remaining()];
    command.get(commandBytes);

    byte[] responseBytes;
    try {
      responseBytes = transport.exchange(commandBytes);
    } catch (Exception e) {
      throw new CardException("TCP APDU exchange failed", e);
    }

    if (response.remaining() < responseBytes.length) {
      throw new CardException("Response buffer is too small: required "
          + responseBytes.length + ", available " + response.remaining());
    }

    response.put(responseBytes);
    return responseBytes.length;
  }

  @Override
  public void close() {}
}
