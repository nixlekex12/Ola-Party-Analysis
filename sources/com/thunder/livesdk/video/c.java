package com.thunder.livesdk.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import com.thunder.livesdk.ThunderMultiVideoViewParam;
import com.thunder.livesdk.ThunderRtcConstant;
import com.thunder.livesdk.log.ThunderLog;
import com.yy.mediaframework.Constant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private com.yy.videoplayer.view.e[] a;
    private com.yy.videoplayer.view.e b;
    private int c;
    private Context d;
    private ConcurrentHashMap<String, C0632c> e;
    private Constant.MultiLianmaiMode f;
    private com.yy.videoplayer.view.a g;
    private WeakReference<ThunderVideoPlayEngineImp> h;
    private Object i;
    private VideoPlayerView j;

    class a extends SparseArray<Constant.MultiLianmaiMode> {
        final /* synthetic */ c a;

        a(c r1, int r2) {
            this.a = r1;
            super(r2);
            Constant.MultiLianmaiMode r3 = Constant.MultiLianmaiMode.NormalMode;
            put(0, r3);
            put(1, r3);
            put(2, Constant.MultiLianmaiMode.TwoPersonMode);
            put(3, Constant.MultiLianmaiMode.ThreePersonMode);
            put(4, Constant.MultiLianmaiMode.FourPersonMode);
            put(5, Constant.MultiLianmaiMode.FivePersonMode);
            put(6, Constant.MultiLianmaiMode.SixPersonMode);
            put(7, Constant.MultiLianmaiMode.SevenPersonMode);
            put(8, Constant.MultiLianmaiMode.EightPersonMode);
            put(9, Constant.MultiLianmaiMode.NinePersonMode);
        }
    }

    class b extends C0632c {
        final /* synthetic */ int e;
        final /* synthetic */ c f;

        b(c r1, int r2) {
            this.f = r1;
            this.e = r2;
            this.a = r2;
        }
    }

    /* JADX INFO: renamed from: com.thunder.livesdk.video.c$c, reason: collision with other inner class name */
    public static class C0632c {
        public int a;
        public long b;
        public int c;
        public int d;

        public C0632c() {
            this.a = -1;
            this.d = ThunderRtcConstant.ThunderVideoDynamicRangeType.THUNDER_VIDEO_DYNAMIC_RANGE_SDR;
        }

        public String toString() {
            return "Seat{, seatIdx=" + this.a + ", status=" + this.c + ", dynamicRangeType=" + this.d + '}';
        }
    }

    public c(Context r2, ThunderVideoPlayEngineImp r3) {
        this.i = new Object();
        this.d = r2;
        this.e = new ConcurrentHashMap();
        this.h = new WeakReference(r3);
    }

    public static <T> int a(T[] r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.length;
    }

    private int b(String r10, int r11, boolean r12) {
        ThunderLog.release("ThunderPlayerView", "bindSeat streamKey:" + r10 + ", seatNo:" + r11 + ", isKeepImage:" + r12);
        ConcurrentHashMap<String, C0632c> r0 = this.e;
        monitor-enter(r0);
        C0632c r1 = h(r10);     // Catch: Throwable -> L41
        if (r1 != null) goto L7;
    L14:
        if (r11 >= 0) goto L18;
        ThunderLog.error("ThunderPlayerView", "updateSeat invalid seat:" + r11 + " invalid!");     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        return -1;
    L18:
        if (r1 != null) goto L21;
        r1 = new b(this, r11);     // Catch: Throwable -> L41
    L32:
        if (r1.a >= 0) goto L34;
    L38:
        this.e.put(r10, r1);     // Catch: Throwable -> L41
        ThunderLog.release("ThunderPlayerView", "bindSeat updateseat streamKey:" + r10 + ", seat:" + r11 + " >> " + r1 + ", streamId:" + r1.b);     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        return 0;
    L34:
        if (r1.c != 0) goto L38;
        if (r1.b == (-1)) goto L38;
        l(r1);     // Catch: Throwable -> L41
        goto L38
    L21:
        if (r1.a != r11) goto L23;
    L28:
        r1.a = r11;     // Catch: Throwable -> L41
        if (n(r10, r11, r12) <= 0) goto L32;
        ThunderLog.error("ThunderPlayerView", "bindSeat busy!!");     // Catch: Throwable -> L41
        goto L32
    L23:
        if (r1.c != 1) goto L28;
        if (ThunderLog.isInfoValid() == false) goto L27;
        ThunderLog.info("ThunderPlayerView", "bindSeat updateseat had linked:" + r10 + " will unlink!!");     // Catch: Throwable -> L41
    L27:
        v(r1, r12);     // Catch: Throwable -> L41
        goto L28
    L7:
        if (r1.a < 0) goto L14;
        if (r1.b == (-1)) goto L14;
        if (r11 >= 0) goto L14;
        ThunderLog.release("ThunderPlayerView", "bindSeat unlink:" + r10 + ", seatId: " + r11 + ", streamId:" + r1.b);     // Catch: Throwable -> L41
        v(r1, r12);     // Catch: Throwable -> L41
        r1.a = -1;     // Catch: Throwable -> L41
        monitor-exit(r0);     // Catch: Throwable -> L41
        return 0;
    L41:
        th = move-exception;
        throw th;
    }

    private com.yy.videoplayer.view.e d(ThunderMultiVideoViewCoordinate r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        com.yy.videoplayer.view.e r0 = new com.yy.videoplayer.view.e();
        r0.b = r3.mX;
        r0.c = r3.mY;
        r0.e = r3.mHeight;
        r0.d = r3.mWidth;
        r0.a = r3.mIndex;
        return r0;
    }

    private com.yy.videoplayer.view.e e(com.yy.videoplayer.videoview.a r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        com.yy.videoplayer.view.e r0 = new com.yy.videoplayer.view.e();
        r0.b = r3.b;
        r0.c = r3.c;
        r0.e = r3.e;
        r0.d = r3.d;
        r0.a = r3.a;
        return r0;
    }

    private int l(C0632c r11) {
        int r2 = -1;
        if (r11 == null) goto L16;
        VideoPlayerView r3 = this.j;
        if (r3 == null) goto L13;
        int r4 = r11.a;
        if (r4 < 0) goto L13;
        long r5 = r11.b;
        if (r5 == 0) goto L13;
        if (r11.c != 0) goto L13;
        r2 = r3.linkToStream(r5, r4, r11.d);
    L13:
        if (r2 < 0) goto L15;
        r11.c = 1;
    L15:
        ThunderLog.release("ThunderPlayerView", "link-Seat streamId:" + r11.b + ", seatIdx:" + r11.a + ", dynamicRangeType:" + r11.d + ", mPlayerView:" + this.j + ", ret:" + r2);
    L17:
        return r2;
    L16:
        ThunderLog.error("ThunderPlayerView", "link-Seat:" + r11 + ", ret:-1");
        goto L17
    }

    private int n(String r11, int r12, boolean r13) {
        if (r12 < 0) goto L26;
        C0632c r0 = h(r11);
        ArrayList<C0632c> r1 = g(r12);
        if (r1 != null) goto L6;
        return 0;
    L6:
        if (r1.size() <= 0) goto L43;
        Iterator<C0632c> r2 = r1.iterator();
    L9:
        if (r2.hasNext() == false) goto L44;
        C0632c r3 = r2.next();
        if (r3 == null) goto L9;
        if (r3 == r0) goto L9;
        long r4 = r3.b;
        if (r4 == 0) goto L9;
        long r7 = r0.b;
        if (r7 == 0) goto L9;
        if ((r4 >> 32) == (r7 >> 32)) goto L9;
        ThunderLog.error("ThunderPlayerView", "processBusySeat process streamKey:" + r11 + ", busyStreamId:" + r3.b + ", seat:" + r12 + " busy!");
        v(r3, r13);
        r3.a = -1;
        WeakReference<ThunderVideoPlayEngineImp> r14 = this.h;
        if (r14 != null) goto L22;
        return 1;
    L22:
        if (r14.get() == null) goto L41;
        this.h.get().onMultiViewSeatInfoChangedNotify(r3.b, r3.a);
        return 1;
    L41:
        return 1;
    L44:
        return 0;
    L43:
        return 0;
    L26:
        return 0;
    }

    private int v(C0632c r9, boolean r10) {
        int r0 = -1;
        if (r9 == null) goto L16;
        VideoPlayerView r1 = this.j;
        if (r1 == null) goto L13;
        int r2 = r9.a;
        if (r2 < 0) goto L13;
        long r3 = r9.b;
        if (r3 == 0) goto L13;
        if (r9.c != 1) goto L13;
        r0 = r1.unLinkFromStream(r3, r2, r10);
    L13:
        if (r0 < 0) goto L15;
        r9.c = 0;
        r9.d = ThunderRtcConstant.ThunderVideoDynamicRangeType.THUNDER_VIDEO_DYNAMIC_RANGE_SDR;
    L15:
        ThunderLog.release("ThunderPlayerView", "unlink-Seat streamId:" + r9.b + ", seatIdx:" + r9.a + ", mPlayerView:" + this.j + ", ret:" + r0 + ", isKeepImage:" + r10);
    L16:
        return r0;
    }

    private void y(int r4) {
        VideoPlayerView r0 = this.j;
        if (r0 == null) goto L15;
        int r1 = this.c;
        if (r1 == 0) goto L9;
        if (r1 == r4) goto L9;
        q();
        this.j.updateMultiViewLayout(this.g);
        StringBuilder r2 = new StringBuilder();
        String r3 = "need redraw, update MultiPlayerViewLayout:";
    L8:
        r2.append(r3);
        r2.append(this.c);
        ThunderLog.release("ThunderPlayerView", r2.toString());
    L14:
        this.j.enterMultiVideoViewMode(this.g, this.f);
    L9:
        if (r1 == 0) goto L11;
        if (r1 != r4) goto L11;
    L13:
        r0.updateMultiViewLayout(this.g);
        r2 = new StringBuilder();
        r3 = "just update MultiPlayerViewLayout:";
    L11:
        if (r1 != 0) goto L14;
        if (r1 >= r4) goto L14;
    L15:
        this.c = r4;
    }

    public int A(String r6, int r7, boolean r8) {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ThunderPlayerView", "updateSeat streamKey:" + r6 + ", seat:" + r7 + ", isKeepImage:" + r8);
    L6:
        if (r7 >= this.c) goto L21;
        if (r6 == null) goto L21;
        com.yy.videoplayer.view.e[] r0 = this.a;
        if (r0 == null) goto L20;
        if (r0.length != 1) goto L20;
        com.yy.videoplayer.view.e r1 = r0[0];
        if (r1.e != (-2)) goto L20;
        if (r1.d != (-2)) goto L20;
        if (r7 != (-1)) goto L20;
        r7 = 0;
    L20:
        return b(r6, r7, r8);
    L21:
        ThunderLog.error("ThunderPlayerView", "updateSeat:" + r7 + "maxSeats:" + this.c + "streamKey:" + r6);
        return -1;
    }

    public void c(String r7, long r8, boolean r10) {
        if (r7 != null) goto L6;
        String r9 = "ThunderPlayerView";
        String r11 = "bindStreamToSeat streamKey null";
    L4:
        ThunderLog.error(r9, r11);
        return;
    L6:
        ConcurrentHashMap<String, C0632c> r0 = this.e;
        if (r0 != null) goto L10;
        r9 = "ThunderPlayerView";
        r11 = "bindStreamToSeat mStreamKeyToSeatMap null";
        goto L4
    L10:
        if (r8 != 0) goto L12;
    L39:
        r9 = "ThunderPlayerView";
        r11 = "bindStreamToSeat streamId:" + r8;
        goto L4
    L12:
        if (r8 == (-1)) goto L39;
        monitor-enter(r0);
        C0632c r1 = h(r7);     // Catch: Throwable -> L36
        if (r1 != null) goto L21;
        C0632c r12 = new C0632c();     // Catch: Throwable -> L36
        r12.b = r8;     // Catch: Throwable -> L36
        this.e.put(r7, r12);     // Catch: Throwable -> L36
        monitor-exit(r0);     // Catch: Throwable -> L36
        return;
    L21:
        if (r1.a < 0) goto L32;
        if (r1.c != 1) goto L32;
        if (ThunderLog.isInfoValid() == false) goto L27;
        ThunderLog.info("ThunderPlayerView", "bindStreamToSeat replace and link: seatItem.streamId:" + r1.b + ", streamId:" + r8 + ", isNeedRelink:" + r10);     // Catch: Throwable -> L36
    L27:
        if (r10 == true) goto L29;
    L34:
        monitor-exit(r0);     // Catch: Throwable -> L36
        return;
    L29:
        if (r1.b == r8) goto L34;
        v(r1, true);     // Catch: Throwable -> L36
        r1.b = r8;     // Catch: Throwable -> L36
        l(r1);     // Catch: Throwable -> L36
    L32:
        if (r1.c != 0) goto L34;
        r1.b = r8;     // Catch: Throwable -> L36
        l(r1);     // Catch: Throwable -> L36
        ThunderLog.release("ThunderPlayerView", "bindStreamToSeat update seatItem.streamId:" + r8 + ", seatId:" + r1.a);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    }

    public void f() {
        ThunderLog.release("ThunderPlayerView", "destroyVideoPlayerView");
        if (this.e == null) goto L5;
        u();
        this.e.clear();
    L5:
        VideoPlayerView r0 = this.j;
        if (r0 == null) goto L11;
        com.yy.videoplayer.view.a r2 = this.g;
        if (r2 == null) goto L10;
        r2.c = null;
        r0.updateMultiViewLayout(r2);
    L10:
        this.j.leaveMultiVideoViewMode();
    L11:
        this.j = null;
        this.g = null;
    }

    public ArrayList<C0632c> g(int r5) {
        ArrayList<C0632c> r0 = new ArrayList(0);
        ConcurrentHashMap<String, C0632c> r1 = this.e;
        if (r1 == null) goto L11;
        if (r5 < 0) goto L11;
        Iterator<Map.Entry<String, C0632c>> r2 = r1.entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        C0632c r3 = r2.next().getValue();
        if (r3.a != r5) goto L7;
        r0.add(r3);
    L11:
        return r0;
    }

    public C0632c h(String r5) {
        ConcurrentHashMap<String, C0632c> r0 = this.e;
        if (r0 != null) goto L6;
        ThunderLog.error("ThunderPlayerView", "mStreamKeyToSeatMap null");
        return null;
    L6:
        C0632c r1 = r0.get(r5);
        if (ThunderLog.isInfoValid() == false) goto L9;
        ThunderLog.info("ThunderPlayerView", "findSeatByStreamKey:" + r5 + ", caches:" + this.e);
    L9:
        return r1;
    }

    public VideoPlayerView i() {
        return this.j;
    }

    public Bitmap j(String r3) {
        if (ThunderLog.isInfoValid() == false) goto L6;
        ThunderLog.info("ThunderPlayerView", "getVideoScreenshot:" + r3);
    L6:
        if (this.e != null) goto L8;
        return null;
    L8:
        if (this.j == null) goto L15;
        C0632c r4 = h(r3);
        if (r4 != null) goto L12;
        return null;
    L12:
        return this.j.getVideoScreenshot(r4.a);
    L15:
        return null;
    }

    public void k(ThunderMultiVideoViewParam r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        ArrayList<com.yy.videoplayer.videoview.a> r0 = r6.mVideoPositions;
        if (r0 == null) goto L7;
    L9:
        ArrayList<ThunderMultiVideoViewCoordinate> r1 = r6.mVideoViewPositions;
        int r2 = 0;
        if (r1 == null) goto L19;
        int r3 = r1.size();
        this.a = new com.yy.videoplayer.view.e[r3];
    L12:
        if (r2 >= r3) goto L17;
        if (r6.mVideoViewPositions.get(r2).mIndex >= r3) goto L16;
        this.a[r6.mVideoViewPositions.get(r2).mIndex] = d(r6.mVideoViewPositions.get(r2));
    L16:
        r2 = r2 + 1;
        goto L12
    L17:
        com.yy.videoplayer.view.e r4 = d(r6.mBgViewPosition);
    L18:
        this.b = r4;
    L28:
        int r5 = a(this.a);
        com.yy.videoplayer.view.a r7 = new com.yy.videoplayer.view.a(r5);
        this.g = r7;
        r7.b = this.a;
        r7.d = this.b;
        r7.c = r6.mBgBitmap;
        this.f = new a(this, 10).get(a(this.a));
        y(r5);
        if (ThunderLog.isInfoValid() == false) goto L38;
        ThunderLog.info("ThunderPlayerView", "initMultiPlayerViewLayout mVideoCount:" + this.c + ", layoutParam:" + r6.toString());
        return;
    L38:
        return;
    L19:
        if (r0 == null) goto L28;
        this.a = new com.yy.videoplayer.view.e[r0.size()];
    L22:
        if (r2 >= r6.mVideoPositions.size()) goto L27;
        if (r6.mVideoPositions.get(r2).a >= r6.mVideoPositions.size()) goto L26;
        this.a[r6.mVideoPositions.get(r2).a] = e(r6.mVideoPositions.get(r2));
    L26:
        r2 = r2 + 1;
        goto L22
    L27:
        r4 = e(r6.mBgPosition);
        goto L18
    L7:
        if (r6.mVideoViewPositions != null) goto L9;
    }

    public void m(String r6, long r7, int r9, boolean r10) {
        if (r6 != null) goto L6;
        String r8 = "ThunderPlayerView";
        String r11 = "prepareStreamSeat streamKey null";
    L4:
        ThunderLog.error(r8, r11);
        return;
    L6:
        ConcurrentHashMap<String, C0632c> r0 = this.e;
        if (r0 != null) goto L10;
        r8 = "ThunderPlayerView";
        r11 = "prepareStreamSeat mStreamKeyToSeatMap null";
        goto L4
    L10:
        if (r7 != 0) goto L12;
    L38:
        r8 = "ThunderPlayerView";
        r11 = "prepareStreamSeat streamId:" + r7;
        goto L4
    L12:
        if (r7 == (-1)) goto L38;
        monitor-enter(r0);
        C0632c r1 = h(r6);     // Catch: Throwable -> L35
        if (r1 != null) goto L21;
        C0632c r12 = new C0632c();     // Catch: Throwable -> L35
        r12.b = r7;     // Catch: Throwable -> L35
        r12.d = r9;     // Catch: Throwable -> L35
        this.e.put(r6, r12);     // Catch: Throwable -> L35
        monitor-exit(r0);     // Catch: Throwable -> L35
        return;
    L21:
        if (r1.a < 0) goto L31;
        if (r1.b == r7) goto L31;
        if (r1.c != 1) goto L31;
        ThunderLog.release("ThunderPlayerView", "prepareStreamSeat replace and link seatItem.streamId:" + r1.b + ", streamId:" + r7 + ", dynamicRangeType:" + r9 + ", isKeepImage:" + r10);     // Catch: Throwable -> L35
        v(r1, r10);     // Catch: Throwable -> L35
        r1.b = r7;     // Catch: Throwable -> L35
        if (r9 == r1.d) goto L29;
        r1.d = r9;     // Catch: Throwable -> L35
    L29:
        l(r1);     // Catch: Throwable -> L35
    L33:
        monitor-exit(r0);     // Catch: Throwable -> L35
        return;
    L31:
        if (r1.c != 0) goto L33;
        r1.b = r7;     // Catch: Throwable -> L35
        r1.d = r9;     // Catch: Throwable -> L35
        ThunderLog.release("ThunderPlayerView", "prepareStreamSeat update seatItem.streamId:" + r7 + ", seatId:" + r1.a);     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;
    }

    public void o() {
        ThunderLog.release("ThunderPlayerView", "quitRoom");
        q();
        this.e.clear();
    }

    public C0632c p(String r2) {
        return this.e.remove(r2);
    }

    public void q() {
        if (this.e == null) goto L6;
        x();
        ThunderLog.release("ThunderPlayerView", "resetAll");
        return;
    }

    public void r(String r3, int r4) {
        ThunderLog.release("ThunderPlayerView", "setMirrorMode:" + r3 + ", mirrorMode:" + r4);
        if (this.e != null) goto L5;
        return;
    L5:
        if (this.j == null) goto L11;
        C0632c r5 = h(r3);
        if (r5 == null) goto L12;
        this.j.setMirrorMode(r5.a, r4);
        return;
    L12:
        return;
    }

    public boolean s(String r3, int r4) {
        ThunderLog.release("ThunderPlayerView", "setScaleMode:" + r3 + ", scaleMode:" + r4);
        if (this.e != null) goto L5;
    L10:
        return true;
    L5:
        if (this.j == null) goto L10;
        if (r4 < 0) goto L10;
        C0632c r5 = h(r3);
        if (r5 == null) goto L10;
        return this.j.setScaleMode(r5.a, r4);
    }

    public int t(String r9, String r10, long r11) {
        if (r9 != null) goto L4;
    L21:
        ThunderLog.release("ThunderPlayerView", "switchDualVideoView old:" + r9 + ", new:" + r10 + ", streamId:" + r11);
        return -1;
    L4:
        if (r11 == 0) goto L21;
        if (r11 == (-1)) goto L21;
        ConcurrentHashMap<String, C0632c> r0 = this.e;
        monitor-enter(r0);
        C0632c r12 = p(r9);     // Catch: Throwable -> L18
        int r1 = 0;
        if (r12 == null) goto L16;
        VideoPlayerView r2 = this.j;     // Catch: Throwable -> L18
        if (r2 == null) goto L15;
        r1 = r2.switchDualVideoView(r12.b, r11, r12.a);     // Catch: Throwable -> L18
    L15:
        r12.b = r11;     // Catch: Throwable -> L18
        this.e.put(r10, r12);     // Catch: Throwable -> L18
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L18:
        th = move-exception;
        throw th;
    }

    public int u() {
        ConcurrentHashMap<String, C0632c> r0 = this.e;
        if (r0 == null) goto L10;
        Iterator<Map.Entry<String, C0632c>> r1 = r0.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        C0632c r2 = r1.next().getValue();
        if (r2 == null) goto L6;
        v(r2, false);
    L10:
        return 0;
    }

    public int w(String r3, boolean r4) {
        C0632c r5 = h(r3);
        int r6 = v(r5, r4);
        if (r5 == null) goto L5;
        r5.b = -1;
    L5:
        return r6;
    }

    public int x() {
        ConcurrentHashMap<String, C0632c> r0 = this.e;
        if (r0 == null) goto L14;
        Iterator<Map.Entry<String, C0632c>> r1 = r0.entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L14;
        C0632c r2 = r1.next().getValue();
        if (r2 == null) goto L6;
        v(r2, false);
        r2.a = -1;
        WeakReference<ThunderVideoPlayEngineImp> r3 = this.h;
        if (r3 == null) goto L6;
        if (r3.get() == null) goto L6;
        this.h.get().onMultiViewSeatInfoChangedNotify(r2.b, r2.a);
    L14:
        return 0;
    }

    public void z(Object r4) {
        ThunderLog.release("ThunderPlayerView", "updateMultiPlayerView mPlayerView:" + this.j + ", targetView:" + r4);
        if (r4 != null) goto L12;
        u();
        Object r1 = this.i;
        monitor-enter(r1);
        this.j = null;     // Catch: Throwable -> L9
        monitor-exit(r1);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    L12:
        VideoPlayerView r2 = this.j;
        if (r2 == r4) goto L15;
        if (r2 == null) goto L22;
        if (r2 == r4) goto L22;
        u();
        this.j = null;
    L22:
        if ((r4 instanceof ThunderPlayerMultiView) == false) goto L25;
        this.j = (ThunderPlayerMultiView) r4;
    L25:
        if ((r4 instanceof ThunderPlayerView) == false) goto L28;
        this.j = (ThunderPlayerView) r4;
    L28:
        if ((r4 instanceof ThunderPlayerTextureView) == false) goto L31;
        this.j = (ThunderPlayerTextureView) r4;
    L31:
        if ((r4 instanceof ThunderPlayerSurfaceView) == false) goto L33;
        this.j = (ThunderPlayerSurfaceView) r4;
    L33:
        VideoPlayerView r5 = this.j;
        if (r5 == null) goto L36;
        r5.enterMultiVideoViewMode(this.g, this.f);
    L36:
        ThunderLog.release("ThunderPlayerView", "updateMultiPlayerView exit");
        return;
    L15:
        if (ThunderLog.isInfoValid() == false) goto L40;
        ThunderLog.info("ThunderPlayerView", "updateMultiPlayerView already exist");
        return;
    }
}
