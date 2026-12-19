package com.yy.videoplayer;

import com.yy.videoplayer.decoder.HardDecodeWay;
import com.yy.videoplayer.decoder.HardDecodeWayBuffer;
import com.yy.videoplayer.decoder.HardDecodeWayGpu;
import com.yy.videoplayer.decoder.HardDecodeWaySimplified;
import com.yy.videoplayer.decoder.YYVideoLibMgr;
import com.yy.videoplayer.render.YMFImageBuffer;
import com.yy.videoplayer.utils.k;
import com.yy.videoplayer.utils.n;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes10.dex */
public class YMFStreamManager {
    private static final byte[] a = null;
    private static YMFStreamManager b;
    private static ConcurrentLinkedQueue<c> c;
    private static ConcurrentHashMap<Long, HardDecodeWay> d;
    private static ConcurrentHashMap<Long, VideoFrameInter> e;
    private static ConcurrentHashMap<Long, YMFImageBuffer> f;
    private static ConcurrentHashMap<Long, com.yy.videoplayer.utils.b> g;
    private static c h;
    private static ConcurrentHashMap<Long, ArrayList<VideoRenderNotify>> i;
    private static ConcurrentHashMap<Long, b> j;
    private static ConcurrentHashMap<Long, Integer> k;
    private static ConcurrentHashMap<Long, Boolean> l;
    private static boolean m;
    private static boolean n;
    private static boolean o;
    private static ConcurrentHashMap<Long, Boolean> p;
    private static long q;
    private static long r;

    class a implements c {
        final /* synthetic */ YMFStreamManager a;

        a(YMFStreamManager r1) {
            this.a = r1;
        }

        @Override // com.yy.videoplayer.c
        public void a(long r1, YMFImageBuffer r3) {
        }

        @Override // com.yy.videoplayer.c
        public void b(long r1, YMFImageBuffer r3) {
        }

        @Override // com.yy.videoplayer.c
        public void c(long r4, YMFImageBuffer r6) {
            YMFStreamManager.a(r4, r6);
            ConcurrentLinkedQueue r0 = YMFStreamManager.b();
            monitor-enter(r0);
            Iterator r1 = YMFStreamManager.b().iterator();     // Catch: Throwable -> L10
        L6:
            if (r1.hasNext() == false) goto L8;
            ((c) r1.next()).c(r4, r6);     // Catch: Throwable -> L10
            goto L6
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }
    }

    private static class b {
        public int a;
        public long b;

        public b(int r1, long r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        a = new byte[1];
        c = new ConcurrentLinkedQueue();
        d = new ConcurrentHashMap();
        e = new ConcurrentHashMap();
        f = new ConcurrentHashMap();
        g = new ConcurrentHashMap();
        i = new ConcurrentHashMap();
        j = new ConcurrentHashMap();
        k = new ConcurrentHashMap();
        l = new ConcurrentHashMap();
        m = false;
        n = false;
        o = false;
        p = new ConcurrentHashMap();
        q = System.currentTimeMillis();
        r = -1;
    }

    private YMFStreamManager() {
        h = new a(this);
    }

    static /* synthetic */ void a(long r0, YMFImageBuffer r2) {
        e(r0, r2);
    }

    static /* synthetic */ ConcurrentLinkedQueue b() {
        return c;
    }

    public static boolean d(long r3) {
        ConcurrentLinkedQueue<c> r0 = c;
        monitor-enter(r0);
        Iterator<c> r1 = c.iterator();     // Catch: Throwable -> L15
    L6:
        if (r1.hasNext() == false) goto L12;
        if (((com.yy.videoplayer.view.b) r1.next()).p(r3) == null) goto L6;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return true;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L15:
        th = move-exception;
        throw th;
    }

