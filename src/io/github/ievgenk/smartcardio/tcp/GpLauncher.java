package io.github.ievgenk.smartcardio.tcp;

import io.github.ievgenk.smartcardio.tcp.provider.TcpSmartCardProvider;
import java.security.Security;
import java.util.List;
import javax.smartcardio.CardTerminal;
import javax.smartcardio.TerminalFactory;

/** Small diagnostic launcher that lists terminals exposed by the TCP provider. */
public final class GpLauncher {

  private GpLauncher() {}

  public static void main(String[] args) throws Exception {
    TcpSmartCardProvider provider = new TcpSmartCardProvider();
    Security.addProvider(provider);

    TerminalFactory factory = TerminalFactory.getInstance(
        TcpSmartCardProvider.TERMINAL_FACTORY_TYPE,
        null,
        provider);

    List<CardTerminal> terminals = factory.terminals().list();
    System.out.println("Terminal count: " + terminals.size());
    for (CardTerminal terminal : terminals) {
      System.out.println("Terminal: " + terminal.getName());
    }
  }
}
