# APDU TCP Protocol

The protocol is a minimal synchronous APDU framing protocol over TCP.

## Frame format

Both request and response frames use this format:

```text
uint32_be length
payload bytes
```

- `length` is a 4-byte big-endian integer.
- The request payload is a command APDU.
- The response payload is a response APDU.
- One command APDU produces one response APDU.

## Example

Command APDU:

```text
00 A4 04 00 00
```

TCP request frame:

```text
00 00 00 05 00 A4 04 00 00
```

## Stability

This framing is part of the public protocol of the project.