    private static void e(long r8, YMFImageBuffer r10) {
        ConcurrentHashMap<Long, b> r0 = j;
        monitor-enter(r0);
    L46:
        th = move-exception;
        throw th;
    L5:
        if (j.get(Long.valueOf(r8)) != null) goto L7;
        b r1 = new b(-1, -1);     // Catch: Throwable -> L46
    L8:
        int r3 = r10.mSsrc;     // Catch: Throwable -> L46
        if (r3 != 0) goto L12;
        r10.mNeedRendered = true;     // Catch: Throwable -> L46
        r10.mNotifyRenderInfo = true;     // Catch: Throwable -> L46
    L11:
        r10.mIgnore = false;     // Catch: Throwable -> L46
    L32:
        if (r10.mNeedRendered != true) goto L34;
        k.put(Long.valueOf(r10.mStreamId), Integer.valueOf(r10.mSsrc));     // Catch: Throwable -> L46
    L34:
        boolean r9 = r10.mIgnore;     // Catch: Throwable -> L46
        if (r9 != true) goto L37;
        r10.mMultiIgnoreState = true;     // Catch: Throwable -> L46
    L38:
        monitor-exit(r0);     // Catch: Throwable -> L46
        if (r10.mNeedRendered == true) goto L42;
    L44:
        n.e(null, "YMFStreamManager", " ssrc in " + r1.a + "!=" + r10.mSsrc + ",pts " + r10.mPts + " " + r10.mNeedRendered + "," + r10.mNotifyRenderInfo + "," + r10.mIgnore);
        return;
    L42:
        if (r10.mNotifyRenderInfo == false) goto L44;
        if (r9 == true) goto L44;
        return;
    L37:
        r10.mMultiIgnoreState = false;     // Catch: Throwable -> L46
        goto L38
    L12:
        if (r3 != 1) goto L16;
        r10.mNeedRendered = false;     // Catch: Throwable -> L46
        r10.mNotifyRenderInfo = false;     // Catch: Throwable -> L46
        r10.mIgnore = false;     // Catch: Throwable -> L46
        ConcurrentHashMap<Long, Boolean> r2 = l;     // Catch: Throwable -> L46
        Long r11 = Long.valueOf(r8);     // Catch: Throwable -> L46
        Boolean r12 = Boolean.TRUE;     // Catch: Throwable -> L46
    L14:
        r2.put(r11, r12);     // Catch: Throwable -> L46
        goto L32
    L16:
        if (r1.a != (-1)) goto L19;
        r10.mNeedRendered = true;     // Catch: Throwable -> L46
        r10.mNotifyRenderInfo = true;     // Catch: Throwable -> L46
        goto L11
    L19:
        if (k.get(Long.valueOf(r10.mStreamId)) == null) goto L25;
        if (k.get(Long.valueOf(r10.mStreamId)).intValue() == r10.mSsrc) goto L25;
        r10.mNeedRendered = true;     // Catch: Throwable -> L46
        r10.mNotifyRenderInfo = true;     // Catch: Throwable -> L46
    L23:
        r10.mIgnore = true;     // Catch: Throwable -> L46
    L25:
        if (r1.a == r10.mSsrc) goto L28;
        r10.mNeedRendered = false;     // Catch: Throwable -> L46
        r10.mNotifyRenderInfo = false;     // Catch: Throwable -> L46
        r10.mIgnore = false;     // Catch: Throwable -> L46
        r2 = l;     // Catch: Throwable -> L46
        r11 = Long.valueOf(r8);     // Catch: Throwable -> L46
        r12 = Boolean.TRUE;     // Catch: Throwable -> L46
        goto L14
    L28:
        if (l.get(Long.valueOf(r8)) == null) goto L30;
        l.remove(Long.valueOf(r8));     // Catch: Throwable -> L46
        r10.mNeedRendered = true;     // Catch: Throwable -> L46
        r10.mNotifyRenderInfo = true;     // Catch: Throwable -> L46
        goto L23
    L30:
        r10.mNeedRendered = true;     // Catch: Throwable -> L46
        r10.mNotifyRenderInfo = true;     // Catch: Throwable -> L46
        goto L11
    L7:
        r1 = j.get(Long.valueOf(r8));     // Catch: Throwable -> L46
        goto L8
    }

