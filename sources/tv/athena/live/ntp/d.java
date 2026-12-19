package tv.athena.live.ntp;

import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import tv.athena.live.utils.n;

/* JADX INFO: loaded from: classes12.dex */
public class d {
    private AtomicLong a;
    private AtomicLong b;
    private AtomicLong c;
    private AtomicBoolean d;
    private String e;

    public d() {
        this.a = new AtomicLong();
        this.b = new AtomicLong();
        this.c = new AtomicLong();
        this.d = new AtomicBoolean(false);
        this.e = "";
    }

    private double b(long r3) {
        return r3 / 65.536d;
    }

    public static long g(long[] r6) {
        return ((r6[1] - r6[0]) + (r6[2] - r6[3])) / 2;
    }

    public static long h(byte r2, byte r3) {
        return (((long) m(r2)) << 8) + ((long) m(r3));
    }

    private long i(byte[] r6, int r7) {
        byte r0 = r6[r7];
        byte r1 = r6[r7 + 1];
        byte r2 = r6[r7 + 2];
        byte r8 = r6[r7 + 3];
        return (((((long) m(r0)) << 24) + (((long) m(r1)) << 16)) + (((long) m(r2)) << 8)) + ((long) m(r8));
    }

    private long j(byte[] r5, int r6) {
        long r0 = i(r5, r6);
        return ((r0 - 2208988800L) * 1000) + ((i(r5, r6 + 4) * 1000) / 4294967296L);
    }

