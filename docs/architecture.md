# Architecture

`smartcardio-tcp-provider` implements a minimal Java SmartCardIO provider.

```text
Application
    |
    v
javax.smartcardio.TerminalFactory
    |
    v
TcpSmartCardProvider
    |
    v
TcpTerminalFactorySpi
    |
    v
TcpCardTerminal
    |
    v
TcpCard / TcpCardChannel
    |
    v
ApduTcpTransport
    |
    v
TCP APDU service
```

## Components

- `TcpSmartCardProvider` registers the `TerminalFactory.TCP` service.
- `TcpTerminalFactorySpi` creates the terminal collection.
- `TcpCardTerminals` exposes one terminal named `TcpTerminal`.
- `TcpCardTerminal` creates a TCP-backed virtual card.
- `TcpCardChannel` sends APDUs through the transport.
- `ApduTcpTransport` implements the public TCP framing protocol.

## Design scope

The project intentionally avoids TLS, authentication, pooling, asynchronous APIs, Maven, Gradle, and external dependencies.