    public static YMFStreamManager g() {
        if (b != null) goto L15;
        byte[] r0 = a;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        b = new YMFStreamManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    private static void i(long r21, byte[] r23) {
        YMFImageBuffer r14 = f.get(Long.valueOf(r21));
        if (r14 == null) goto L29;
        int r0 = r14.mWidth;
        if (r0 == 0) goto L30;
        int r1 = r14.mHeight;
        if (r1 == 0) goto L31;
        if (r23 == null) goto L35;
        int r6 = ((r0 * r1) * 3) / 2;
        ArrayList<VideoRenderNotify> r2 = i.get(Long.valueOf(r21));
        if (r2 != null) goto L13;
        r2 = new ArrayList();
    L13:
        ArrayList<VideoRenderNotify> r15 = r2;
        long r16 = System.currentTimeMillis();
        YYVideoLibMgr.instance().onDecodedFrameData(r21, r14.mWidth, r14.mHeight, r23, r6, r14.mPts);
        boolean r3 = d(r21);
        if (r3 == true) goto L24;
        if (p.get(Long.valueOf(r21)) == null) goto L24;
        if (p.get(Long.valueOf(r21)).booleanValue() == true) goto L24;
        long r9 = k.b();
        r15.add(new VideoRenderNotify(0, r21, r14.mPts, r9, r9, m));
        if (m == false) goto L22;
        n.e("YMFStreamManager", "[Decoder ]", "IgnoreStat mStreamId:" + r21 + " pts:" + r14.mPts);
        m = false;
    L22:
        YYVideoLibMgr.instance().onVideoRenderNotify(r15);
        r15.clear();
        com.yy.videoplayer.stat.e.c().n(r14.mStreamId, 1);
        com.yy.videoplayer.stat.e.c().p(r14.mStreamId, System.currentTimeMillis(), r14.mPts);
        com.yy.videoplayer.stat.e.c().o(r14.mStreamId, (int) (System.currentTimeMillis() - r16));
        return;
    L24:
        if (r != r21) goto L26;
        return;
    L26:
        if ((q - System.currentTimeMillis()) <= 1000) goto L34;
        n.e(null, "[Decoder ]", "checkIfStreamRenderedBySdk:" + r3 + " mStreamVideoPlayRenderMap:" + p.get(Long.valueOf(r21)));
        q = System.currentTimeMillis();
        r = r21;
        return;
    L34:
        return;
    L35:
        return;
    L31:
        return;
    L30:
        return;
    }

    public static ByteBuffer mallocBytebuffer(long r5, int r7, int r8) {
        if (f.containsKey(Long.valueOf(r5)) == false) goto L11;
        YMFImageBuffer r0 = f.get(Long.valueOf(r5));
        if (r0.mWidth == r7) goto L7;
    L10:
        r0.mData = null;
        f.remove(Long.valueOf(r5));
        goto L11
    L7:
        if (r0.mHeight != r8) goto L10;
        return r0.mData;
    L11:
        n.e("YMFStreamManager", "[Decoder ]", "mallocBytebuffer," + r5 + "," + r7 + "x" + r8);
        YMFImageBuffer r1 = new YMFImageBuffer(r7, r8, 2, true);
        if (r1.mData == null) goto L14;
        f.put(Long.valueOf(r5), r1);
    L16:
        return r1.mData;
    L14:
        n.c(null, "[Decoder ]", "mallocBytebuffer error~. buffer.mData == null.");
        goto L16
    }

    public static void notifyDecodedFrameSsrc(long r3, int r5, long r6) {
        ConcurrentHashMap<Long, b> r0 = j;
        monitor-enter(r0);
        b r1 = j.get(Long.valueOf(r3));     // Catch: Throwable -> L11
        if (r1 != null) goto L7;
        r1 = new b(-1, -1);     // Catch: Throwable -> L11
    L8:
        j.put(Long.valueOf(r3), r1);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        r1.b = r6;     // Catch: Throwable -> L11
        r1.a = r5;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public static void onSoftDecodedFrameArrived(long r6, int r8, int[] r9, int r10, int r11, long r12, boolean r14, int r15) {
        YMFImageBuffer r0 = f.get(Long.valueOf(r6));
        if (r0 == null) goto L81;
        if (r8 >= 0) goto L7;
        return;
    L7:
        if (r0.mWidth == r10) goto L9;
    L74:
        n.c(null, "[Decoder ]", "Image buffer size un-match !, image:" + r0.mWidth + "x" + r0.mHeight + " decoder:" + r10 + "x" + r11);
        return;
    L9:
        if (r0.mHeight != r11) goto L74;
        r0.mDts = k.b();
        r0.mPts = r12;
        r0.mStreamId = r6;
        boolean r13 = true;
        int r16 = r10 - 1;
        int r17 = r11 - 1;
        if (r9 != null) goto L14;
    L24:
        boolean r18 = false;
        int r3 = 0;
        int r4 = 0;
    L25:
        r0.mCropLeft = r3;
        r0.mCropRight = r16;
        r0.mCropTop = r4;
        r0.mCropBottom = r17;
        if (r0.mClipWindow == r18) goto L28;
        r0.mChangeRenderMode = true;
    L29:
        r0.mClipWindow = r18;
        r0.mNeedRendered = true;
        r0.mSsrc = r15;
        e(r6, r0);
        ConcurrentHashMap<Long, com.yy.videoplayer.utils.b> r19 = g;
        monitor-enter(r19);
        if (r14 == true) goto L79;
    L56:
        e.d().e(r6, r0.mPts);     // Catch: Throwable -> L54
        ConcurrentLinkedQueue<c> r110 = c;     // Catch: Throwable -> L54
        monitor-enter(r110);     // Catch: Throwable -> L54
        Iterator<c> r111 = c.iterator();     // Catch: Throwable -> L69
    L60:
        if (r111.hasNext() == false) goto L62;
        r111.next().c(r6, r0);     // Catch: Throwable -> L69
        goto L60
    L62:
        monitor-exit(r110);     // Catch: Throwable -> L69
        if (r14 == false) goto L66;
        r13 = false;
    L66:
        n = r13;     // Catch: Throwable -> L54
        monitor-exit(r19);     // Catch: Throwable -> L54
        return;
    L69:
        th = move-exception;
        throw th;     // Catch: Throwable -> L54
    L54:
        th = move-exception;
        throw th;
    L79:
        int r112 = ((r0.mWidth * r0.mHeight) * 3) / 2;     // Catch: Throwable -> L54
        com.yy.videoplayer.utils.b r113 = g.get(Long.valueOf(r6));     // Catch: Throwable -> L54
        if (r113 != null) goto L76;
        r113 = new com.yy.videoplayer.utils.b(r112);     // Catch: Throwable -> L54
        g.put(Long.valueOf(r6), r113);     // Catch: Throwable -> L54
    L76:
        r0.tryLockData();     // Catch: Throwable -> L42 Exception -> L44
        r113.d(r112);     // Catch: Throwable -> L42 Exception -> L44
        r0.mData.rewind();     // Catch: Throwable -> L42 Exception -> L44
        if (r0.mData.limit() < r112) goto L38;
        r0.mData.get(r113.a(), 0, r112);     // Catch: Throwable -> L42 Exception -> L44
        boolean r114 = false;
    L40:
        r0.tryUnlockData();     // Catch: Throwable -> L54
    L48:
        if (n == false) goto L50;
        m = true;     // Catch: Throwable -> L54
    L50:
        if (r114 == true) goto L56;
        i(r6, r113.a());     // Catch: Throwable -> L54
        goto L56
    L38:
        n.c(null, "YMFStreamManager", "byte limit: " + r0.mData.limit() + ", videoSize: " + r112 + ", w: " + r0.mWidth + ",h:" + r0.mHeight);     // Catch: Throwable -> L42 Exception -> L44
        r114 = true;
    L44:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L42
        r0.tryUnlockData();     // Catch: Throwable -> L54
        r114 = true;
    L42:
        th = move-exception;
        r0.tryUnlockData();     // Catch: Throwable -> L54
        throw th;     // Catch: Throwable -> L54
    L28:
        r0.mChangeRenderMode = false;
        goto L29
    L14:
        if (r9.length < 4) goto L24;
        r3 = r9[0];
        if (r3 < 0) goto L24;
        r4 = r9[1];
        if (r4 < 0) goto L24;
        int r5 = r9[2];
        if (r5 <= 0) goto L24;
        int r20 = r9[3];
        if (r20 <= 0) goto L24;
        r16 = (r5 + r3) - 1;
        r17 = (r20 + r4) - 1;
        r18 = true;
        goto L25
    }

    public static void onStreamEnd(long r5) {
    L35:
        e = move-exception;
        n.c(null, "YMFStreamManager", " onStreamEnd :" + e.toString());
        return;
    L3:
        if (f.containsKey(Long.valueOf(r5)) == false) goto L16;
        f.get(Long.valueOf(r5)).mStreamStart = false;     // Catch: Exception -> L35
        ConcurrentLinkedQueue<c> r0 = c;     // Catch: Exception -> L35
        monitor-enter(r0);     // Catch: Exception -> L35
        Iterator<c> r1 = c.iterator();     // Catch: Throwable -> L13
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().a(r5, f.get(Long.valueOf(r5)));     // Catch: Throwable -> L13
        goto L8
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L13
        n.e("YMFStreamManager", "[Decoder ]", "onStreamEnd," + r5);     // Catch: Exception -> L35
        f.remove(Long.valueOf(r5));     // Catch: Exception -> L35
        goto L16
    L13:
        th = move-exception;
        throw th;     // Catch: Exception -> L35
    L16:
        ConcurrentHashMap<Long, b> r2 = j;     // Catch: Exception -> L35
        monitor-enter(r2);     // Catch: Exception -> L35
        j.remove(Long.valueOf(r5));     // Catch: Throwable -> L32
        k.remove(Long.valueOf(r5));     // Catch: Throwable -> L32
        monitor-exit(r2);     // Catch: Throwable -> L32
        p.remove(Long.valueOf(r5));     // Catch: Exception -> L35
        ConcurrentHashMap<Long, com.yy.videoplayer.utils.b> r3 = g;     // Catch: Exception -> L35
        monitor-enter(r3);     // Catch: Exception -> L35
        com.yy.videoplayer.utils.b r4 = g.get(Long.valueOf(r5));     // Catch: Throwable -> L29
        if (r4 == null) goto L25;
        g.remove(Long.valueOf(r5));     // Catch: Throwable -> L29
        r4.b();     // Catch: Throwable -> L29
    L25:
        i.remove(Long.valueOf(r5));     // Catch: Throwable -> L29
        monitor-exit(r3);     // Catch: Throwable -> L29
        e.d().h(r5);     // Catch: Exception -> L35
        com.yy.videoplayer.stat.e.c().a(r5);     // Catch: Exception -> L35
        return;
    L29:
        th = move-exception;
        throw th;     // Catch: Exception -> L35
    L32:
        th = move-exception;
        throw th;     // Catch: Exception -> L35
    }

    public static void onStreamStart(long r5) {
        if (f.containsKey(Long.valueOf(r5)) == false) goto L15;
        f.get(Long.valueOf(r5)).mStreamStart = true;
        ConcurrentLinkedQueue<c> r0 = c;
        monitor-enter(r0);
        Iterator<c> r1 = c.iterator();     // Catch: Throwable -> L12
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().b(r5, f.get(Long.valueOf(r5)));     // Catch: Throwable -> L12
        goto L8
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        n.e("YMFStreamManager", "[Decoder ]", "onStreamStart," + r5);
    L12:
        th = move-exception;
        throw th;
    L15:
        p.put(Long.valueOf(r5), Boolean.FALSE);
        e.d().i(r5);
    }

    public void c(long r2, HardDecodeWay r4) {
        d.put(Long.valueOf(r2), r4);
        if ((r4 instanceof HardDecodeWayBuffer) == false) goto L6;
        ((HardDecodeWayBuffer) r4).setDecoderListener(h);
    L6:
        if ((r4 instanceof HardDecodeWaySimplified) == false) goto L9;
        ((HardDecodeWaySimplified) r4).setDecoderListener(h);
    L9:
        if ((r4 instanceof HardDecodeWayGpu) == false) goto L12;
        ((HardDecodeWayGpu) r4).setDecoderListener(h);
        return;
    }

    public HardDecodeWayBuffer f(long r7) {
        ConcurrentHashMap<Long, HardDecodeWay> r0 = d;
        monitor-enter(r0);
        Iterator<Map.Entry<Long, HardDecodeWay>> r1 = d.entrySet().iterator();     // Catch: Throwable -> L18
    L6:
        if (r1.hasNext() == false) goto L10;
        if (r1.next().getKey().longValue() != r7) goto L6;
        HardDecodeWay r8 = d.get(Long.valueOf(r7));     // Catch: Throwable -> L18
    L12:
        if ((r8 instanceof HardDecodeWayBuffer) == false) goto L16;
        HardDecodeWayBuffer r9 = (HardDecodeWayBuffer) r8;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r9;
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return null;
    L10:
        r8 = null;
    L18:
        th = move-exception;
        throw th;
    }

    public boolean h(c r3) {
        ConcurrentLinkedQueue<c> r0 = c;
        monitor-enter(r0);
        boolean r4 = c.contains(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void j(c r4) {
        ConcurrentLinkedQueue<c> r0 = c;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c.contains(r4) == true) goto L7;
        c.add(r4);     // Catch: Throwable -> L10
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L10
        n.e("YMFStreamManager", "[Decoder ]", "registerListener," + c.size());
    }

    public void k(long r5) {
        Iterator<Map.Entry<Long, HardDecodeWay>> r0 = d.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().getKey().longValue() != r5) goto L4;
        d.remove(Long.valueOf(r5));
        goto L4
    }

    public void l(c r4) {
        ConcurrentLinkedQueue<c> r0 = c;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (c.contains(r4) == false) goto L7;
        c.remove(r4);     // Catch: Throwable -> L10
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L10
        n.e("YMFStreamManager", "[Decoder ]", "unRegisterListener," + c.size());
    }
}
