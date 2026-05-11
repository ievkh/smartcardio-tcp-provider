package io.github.ievgenk.smartcardio.tcp.terminal;

import java.util.List;
import javax.smartcardio.CardTerminal;
import javax.smartcardio.CardTerminals;

/** Terminal collection containing one TCP virtual terminal. */
public final class TcpCardTerminals extends CardTerminals {

  @Override
  public List<CardTerminal> list(State state) {
    return List.of(new TcpCardTerminal(TcpCardTerminal.DEFAULT_NAME));
  }

  @Override
  public boolean waitForChange(long timeout) {
    return true;
  }
}
