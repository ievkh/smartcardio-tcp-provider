package io.github.ievgenk.smartcardio.tcp.provider;

import io.github.ievgenk.smartcardio.tcp.terminal.TcpCardTerminals;
import javax.smartcardio.CardTerminals;
import javax.smartcardio.TerminalFactorySpi;

/** TerminalFactory SPI for the SmartCardIO TCP provider. */
public final class TcpTerminalFactorySpi extends TerminalFactorySpi {

  public TcpTerminalFactorySpi(Object params) {}

  @Override
  protected CardTerminals engineTerminals() {
    return new TcpCardTerminals();
  }
}
