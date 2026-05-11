package io.github.ievgenk.smartcardio.tcp.provider;

import java.security.Provider;

/**
 * Minimal SmartCardIO provider that exposes a TCP-backed virtual smart card
 * terminal through javax.smartcardio.TerminalFactory.
 */
public final class TcpSmartCardProvider extends Provider {

  public static final String PROVIDER_NAME = "TcpSmartCard";
  public static final String TERMINAL_FACTORY_TYPE = "TCP";

  public TcpSmartCardProvider() {
    super(PROVIDER_NAME, "1.0", "SmartCardIO TCP Provider");
    put("TerminalFactory." + TERMINAL_FACTORY_TYPE,
        "io.github.ievgenk.smartcardio.tcp.provider.TcpTerminalFactorySpi");
  }
}