    public static int m(byte r0) {
        return r0 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private void o(byte[] r11, int r12, long r13) {
        long r2 = r13 / 1000;
        long r14 = r13 - (r2 * 1000);
        long r3 = r2 + 2208988800L;
        int r4 = r12 + 1;
        r11[r12] = (byte) (r3 >> 24);
        int r15 = r4 + 1;
        r11[r4] = (byte) (r3 >> 16);
        int r5 = r15 + 1;
        r11[r15] = (byte) (r3 >> 8);
        int r16 = r5 + 1;
        r11[r5] = (byte) (r3 >> 0);
        long r17 = (r14 * 4294967296L) / 1000;
        int r0 = r16 + 1;
        r11[r16] = (byte) (r17 >> 24);
        int r18 = r0 + 1;
        r11[r0] = (byte) (r17 >> 16);
        r11[r18] = (byte) (r17 >> 8);
        r11[r18 + 1] = (byte) (Math.random() * 255.0d);
    }

    private void p(byte[] r3) {
        r3[0] = 27;
    }

    void a(long[] r8) {
        long r0 = l(r8);
        long r2 = System.currentTimeMillis();
        long r4 = r8[7];
        tv.athena.live.utils.a.f("SntpClient", "cacheTrueTimeInfo sntpTime =" + r0 + ",responseIndexResponseTicks = " + r4 + ",currentTime=" + r2);
        this.b.set(r0);
        this.a.set(r4);
        this.c.set(r2);
    }

    long c() {
        return this.c.get();
    }

    long d() {
        return this.a.get();
    }

    String e() {
        return this.e;
    }

    long f() {
        return this.b.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.net.DatagramSocket] */
    synchronized void k(String r27, float r28, float r29, int r30, int r31) {
        ?? r5 = r31;
        monitor-enter(this);
        HashMap r6 = new HashMap();     // Catch: Throwable -> L89
        r6.put("ntpHost", r27);     // Catch: Throwable -> L89
        long r7 = System.currentTimeMillis();     // Catch: Throwable -> L89
        ?? r9 = new DatagramSocket();     // Catch: Exception -> L84 Throwable -> L89
        tv.athena.live.utils.a.f("SntpClient", "requestTime ntpHost =" + r27 + ",rootDelayMax =" + r28 + ",rootDispersionMax =" + r29 + ",serverResponseDelayMax =" + r30 + ",timeoutInMillis =" + r5);     // Catch: Throwable -> L70
        byte[] r11 = new byte[48];     // Catch: Throwable -> L70
        DatagramPacket r13 = new DatagramPacket(r11, 48, InetAddress.getByName(r27), 123);     // Catch: Throwable -> L70
        p(r11);     // Catch: Throwable -> L70
        long r14 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L70
        o(r11, 40, r7);     // Catch: Throwable -> L70
        r9.setSoTimeout(r5);     // Catch: Throwable -> L70
        r9.send(r13);     // Catch: Throwable -> L70
        long[] r15 = new long[8];     // Catch: Throwable -> L70
        r9.receive(new DatagramPacket(r11, 48));     // Catch: Throwable -> L70
        long r16 = SystemClock.elapsedRealtime();     // Catch: Throwable -> L70
        r15[7] = r16;     // Catch: Throwable -> L70
        long r18 = j(r11, 24);     // Catch: Throwable -> L70
        long r20 = j(r11, 32);     // Catch: Throwable -> L70
        long r22 = j(r11, 40);     // Catch: Throwable -> L70
        long r17 = r7 + (r16 - r14);     // Catch: Throwable -> L70
        r15[0] = r18;     // Catch: Throwable -> L70
        r15[1] = r20;     // Catch: Throwable -> L70
        r15[2] = r22;     // Catch: Throwable -> L70
        r15[3] = r17;     // Catch: Throwable -> L70
        long r8 = i(r11, 4);     // Catch: Throwable -> L68
        r15[4] = r8;     // Catch: Throwable -> L68
        double r10 = b(r8);     // Catch: Throwable -> L68
        if (r10 <= r28) goto L20;
        tv.athena.live.utils.a.f("SntpClient", "Invalid response from NTP server. root_delay violation. " + r10 + " [actual] > " + r28 + "[expected]");     // Catch: Throwable -> L17
        r6.put("rootDelay", r10 + "");     // Catch: Throwable -> L66
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "rootDelay_" + r28, r6);     // Catch: Throwable -> L66
        r9.close();     // Catch: Exception -> L82 Throwable -> L89
        monitor-exit(this);
        return;
    L17:
        th = th;
    L72:
        Throwable r3 = th;
        throw r3;     // Catch: Throwable -> L74
    L74:
        th = move-exception;
        r9.close();     // Catch: Throwable -> L78
        throw th;     // Catch: Exception -> L82 Throwable -> L89
    L78:
        th = move-exception;
        r3.addSuppressed(th);     // Catch: Exception -> L82 Throwable -> L89
        throw th;     // Catch: Exception -> L82 Throwable -> L89
    L20:
        long r19 = i(r11, 8);     // Catch: Throwable -> L66
        r15[5] = r19;     // Catch: Throwable -> L66
        double r110 = b(r19);     // Catch: Throwable -> L66
        if (r110 <= r29) goto L27;
        tv.athena.live.utils.a.f("SntpClient", "Invalid response from NTP server. root_dispersion violation." + r110 + "[actual] > " + r29 + "[expected]");     // Catch: Throwable -> L66
        StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L66
        r4.append(r110);     // Catch: Throwable -> L66
        r4.append("");     // Catch: Throwable -> L66
        r6.put("rootDispersion", r4.toString());     // Catch: Throwable -> L66
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "rootDispersion_" + r29, r6);     // Catch: Throwable -> L66
        r9.close();     // Catch: Exception -> L82 Throwable -> L89
        monitor-exit(this);
        return;
    L27:
        byte r12 = r11[0];     // Catch: Throwable -> L66
        byte r111 = (byte) (r12 & 7);     // Catch: Throwable -> L66
        if (r111 == 4) goto L35;
        if (r111 == 5) goto L35;
        tv.athena.live.utils.a.f("SntpClient", "untrusted mode value for TrueTime: " + r111);     // Catch: Throwable -> L66
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "mode_" + r111, r6);     // Catch: Throwable -> L66
        r9.close();     // Catch: Exception -> L82 Throwable -> L89
        monitor-exit(this);
        return;
    L35:
        int r21 = r11[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Throwable -> L66
        r15[6] = r21;     // Catch: Throwable -> L66
        if (r21 >= 1) goto L38;
    L62:
        tv.athena.live.utils.a.f("SntpClient", "untrusted stratum value for TrueTime: " + r21);     // Catch: Throwable -> L66
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "stratum_" + r21, r6);     // Catch: Throwable -> L66
        r9.close();     // Catch: Exception -> L82 Throwable -> L89
        monitor-exit(this);
        return;
    L38:
        if (r21 > 15) goto L62;
        byte r0 = (byte) ((r12 >> 6) & 3);     // Catch: Throwable -> L66
        if (r0 != 3) goto L47;
        tv.athena.live.utils.a.f("SntpClient", "unsynchronized server responded for TrueTime");     // Catch: Throwable -> L66
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "leap_" + r0, r6);     // Catch: Throwable -> L66
        r9.close();     // Catch: Exception -> L82 Throwable -> L89
        monitor-exit(this);
        return;
    L47:
        double r112 = Math.abs((r17 - r18) - (r22 - r20));     // Catch: Throwable -> L66
        if (r112 < r30) goto L53;
        tv.athena.live.utils.a.f("SntpClient", "server_response_delay too large for comfort " + r112 + "[actual] >= " + r30 + "[expected]");     // Catch: Throwable -> L66
        StringBuilder r23 = new StringBuilder();     // Catch: Throwable -> L66
        r23.append(r112);     // Catch: Throwable -> L66
        r23.append("");     // Catch: Throwable -> L66
        r6.put("delay", r23.toString());     // Catch: Throwable -> L66
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "delay_" + r30, r6);     // Catch: Throwable -> L66
        r9.close();     // Catch: Exception -> L82 Throwable -> L89
        monitor-exit(this);
        return;
    L53:
        long r24 = Math.abs(r18 - System.currentTimeMillis());     // Catch: Throwable -> L66
        if (r24 < 10000) goto L59;
        tv.athena.live.utils.a.f("SntpClient", "Request was sent more than 10 seconds back " + r24);     // Catch: Throwable -> L66
        r6.put("timeElapsedSinceRequest", r24 + "");     // Catch: Throwable -> L66
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "10_000", r6);     // Catch: Throwable -> L66
        r9.close();     // Catch: Exception -> L82 Throwable -> L89
        monitor-exit(this);
        return;
    L59:
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "0", r6);     // Catch: Throwable -> L66
        this.e = r27;     // Catch: Throwable -> L66
        this.d.set(true);     // Catch: Throwable -> L66
        tv.athena.live.utils.a.f("SntpClient", "---- SNTP successful response from " + r27);     // Catch: Throwable -> L66
        a(r15);     // Catch: Throwable -> L66
        tv.athena.live.utils.a.f("SntpClient", "---- SNTP successful response server time  " + e.j() + "，phase difference =" + (e.j() - System.currentTimeMillis()));     // Catch: Throwable -> L66
        r9.close();     // Catch: Exception -> L82 Throwable -> L89
    L87:
        monitor-exit(this);
        return;
    L66:
        th = th;
    L68:
        th = th;
    L70:
        th = th;
    L84:
        e = e;
        r5 = r6;
    L86:
        tv.athena.live.utils.a.d("SntpClient", "---- SNTP request failed for " + r27, e);     // Catch: Throwable -> L89
        n.j(tv.athena.live.constants.a.c(), System.currentTimeMillis() - r7, "exception", r5);     // Catch: Throwable -> L89
    L82:
        e = e;
    L89:
        th = move-exception;
        throw th;
    }

    long l(long[] r5) {
        long r0 = g(r5);
        return r5[3] + r0;
    }

    public boolean n() {
        return this.d.get();
    }
}
