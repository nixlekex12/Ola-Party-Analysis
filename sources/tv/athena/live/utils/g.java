package tv.athena.live.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes12.dex */
public class g {
    public static String a(Context r3) {
        NetworkInfo r0 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.isConnected() == true) goto L7;
        return null;
    L7:
        if (r0.getType() != 0) goto L23;
        Enumeration<NetworkInterface> r4 = NetworkInterface.getNetworkInterfaces();     // Catch: SocketException -> L20
    L10:
        if (r4.hasMoreElements() == false) goto L40;
        Enumeration<InetAddress> r1 = r4.nextElement().getInetAddresses();     // Catch: SocketException -> L20
    L13:
        if (r1.hasMoreElements() == false) goto L10;
        InetAddress r2 = r1.nextElement();     // Catch: SocketException -> L20
        if (r2.isLoopbackAddress() == true) goto L13;
        if ((r2 instanceof Inet4Address) == false) goto L13;
        return r2.getHostAddress();
    L40:
        return null;
    L20:
        e = move-exception;
        e.printStackTrace();
        return null;
    L23:
        if (r0.getType() == 1) goto L25;
        return null;
    L25:
        return b(((WifiManager) r3.getSystemService("wifi")).getConnectionInfo().getIpAddress());
    }

    public static String b(int r3) {
        return (r3 & 255) + "." + ((r3 >> 8) & 255) + "." + ((r3 >> 16) & 255) + "." + ((r3 >> 24) & 255);
    }
}
