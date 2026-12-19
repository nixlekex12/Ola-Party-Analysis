package tv.athena.live.player.statistics.http;

import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes12.dex */
public class d {
    public static SSLSocketFactory a() {
        SSLContext r0 = SSLContext.getInstance("SSL");     // Catch: Exception -> L4
        r0.init(null, null, new SecureRandom());     // Catch: Exception -> L4
        return r0.getSocketFactory();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
