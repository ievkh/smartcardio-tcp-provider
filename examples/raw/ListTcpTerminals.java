import io.github.ievgenk.smartcardio.tcp.provider.TcpSmartCardProvider;
import java.security.Security;
import javax.smartcardio.TerminalFactory;

public final class ListTcpTerminals {
  public static void main(String[] args) throws Exception {
    TcpSmartCardProvider provider = new TcpSmartCardProvider();
    Security.addProvider(provider);
    TerminalFactory factory = TerminalFactory.getInstance("TCP", null, provider);
    factory.terminals().list().forEach(t -> System.out.println(t.getName()));
  }
}
