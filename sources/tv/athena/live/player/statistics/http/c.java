package tv.athena.live.player.statistics.http;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import okio.Segment;

/* JADX INFO: loaded from: classes12.dex */
public class c {
    private static final String a = "c";
    private static final Pattern b = null;

    public static class a {
        public boolean a;
        public int b;
        public String c;
        public String d;

        public a() {
            this.b = -1;
        }
    }

    static {
        b = Pattern.compile("\\d+\\.\\d+\\.\\d+\\.\\d+");
    }

    public static a a(String r8, String r9) throws IOException {
        a r0 = new a();
        HttpURLConnection r1 = null;
        InputStream r2 = null;
        boolean r3 = true;
        if (r9 != null) goto L53;
    L7:
        HttpURLConnection r10 = c(r8);     // Catch: Throwable -> L27
        r10.setConnectTimeout(30000);     // Catch: Throwable -> L25
        r10.setReadTimeout(60000);     // Catch: Throwable -> L25
        r10.setUseCaches(false);     // Catch: Throwable -> L25
        r10.setRequestMethod("GET");     // Catch: Throwable -> L25
        r10.setInstanceFollowRedirects(true);     // Catch: Throwable -> L25
        r10.connect();     // Catch: Throwable -> L25
        if (r10.getResponseCode() == 200) goto L13;
        r3 = false;
    L13:
        r0.a = r3;     // Catch: Throwable -> L25
        r0.b = r10.getResponseCode();     // Catch: Throwable -> L25
        r0.c = r10.getResponseMessage();     // Catch: Throwable -> L25
        if (r10.getResponseCode() != 200) goto L20;
        tv.athena.live.utils.a.f(a, "get url=[" + r8 + "] is ok");     // Catch: Throwable -> L25
        r2 = r10.getInputStream();     // Catch: Throwable -> L25
        ByteArrayOutputStream r11 = new ByteArrayOutputStream();     // Catch: Throwable -> L25
        byte[] r4 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L25
    L16:
        int r5 = r2.read(r4);     // Catch: Throwable -> L25
        if (r5 == (-1)) goto L19;
        r11.write(r4, 0, r5);     // Catch: Throwable -> L25
        goto L16
    L19:
        r0.d = new String(r11.toByteArray(), "UTF-8");     // Catch: Throwable -> L25
        tv.athena.live.utils.a.f(a, "the result is %s" + r0.d);     // Catch: Throwable -> L25
        r11.close();     // Catch: Throwable -> L25
    L21:
        r10.disconnect();     // Catch: Throwable -> L32
        if (r2 == null) goto L38;
        r2.close();     // Catch: Throwable -> L32
    L38:
        return r0;
    L20:
        tv.athena.live.utils.a.g(a, "http get [" + r8 + "] error! status:" + r10.getResponseCode());     // Catch: Throwable -> L25
    L25:
        th = th;
        r1 = r10;
        InputStream r12 = null;
    L49:
        tv.athena.live.utils.a.d(a, "getByUrlConn", th);     // Catch: Throwable -> L39
        if (r1 == null) goto L34;
        r1.disconnect();     // Catch: Throwable -> L32
    L34:
        if (r12 == null) goto L38;
        r12.close();     // Catch: Throwable -> L32
    L39:
        th = move-exception;
        if (r1 != null) goto L55;
    L44:
        if (r12 == null) goto L48;
        r12.close();     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        tv.athena.live.utils.a.d(a, "getByUrlConn", th);
    L48:
        throw th;
    L55:
        r1.disconnect();     // Catch: Throwable -> L42
    L27:
        th = th;
        r12 = null;
        goto L49
    L53:
        if (r9.length() <= 0) goto L7;
        r8 = String.format("%s?%s", new Object[]{r8, r9});     // Catch: Throwable -> L27
    L32:
        th = move-exception;
        tv.athena.live.utils.a.d(a, "getByUrlConn", th);
        goto L38
    }

    public static boolean b(String r1) {
        return b.matcher(r1).matches();
    }

    public static HttpURLConnection c(String r3) throws IOException {
        URL r0 = new URL(r3);
        if (Build.VERSION.SDK_INT <= 27) goto L16;
        int r1 = StatisticsAppInfo.INSTANCE.targetSdkVersion;
        if (r1 > 27) goto L9;
        if (r1 != 0) goto L16;
    L9:
        if (r0.getProtocol().equalsIgnoreCase("https") == true) goto L11;
        r0 = new URL("https" + r3.substring(r0.getProtocol().length()));
    L11:
        HttpsURLConnection r4 = (HttpsURLConnection) r0.openConnection();
        if (b(r0.getHost()) == false) goto L14;
        r4.setSSLSocketFactory(d.a());
    L14:
        return r4;
    L16:
        return (HttpURLConnection) r0.openConnection();
    }
}
