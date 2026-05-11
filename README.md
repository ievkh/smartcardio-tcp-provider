# smartcardio-tcp-provider

Minimalistic Java `javax.smartcardio` provider that exposes a virtual smart card terminal over TCP.

The project is intended for JavaCard developers who need to connect existing SmartCardIO-compatible tooling, including GlobalPlatformPro, to a simulator or another APDU service using a simple TCP protocol.

## Features

- Pure Java SmartCardIO provider
- One virtual terminal named `TcpTerminal`
- Synchronous APDU-over-TCP transport
- Stable public framing protocol
- No external dependencies
- Shell-script-only build
- Suitable for JavaCard simulator and GlobalPlatform tooling experiments

## Architecture

```text
Application / GPTool
    |
    v
javax.smartcardio
    |
    v
smartcardio-tcp-provider
    |
    v
TCP APDU framing
    |
    v
Remote APDU service / JavaCard simulator
```

## TCP Protocol

Each request and response frame has the same format:

```text
uint32_be length
payload bytes
```

The request payload is a command APDU. The response payload is a response APDU.

One request produces exactly one response.

## Build

```bash
./build.sh
```

The resulting JAR is created at:

```text
build/smartcardio-tcp-provider-1.0.0.jar
```

Optional Java version override:

```bash
JAVA_RELEASE=17 ./build.sh
```

Optional JDK override:

```bash
JAVA_HOME=/path/to/jdk ./build.sh
```

## Configuration

Default TCP endpoint:

```text
127.0.0.1:10000
```

Override using Java system properties:

```bash
-Dsmartcardio.tcp.host=127.0.0.1
-Dsmartcardio.tcp.port=10000
```

Or when using `run-gp.sh`:

```bash
SMARTCARDIO_TCP_HOST=127.0.0.1 SMARTCARDIO_TCP_PORT=10000 ./run-gp.sh -l
```

## GlobalPlatformPro example

Build the provider first:

```bash
./build.sh
```

Run GPTool through the TCP SmartCardIO provider:

```bash
GP_JAR=/path/to/gp.jar ./run-gp.sh -l
```

The script is portable and does not contain machine-specific paths.

## Provider usage from Java

```java
TcpSmartCardProvider provider = new TcpSmartCardProvider();
Security.addProvider(provider);

TerminalFactory factory = TerminalFactory.getInstance("TCP", null, provider);
CardTerminal terminal = factory.terminals().list().get(0);
Card card = terminal.connect("T=1");
```

## Limitations

- No TLS
- No authentication
- Intended for local development and testing
- No real PC/SC integration
- Single virtual terminal
- Logical channels are mapped to the basic channel
- No SCP awareness; secure messaging is handled by the caller/tooling

## Security considerations

This provider sends raw APDUs over TCP. Use it only with trusted local services or protected test environments. Do not expose the TCP APDU service to untrusted networks.

## License

MIT
