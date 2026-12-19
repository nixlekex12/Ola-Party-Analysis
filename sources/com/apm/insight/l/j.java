package com.apm.insight.l;

import java.net.BindException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.SSLException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    private static final Set<String> a = null;

    static {
        HashSet r0 = new HashSet();
        a = r0;
        r0.add("HeapTaskDaemon");
        r0.add("ThreadPlus");
        r0.add("ApiDispatcher");
        r0.add("ApiLocalDispatcher");
        r0.add("AsyncLoader");
        r0.add("AsyncTask");
        r0.add("Binder");
        r0.add("PackageProcessor");
        r0.add("SettingsObserver");
        r0.add("WifiManager");
        r0.add("JavaBridge");
        r0.add("Compiler");
        r0.add("Signal Catcher");
        r0.add("GC");
        r0.add("ReferenceQueueDaemon");
        r0.add("FinalizerDaemon");
        r0.add("FinalizerWatchdogDaemon");
        r0.add("CookieSyncManager");
        r0.add("RefQueueWorker");
        r0.add("CleanupReference");
        r0.add("VideoManager");
        r0.add("DBHelper-AsyncOp");
        r0.add("InstalledAppTracker2");
        r0.add("AppData-AsyncOp");
        r0.add("IdleConnectionMonitor");
        r0.add("LogReaper");
        r0.add("ActionReaper");
        r0.add("Okio Watchdog");
        r0.add("CheckWaitingQueue");
        r0.add("NPTH-CrashTimer");
        r0.add("NPTH-JavaCallback");
        r0.add("NPTH-LocalParser");
        r0.add("ANR_FILE_MODIFY");
    }

    public static Set<String> a() {
        return a;
    }

    public static boolean a(Throwable r2) {
        if (r2 != null) goto L38;
        return true;
    L38:
        if ((r2 instanceof ConnectTimeoutException) == false) goto L9;
        return true;
    L9:
        if ((r2 instanceof SocketTimeoutException) == false) goto L12;
        return true;
    L12:
        if ((r2 instanceof BindException) == false) goto L15;
        return true;
    L15:
        if ((r2 instanceof ConnectException) == false) goto L18;
        return true;
    L18:
        if ((r2 instanceof NoRouteToHostException) == false) goto L21;
        return true;
    L21:
        if ((r2 instanceof PortUnreachableException) == false) goto L24;
        return true;
    L24:
        if ((r2 instanceof SocketException) == false) goto L27;
        return true;
    L27:
        if ((r2 instanceof UnknownHostException) == false) goto L30;
        return true;
    L30:
        if ((r2 instanceof ProtocolException) == false) goto L32;
        return true;
    L32:
        if ((r2 instanceof SSLException) == false) goto L35;
        return true;
    L35:
        return false;
    L40:
        return false;
    }
}
