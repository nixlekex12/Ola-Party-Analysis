package org.cocos2dx.lib.js;

import com.yy.base.taskexecutor.hook.f;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.channels.IllegalBlockingModeException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class UDPSocket {
    private DatagramSocket client;
    private AtomicBoolean isRecvActive;
    private AtomicBoolean isSendActive;
    private AtomicBoolean isThreadRunning;
    private UDPSocketDelegate mDelegate;
    private int mGameLauncherID;
    private int mTag;
    private Thread recvThread;
    private Thread sendThread;
    private List<DatagramPacket> tosendList;

    public interface UDPSocketDelegate {
        void onClose(int r1, int r2, int r3);

        void onError(int r1, String r2, int r3);

        void onListening(int r1, int r2);

        void onMessage(int r1, byte[] r2, int r3);
    }

    public UDPSocket(int r3, int r4, UDPSocketDelegate r5) {
        this.client = null;
        this.recvThread = null;
        this.sendThread = null;
        this.tosendList = null;
        this.isThreadRunning = new AtomicBoolean(false);
        this.isSendActive = new AtomicBoolean(false);
        this.isRecvActive = new AtomicBoolean(false);
        this.mGameLauncherID = r3;
        this.mTag = r4;
        this.mDelegate = r5;
    }

    public static /* synthetic */ void access$000(UDPSocket r0) {
        r0.receiveMessage();
    }

    public static /* synthetic */ void access$100(UDPSocket r0) {
        r0.sendMessage();
    }

    private void receiveMessage() {
        DatagramPacket r2 = new DatagramPacket(new byte[Segment.SHARE_MINIMUM], Segment.SHARE_MINIMUM);
    L4:
        if (this.isThreadRunning.get() == false) goto L19;
        monitor-enter(this);     // Catch: IOException -> L18
        DatagramSocket r1 = this.client;     // Catch: Throwable -> L15
        goto L4
    L7:
        if (r1 == null) goto L9;
        r1.receive(r2);     // Catch: Throwable -> L15
    L9:
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r2.getLength() == 0) goto L4;
        byte[] r3 = Arrays.copyOf(r2.getData(), r2.getLength());     // Catch: IOException -> L18
        this.mDelegate.onMessage(this.mGameLauncherID, r3, this.mTag);     // Catch: IOException -> L18
        r2.setLength(Segment.SHARE_MINIMUM);     // Catch: IOException -> L18
    L15:
        th = move-exception;
        throw th;     // Catch: IOException -> L18
    L19:
        this.isRecvActive.set(false);
        if (this.isSendActive.get() == false) goto L22;
        return;
    L22:
        if (this.isRecvActive.get() == true) goto L41;
        DatagramSocket r0 = this.client;
        if (r0 == null) goto L42;
        r0.close();
        this.client = null;
        Log.d("UDPSocket", "client close on recv-thread");
        return;
    L42:
        return;
    }

    private void sendMessage() {
    L3:
        if (this.isThreadRunning.get() == false) goto L35;
        if (this.tosendList.size() <= 0) goto L3;
        ArrayList r0 = new ArrayList();
        List<DatagramPacket> r1 = this.tosendList;
        monitor-enter(r1);
        Iterator<DatagramPacket> r2 = this.tosendList.iterator();     // Catch: Throwable -> L32
    L10:
        if (r2.hasNext() == false) goto L12;
        r0.add(r2.next());     // Catch: Throwable -> L32
        goto L10
    L12:
        this.tosendList.clear();     // Catch: Throwable -> L32
        monitor-exit(r1);     // Catch: Throwable -> L32
        Iterator r3 = r0.iterator();
    L16:
        if (r3.hasNext() == false) goto L31;
        if (this.isThreadRunning.get() == false) goto L31;
        monitor-enter(this);
        DatagramSocket r4 = this.client;     // Catch: Throwable -> L28
        if (r4 == null) goto L26;
        r4.send((DatagramPacket) r3.next());     // Catch: IOException -> L50 Throwable -> L28
        monitor-exit(this);     // Catch: Throwable -> L28
    L26:
        monitor-exit(this);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    L31:
        r0.clear();
    L32:
        th = move-exception;
        throw th;
    L35:
        this.isSendActive.set(false);
        List<DatagramPacket> r5 = this.tosendList;
        monitor-enter(r5);
        this.tosendList.clear();     // Catch: Throwable -> L47
        this.tosendList = null;     // Catch: Throwable -> L47
        monitor-exit(r5);     // Catch: Throwable -> L47
        if (this.isSendActive.get() == false) goto L42;
        return;
    L42:
        if (this.isRecvActive.get() == true) goto L69;
        DatagramSocket r6 = this.client;
        if (r6 == null) goto L70;
        r6.close();
        this.client = null;
        Log.d("UDPSocket", "client close on send-thread");
        return;
    L70:
        return;
    L69:
        return;
    L47:
        th = move-exception;
        throw th;
    }

    private void startSocketThread() {
        this.isRecvActive.set(true);
        this.isSendActive.set(true);
        f r0 = new f(new AnonymousClass1(this), "\u200borg.cocos2dx.lib.js.UDPSocket", "org.cocos2dx.lib.js.UDPSocket#startSocketThread");
        this.recvThread = r0;
        f.h(r0, "\u200borg.cocos2dx.lib.js.UDPSocket").start();
        f r1 = new f(new AnonymousClass2(this), "\u200borg.cocos2dx.lib.js.UDPSocket", "org.cocos2dx.lib.js.UDPSocket#startSocketThread");
        this.sendThread = r1;
        f.h(r1, "\u200borg.cocos2dx.lib.js.UDPSocket").start();
    }

    public int bind(int r6) {
        if (this.client == null) goto L11;
        Log.e("UDPSocket", "bind failed : client is null");
        return -1;
    L11:
        this.isThreadRunning.set(true);     // Catch: SocketException -> L8
        DatagramSocket r0 = new DatagramSocket(r6);     // Catch: SocketException -> L8
        this.client = r0;     // Catch: SocketException -> L8
        r0.setReuseAddress(true);     // Catch: SocketException -> L8
        this.client.setSoTimeout(100);     // Catch: SocketException -> L8
        this.tosendList = new ArrayList();     // Catch: SocketException -> L8
        this.mDelegate.onListening(this.mGameLauncherID, this.mTag);     // Catch: SocketException -> L8
        int r1 = this.client.getLocalPort();     // Catch: SocketException -> L8
        startSocketThread();     // Catch: SocketException -> L8
        return r1;
    L8:
        e = move-exception;
        Log.e("UDPSocket", "failed to bind udp socket " + r6 + " : " + e.getMessage());
        this.mDelegate.onError(this.mGameLauncherID, e.getMessage(), this.mTag);
        return -1;
    }

    public void close() {
        if (this.isThreadRunning.compareAndSet(true, false) == true) goto L6;
        Log.w("UDPSocket", "UDPSocket was closed before ");
        return;
    L6:
        Thread r0 = this.recvThread;
        if (r0 == null) goto L9;
        r0.interrupt();
    L9:
        Thread r1 = this.sendThread;
        if (r1 == null) goto L12;
        r1.interrupt();
    L12:
        this.mDelegate.onClose(this.mGameLauncherID, 0, this.mTag);
    }

    public void send(String r7, int r8, byte[] r9, int r10, int r11) {
        if (this.isSendActive.get() == true) goto L6;
        Log.w("UDPSocket", "send fail, udp socket is not not send active.");
        return;
    L6:
        String r12 = null;
        InetAddress r4 = InetAddress.getByName(r7);     // Catch: IllegalArgumentException -> L18 IllegalBlockingModeException -> L22 IOException -> L26 UnknownHostException -> L30
        if (r4.isReachable(1000) == true) goto L10;
        r12 = "remote host " + r7 + ":" + r8 + "is not reachable";     // Catch: IllegalArgumentException -> L18 IllegalBlockingModeException -> L22 IOException -> L26 UnknownHostException -> L30
    L10:
        DatagramPacket r13 = new DatagramPacket(r9, r10, r9.length, r4, r8);     // Catch: IllegalArgumentException -> L18 IllegalBlockingModeException -> L22 IOException -> L26 UnknownHostException -> L30
        List<DatagramPacket> r14 = this.tosendList;     // Catch: IllegalArgumentException -> L18 IllegalBlockingModeException -> L22 IOException -> L26 UnknownHostException -> L30
        monitor-enter(r14);     // Catch: IllegalArgumentException -> L18 IllegalBlockingModeException -> L22 IOException -> L26 UnknownHostException -> L30
        this.tosendList.add(r13);     // Catch: Throwable -> L15
        monitor-exit(r14);     // Catch: Throwable -> L15
    L34:
        if (r12 == null) goto L41;
        this.mDelegate.onError(this.mGameLauncherID, r12, this.mTag);
        return;
    L41:
        return;
    L15:
        th = move-exception;
        throw th;     // Catch: IllegalArgumentException -> L18 IllegalBlockingModeException -> L22 IOException -> L26 UnknownHostException -> L30
    L18:
        e = e;
        Log.e("UDPSocket", "illegalArgument " + e.getMessage());
        if (r12 != null) goto L34;
    L33:
        r12 = e.getMessage();
    L30:
        e = e;
        Log.e("UDPSocket", "unknownhost" + e.getMessage());
        if (r12 != null) goto L34;
    L26:
        e = e;
        Log.e("UDPSocket", "ioexception " + e.getMessage());
        if (r12 != null) goto L34;
    L22:
        e = e;
        Log.e("UDPSocket", "illegalblocking " + e.getMessage());
        if (r12 != null) goto L34;
        goto L34
    }
}
