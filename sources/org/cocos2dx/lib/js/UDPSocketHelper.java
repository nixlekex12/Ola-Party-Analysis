package org.cocos2dx.lib.js;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class UDPSocketHelper {
    private static Map<Integer, Map<Integer, UDPSocket>> s_mapUDPSocket;

    static {
        s_mapUDPSocket = new HashMap();
    }

    public UDPSocketHelper() {
    }

    public static /* synthetic */ void access$000(int r0, int r1) {
        nativeNotifyUDPSocketOnListening(r0, r1);
    }

    public static /* synthetic */ void access$100(int r0, byte[] r1, int r2) {
        nativeNotifyUDPSocketOnBinaryMessage(r0, r1, r2);
    }

    public static /* synthetic */ void access$200(int r0, String r1, int r2) {
        nativeNotifyUDPSocketOnError(r0, r1, r2);
    }

    public static /* synthetic */ void access$300(int r0, int r1, int r2) {
        nativeNotifyUDPSocketOnClose(r0, r1, r2);
    }

    private static synchronized void addSocket(int r3, int r4, UDPSocket r5) {
        monitor-enter(UDPSocketHelper.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (s_mapUDPSocket.containsKey(Integer.valueOf(r3)) == false) goto L7;
        Map<Integer, UDPSocket> r6 = s_mapUDPSocket.get(Integer.valueOf(r3));     // Catch: Throwable -> L11
    L8:
        r6.put(Integer.valueOf(r4), r5);     // Catch: Throwable -> L11
        monitor-exit(UDPSocketHelper.class);
        return;
    L7:
        HashMap r1 = new HashMap();     // Catch: Throwable -> L11
        s_mapUDPSocket.put(Integer.valueOf(r3), r1);     // Catch: Throwable -> L11
        r6 = r1;
        goto L8
    }

    public static synchronized void closeAllUDPSocket(int r4) {
        monitor-enter(UDPSocketHelper.class);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (s_mapUDPSocket.containsKey(Integer.valueOf(r4)) == false) goto L11;
        Log.d("UDPSocketHelper", "closeAllUDPSocket");     // Catch: Throwable -> L13
        Map<Integer, UDPSocket> r1 = s_mapUDPSocket.get(Integer.valueOf(r4));     // Catch: Throwable -> L13
        Iterator<UDPSocket> r2 = r1.values().iterator();     // Catch: Throwable -> L13
    L8:
        if (r2.hasNext() == false) goto L10;
        r2.next().close();     // Catch: Throwable -> L13
        goto L8
    L10:
        r1.clear();     // Catch: Throwable -> L13
        s_mapUDPSocket.remove(Integer.valueOf(r4));     // Catch: Throwable -> L13
    L11:
        monitor-exit(UDPSocketHelper.class);
    }

    private static synchronized UDPSocket getSocket(int r3, int r4) {
        monitor-enter(UDPSocketHelper.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (s_mapUDPSocket.containsKey(Integer.valueOf(r3)) == false) goto L13;
        Map<Integer, UDPSocket> r5 = s_mapUDPSocket.get(Integer.valueOf(r3));     // Catch: Throwable -> L15
        if (r5.containsKey(Integer.valueOf(r4)) == true) goto L10;
        monitor-exit(UDPSocketHelper.class);
        return null;
    L10:
        UDPSocket r6 = r5.get(Integer.valueOf(r4));     // Catch: Throwable -> L15
        monitor-exit(UDPSocketHelper.class);
        return r6;
    L13:
        monitor-exit(UDPSocketHelper.class);
        return null;
    }

    private static native void nativeNotifyUDPSocketOnBinaryMessage(int r0, byte[] r1, int r2);

    private static native void nativeNotifyUDPSocketOnClose(int r0, int r1, int r2);

    private static native void nativeNotifyUDPSocketOnError(int r0, String r1, int r2);

    private static native void nativeNotifyUDPSocketOnListening(int r0, int r1);

    public static void notifyUDPSocketOnBinaryMessage(final int r1, final byte[] r2, final int r3) {
        Cocos2dxHelper.runOnEngineLogic(r1, new AnonymousClass3(r1, r2, r3));
    }

    public static void notifyUDPSocketOnClose(final int r1, final int r2, final int r3) {
        Cocos2dxHelper.runOnEngineLogic(r1, new AnonymousClass5(r1, r2, r3));
    }

    public static void notifyUDPSocketOnError(final int r1, final String r2, final int r3) {
        Cocos2dxHelper.runOnEngineLogic(r1, new AnonymousClass4(r1, r2, r3));
    }

    public static void notifyUDPSocketOnListening(final int r1, final int r2) {
        Cocos2dxHelper.runOnEngineLogic(r1, new AnonymousClass2(r1, r2));
    }

    private static int onUDPSocketBindJNI(int r2, int r3, int r4) {
        onUDPSocketCreate(r2, r4);
        UDPSocket r0 = getSocket(r2, r4);
        if (r0 != null) goto L7;
        Log.e("UDPSocketHelper", "onUDPSocketBindJNI failed : gameLauncherID " + r2 + ", port " + r3 + " " + r4);
        return -1;
    L7:
        return r0.bind(r3);
    }

    private static void onUDPSocketCloseJNI(int r1, int r2) {
        UDPSocket r0 = getSocket(r1, r2);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.close();
        removeSocket(r1, r2);
    }

    private static void onUDPSocketCreate(int r2, int r3) {
        if (getSocket(r2, r3) == null) goto L6;
        Log.e("UDPSocketHelper", "onUDPSocketBindJNI, tag " + r3 + " already bound ! ");
        return;
    L6:
        addSocket(r2, r3, new UDPSocket(r2, r3, new AnonymousClass1()));
    }

    private static void onUDPSocketSendBytesJNI(int r6, String r7, int r8, byte[] r9, int r10) {
        UDPSocket r0 = getSocket(r6, r10);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.send(r7, r8, r9, 0, r9.length);
    }

    private static void onUDPSocketSendStringJNI(int r6, String r7, int r8, String r9, int r10) {
        UDPSocket r0 = getSocket(r6, r10);
        if (r0 != null) goto L5;
        return;
    L5:
        r0.send(r7, r8, r9.getBytes(), 0, r9.length());
    }

    private static synchronized void removeSocket(int r3, int r4) {
        monitor-enter(UDPSocketHelper.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (s_mapUDPSocket.containsKey(Integer.valueOf(r3)) == false) goto L9;
        Map<Integer, UDPSocket> r5 = s_mapUDPSocket.get(Integer.valueOf(r3));     // Catch: Throwable -> L11
        if (r5.containsKey(Integer.valueOf(r4)) == false) goto L9;
        r5.remove(Integer.valueOf(r4));     // Catch: Throwable -> L11
    L9:
        monitor-exit(UDPSocketHelper.class);
    }
}
