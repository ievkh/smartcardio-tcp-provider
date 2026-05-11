package io.github.ievgenk.smartcardio.tcp.terminal;

import javax.smartcardio.Card;
import javax.smartcardio.CardException;
import javax.smartcardio.CardTerminal;

/** Single always-present TCP virtual terminal. */
public final class TcpCardTerminal extends CardTerminal {

  public static final String DEFAULT_NAME = "TcpTerminal";

  private final String name;

  public TcpCardTerminal(String name) {
    this.name = name;
  }

  @Override
  public String getName() {
    return name;
  }

  @Override
  public Card connect(String protocol) throws CardException {
    if (!"*".equals(protocol) && !"T=1".equalsIgnoreCase(protocol)) {
      throw new CardException("Unsupported protocol: " + protocol);
    }
    return new TcpCard();
  }

  @Override
  public boolean isCardPresent() {
    return true;
  }

  @Override
  public boolean waitForCardPresent(long timeout) {
    return true;
  }

  @Override
  public boolean waitForCardAbsent(long timeout) {
    return false;
  }
}
