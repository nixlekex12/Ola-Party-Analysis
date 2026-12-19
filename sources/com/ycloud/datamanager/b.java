package com.ycloud.datamanager;

import android.annotation.TargetApi;
import android.media.MediaFormat;
import android.util.SparseArray;
import com.ycloud.gpuimagefilter.utils.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static b w;
    private static final byte[] x = null;
    private long a;
    private long b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private long k;
    private long l;
    private int m;
    private int n;
    private C0709b o;
    private C0709b p;
    private C0709b q;
    private C0709b r;
    private AtomicBoolean s;
    private int t;
    private MediaFormat u;
    private LinkedList<C0709b> v;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: com.ycloud.datamanager.b$b, reason: collision with other inner class name */
    private class C0709b {
        int a;
        int b;
        int c;
        int d;
        long e;
        long f;
        long g;
        SparseArray<d> h;
        final /* synthetic */ b i;

        private C0709b(b r1) {
            this.i = r1;
        }

        /* synthetic */ C0709b(b r1, a r2) {
            this(r1);
        }
    }

    static {
        x = new byte[1];
    }

    private b() {
        this.a = -1;
        this.b = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.s = new AtomicBoolean(false);
        this.t = com.ycloud.common.d.d().e().t;
        this.u = null;
        this.v = null;
        this.v = new LinkedList();
    }

    private long c() {
        C0709b r0 = this.v.peekFirst();
        C0709b r1 = this.v.peekLast();
        if (r0 == null) goto L6;
        if (r1 == null) goto L6;
        return r1.f - r0.e;
    L6:
        return 0;
    }

    private C0709b d(long r10) {
        Iterator<C0709b> r0 = this.v.iterator();
        C0709b r2 = null;
    L4:
        if (r0.hasNext() == false) goto L17;
        C0709b r3 = r0.next();
        long r4 = r3.e;
        if (r10 >= r4) goto L8;
    L10:
        if (r2 == null) goto L16;
        if (r10 >= r4) goto L16;
        if (r10 <= r2.f) goto L16;
        return r3;
    L16:
        r2 = r3;
        goto L4
    L8:
        if (r10 > r3.f) goto L10;
        return r3;
    L17:
        return null;
    }

    private int e(C0709b r8, long r9) {
        if (r8 != null) goto L4;
        return -1;
    L4:
        if (r8.h == null) goto L41;
        int r0 = 0;
        int r1 = r8.b;
    L7:
        if (r0 > r1) goto L17;
        int r2 = ((r1 - r0) / 2) + r0;
        long r3 = r8.h.get(r2).e;
        if (r3 == r9) goto L10;
        if (r3 > r9) goto L13;
        if (r3 >= r9) goto L7;
        r0 = r2 + 1;
        goto L7
    L13:
        r1 = r2 - 1;
        goto L7
    L10:
        return r2;
    L17:
        long r4 = 0;
        if (r8.h.get(r0) != null) goto L20;
        long r5 = 0;
    L22:
        if (r8.h.get(r1) == null) goto L26;
        r4 = Math.abs(r8.h.get(r1).e - r9);
    L26:
        if (r5 > r4) goto L28;
        return r0;
    L28:
        return r1;
    L20:
        r5 = Math.abs(r8.h.get(r0).e - r9);
        goto L22
    L41:
        return -1;
    }

    private C0709b f(long r6) {
        Iterator<C0709b> r0 = this.v.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        C0709b r1 = r0.next();
        if (r6 < r1.e) goto L4;
        if (r6 > r1.f) goto L4;
        return r1;
    L10:
        return null;
    }

    public static b q() {
        if (w != null) goto L15;
        byte[] r0 = x;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (w != null) goto L9;
        w = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return w;
    }

    private d r(int r9) {
        if (this.q != null) goto L10;
        Iterator<C0709b> r0 = this.v.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        C0709b r1 = r0.next();
        if (r1.d != this.d) goto L6;
        this.q = r1;
    L10:
        C0709b r2 = this.q;
        if (r2 != null) goto L15;
        com.ycloud.toolbox.log.c.e("VideoDataManager", " mCurReadSegment == null ");
        return null;
    L15:
        if (r9 >= 0) goto L17;
    L32:
        com.ycloud.toolbox.log.c.v("VideoDataManager", " end of video segment [" + this.d + "] index " + r9 + " start index 0 end index " + this.q.b);
        return null;
    L17:
        if (r9 > r2.b) goto L32;
        SparseArray<d> r3 = r2.h;
        if (r3 == null) goto L32;
        int r5 = this.n;
        if (r5 == (-1)) goto L31;
        int r7 = this.m;
        if (r7 == (-1)) goto L31;
        if (this.d != r5) goto L31;
        if (r9 < r7) goto L31;
        com.ycloud.toolbox.log.c.v("VideoDataManager", " end of video segment [" + this.d + "] index " + r9 + " mVideoSegmentIndexToDelete " + this.n + " mVideoIndexToDelete " + this.m);
        return null;
    L31:
        return r3.get(r9);
    }

    private d s(int r5) {
        if (this.r != null) goto L10;
        Iterator<C0709b> r0 = this.v.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        C0709b r1 = r0.next();
        if (r1.d != this.e) goto L6;
        this.r = r1;
    L10:
        C0709b r2 = this.r;
        if (r2 != null) goto L13;
        return null;
    L13:
        if (r5 >= 0) goto L15;
    L21:
        com.ycloud.toolbox.log.c.v("VideoDataManager", " end of Video segment [" + this.e + "] index " + r5 + " start index 0 end index " + this.r.b);
        return null;
    L15:
        if (r5 > r2.b) goto L21;
        SparseArray<d> r3 = r2.h;
        if (r3 == null) goto L21;
        return r3.get(r5);
    }

    private void y(long r2, C0709b r4) {
        this.q = r4;
        this.d = r4.d;
        int r3 = e(r4, r2);
    L3:
        this.g = r3;
        d r5 = r(this.g);
        if (r5 == null) goto L8;
        if (r5.f == 4) goto L11;
        com.ycloud.toolbox.log.c.v("VideoDataManager", "Not IDR frame, find Next frame.");
        r3 = this.g + 1;
        goto L3
    L11:
        return;
    }

    @TargetApi(16)
    public void A() {
        C0709b r0 = this.o;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.f != 0) goto L9;
        this.o = null;
        com.ycloud.toolbox.log.c.l("VideoDataManager", "video segment [" + this.c + "] record stop with no frame write, drop it.");
        return;
    L9:
        SparseArray<d> r1 = r0.h;
        d r2 = r1.get(r0.a);
        if (r2 == null) goto L12;
        this.o.e = r2.e;
    L12:
        C0709b r3 = this.o;
        int r5 = this.f - 1;
        r3.b = r5;
        d r4 = r1.get(r5);
        if (r4 == null) goto L15;
        this.o.f = r4.e;
        com.ycloud.toolbox.log.c.l("VideoDataManager", "mCurWriteSegment [" + this.c + "] end  pts " + r4.e);
    L15:
        this.v.add(this.o);
        if (this.u == null) goto L18;
        long r6 = c();
        this.k = r6;
        this.u.setLong("durationUs", r6);
        StringBuilder r7 = new StringBuilder();
        r7.append("video segment [");
        r7.append(this.c);
        r7.append("] end index ");
        r7.append(this.o.b);
        r7.append(" duration ");
        C0709b r8 = this.o;
        r7.append(r8.f - r8.e);
        r7.append(" Total duration ");
        r7.append(this.k);
        r7.append(" TotalFrameCount ");
        r7.append(this.i);
        com.ycloud.toolbox.log.c.l("VideoDataManager", r7.toString());
    L18:
        int r9 = this.f;
        if (r9 <= 0) goto L21;
        C0709b r10 = this.o;
        long r11 = (r10.f - r10.e) / ((long) r9);
        r10.g = r11;
        com.ycloud.toolbox.log.c.k("VideoDataManager", " frame duration %d", new Object[]{Long.valueOf(r11)});
    L21:
        this.p = this.o;
        int r12 = this.c + 1;
        this.c = r12;
        this.o = null;
        this.j = r12;
    }

    public int B(d r10) {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("VideoDataManager", "Should init first !");
        return -1;
    L6:
        C0709b r0 = this.o;
        if (r0 != null) goto L10;
        return -1;
    L10:
        if (r10.c <= 0) goto L34;
        C0709b r1 = this.p;
        if (r1 == null) goto L16;
        long r5 = r1.f;
        if (r5 == (-1)) goto L16;
        r10.e = (r10.e + r5) + r1.g;
    L16:
        SparseArray<d> r2 = r0.h;
        if (r2 == null) goto L20;
        r2.put(this.f, r10);
        this.i++;
    L20:
        if (this.a != (-1)) goto L22;
        this.a = r10.e;
    L22:
        long r3 = r10.e;
        this.b = r3;
        C0709b r6 = this.o;
        if (r6.e != (-1)) goto L25;
        r6.e = r3;
        com.ycloud.toolbox.log.c.l("VideoDataManager", "mCurWriteSegment.mStartPts " + r10.e);
    L25:
        C0709b r4 = this.o;
        r4.f = r10.e;
        int r11 = this.f;
        r4.b = r11;
        this.f = r11 + 1;
        this.k = this.b - this.a;
        C0709b r12 = this.v.peekFirst();
        if (r12 == null) goto L28;
        this.k = this.b - r12.e;
    L28:
        long r7 = this.k;
        if (r7 <= 0) goto L34;
        int r13 = this.i;
        if (r13 <= 0) goto L34;
        this.t = (int) ((((long) r13) * 1000000) / r7);
    L34:
        return this.f - 1;
    }

    @TargetApi(16)
    public void C(MediaFormat r5) {
        if (r5 != null) goto L6;
        com.ycloud.toolbox.log.c.e("VideoDataManager", "writeMediaFormat error ! format == null");
        return;
    L6:
        if (this.u != null) goto L8;
        int r0 = r5.getInteger("width");
        int r1 = r5.getInteger("height");
        this.u = MediaFormat.createVideoFormat(r5.getString("mime"), r0, r1);
    L8:
        ByteBuffer r2 = r5.getByteBuffer("csd-0");
        ByteBuffer r3 = ByteBuffer.allocateDirect(r2.array().length);
        r3.order(ByteOrder.nativeOrder());
        r3.put(r2);
        r3.asReadOnlyBuffer();
        r3.flip();
        r2.rewind();
        this.u.setByteBuffer("csd-0", r3);
        ByteBuffer r6 = r5.getByteBuffer("csd-1");
        ByteBuffer r4 = ByteBuffer.allocateDirect(r6.array().length);
        r4.order(ByteOrder.nativeOrder());
        r4.put(r6);
        r4.asReadOnlyBuffer();
        r4.flip();
        r6.rewind();
        this.u.setByteBuffer("csd-1", r4);
    }

    public boolean a() {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("VideoDataManager", "Should init first !");
        return false;
    L6:
        int r0 = this.g + 1;
        this.g = r0;
        if (r0 <= this.q.b) goto L23;
        C0709b r1 = null;
    L9:
        int r4 = this.d;
        if (r4 >= this.j) goto L19;
        this.d = r4 + 1;
        Iterator<C0709b> r5 = this.v.iterator();
    L13:
        if (r5.hasNext() == false) goto L17;
        C0709b r6 = r5.next();
        if (r6.d != this.d) goto L13;
        r1 = r6;
    L17:
        if (r1 == null) goto L9;
    L19:
        if (r1 != null) goto L22;
        com.ycloud.toolbox.log.c.l("VideoDataManager", "end of video,mCurReadSegIndex " + this.d + " mReadIndex " + this.g);
        return false;
    L22:
        this.q = r1;
        this.g = 0;
        com.ycloud.toolbox.log.c.l("VideoDataManager", "new Read segment index " + this.d + " mReadIndex " + this.g);
    L23:
        return true;
    }

    public boolean b() {
        C0709b r0 = this.r;
        if (r0 != null) goto L5;
        return false;
    L5:
        int r2 = this.h + 1;
        this.h = r2;
        if (r2 <= r0.b) goto L22;
        C0709b r1 = null;
    L8:
        int r3 = this.e;
        if (r3 >= this.j) goto L18;
        this.e = r3 + 1;
        Iterator<C0709b> r4 = this.v.iterator();
    L12:
        if (r4.hasNext() == false) goto L16;
        C0709b r5 = r4.next();
        if (r5.d != this.e) goto L12;
        r1 = r5;
    L16:
        if (r1 == null) goto L8;
    L18:
        if (r1 != null) goto L21;
        com.ycloud.toolbox.log.c.l("VideoDataManager", "end of Video,mCurReadSegIndexForExport " + this.e + " mReadIndexForExport " + this.h);
        return false;
    L21:
        this.r = r1;
        this.h = 0;
        com.ycloud.toolbox.log.c.l("VideoDataManager", "new Read segment index for Export " + this.e + " mReadIndexForExport " + this.h);
    L22:
        return true;
    }

    public void g(List<com.ycloud.gpuimagefilter.utils.a> r12) {
        Iterator<C0709b> r0 = this.v.iterator();
    L4:
        if (r0.hasNext() == false) goto L26;
        C0709b r1 = r0.next();
        int r3 = 0;
    L7:
        if (r3 >= r1.h.size()) goto L4;
        d r4 = r1.h.valueAt(r3);
        if (r4.g == null) goto L25;
        com.ycloud.gpuimagefilter.utils.a r5 = new com.ycloud.gpuimagefilter.utils.a(r4.e / 1000);
        if (r4.g.length <= 0) goto L24;
        int r6 = 0;
    L14:
        if (r6 >= r4.g.length) goto L24;
        com.ycloud.gpuimagefilter.utils.a.C0711a r7 = new com.ycloud.gpuimagefilter.utils.a.C0711a();
        int r8 = 0;
    L16:
        float[] r9 = r4.g[r6].bodyPointsScore;
        if (r8 >= r9.length) goto L19;
        r7.b.add(Float.valueOf(r9[r8]));
        r8 = r8 + 1;
        goto L16
    L19:
        int r10 = 0;
    L20:
        float[] r11 = r4.g[r6].bodyPoints;
        if (r10 >= r11.length) goto L23;
        r7.a.add(Float.valueOf(r11[r10]));
        r10 = r10 + 1;
        goto L20
    L23:
        r5.b.add(r7);
        r6 = r6 + 1;
    L24:
        r12.add(r5);
    L25:
        r3 = r3 + 1;
        goto L7
    }

    public long h() {
        return -1;
    }

    public long i() {
        return this.k;
    }

    public void j(List<f> r12) {
        Iterator<C0709b> r0 = this.v.iterator();
    L4:
        if (r0.hasNext() == false) goto L22;
        C0709b r1 = r0.next();
        int r3 = 0;
    L7:
        if (r3 >= r1.h.size()) goto L4;
        d r4 = r1.h.valueAt(r3);
        if (r4.h == null) goto L21;
        f r5 = new f(r4.e / 1000);
        if (r4.h.length <= 0) goto L20;
        int r6 = 0;
    L14:
        if (r6 >= r4.h.length) goto L20;
        f.a r7 = new f.a();
        int r8 = 0;
    L16:
        float[] r9 = r4.h[r6].facePoints;
        if (r8 >= r9.length) goto L19;
        r7.a.add(Float.valueOf(r9[r8]));
        r8 = r8 + 1;
        goto L16
    L19:
        r5.b.add(r7);
        r6 = r6 + 1;
    L20:
        r12.add(r5);
    L21:
        r3 = r3 + 1;
        goto L7
    }

    public int k() {
        return this.t;
    }

    public int l() {
        d r0 = r(this.g);
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.d;
    }

    public int m() {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("VideoDataManager", "Should init first !");
        return 0;
    L6:
        d r0 = s(this.h);
        if (r0 != null) goto L10;
        return 0;
    L10:
        return r0.d;
    }

    public long n() {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("VideoDataManager", "Should init first !");
        return 0;
    L6:
        int r0 = this.g;
        if (r0 == 0) goto L9;
    L11:
        d r1 = r(r0);
        if (r1 != null) goto L16;
        return -1;
    L16:
        return r1.e;
    L9:
        if (this.d != 0) goto L11;
        return 0;
    }

    public long o() {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("VideoDataManager", "Should init first !");
        return 0;
    L6:
        int r0 = this.h;
        if (r0 == 0) goto L9;
    L11:
        d r1 = s(r0);
        if (r1 != null) goto L16;
        return -1;
    L16:
        return r1.e;
    L9:
        if (this.e != 0) goto L11;
        return 0;
    }

    public MediaFormat p() {
        return this.u;
    }

    public d t() {
        if (this.s.get() == true) goto L7;
        com.ycloud.toolbox.log.c.e("VideoDataManager", "Should init first !");
        return null;
    L7:
        return r(this.g);
    }

    public d u() {
        return s(this.h);
    }

    public void v() {
        this.a = -1;
        this.b = -1;
        this.c = 0;
        this.d = 0;
        this.f = 0;
        this.g = 0;
        this.i = 0;
        this.t = com.ycloud.common.d.d().e().t;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.u = null;
        this.v.clear();
        this.s.set(false);
        com.ycloud.toolbox.log.c.l("VideoDataManager", "reset.");
    }

    public void w(long r5, int r7) {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("VideoDataManager", "Should init first !");
        return;
    L6:
        long r2 = this.a;
        if (r5 < r2) goto L13;
        r2 = this.b;
        if (r5 > r2) goto L13;
        r2 = r5;
    L13:
        C0709b r0 = f(r2);
        if (r0 == null) goto L16;
        y(r2, r0);
        com.ycloud.toolbox.log.c.l("VideoDataManager", " seekto " + r5 + "segment index " + this.d + " mReadIndex " + this.g + " mStartPTS " + this.a + " mEndPTS " + this.b + " mode " + r7);
        return;
    L16:
        C0709b r6 = d(r2);
        if (r6 == null) goto L19;
        com.ycloud.toolbox.log.c.l("VideoDataManager", " before findNearVideoSegmentByPts timeUs " + r2 + " segment start " + r6.e);
        y(r6.e, r6);
        return;
    L19:
        com.ycloud.toolbox.log.c.e("VideoDataManager", "seekTo " + r2 + " error! ");
    }

    public void x(long r6, int r8) {
        long r0 = this.a;
        if (r6 < r0) goto L9;
        r0 = this.b;
        if (r6 > r0) goto L9;
        r0 = r6;
    L9:
        C0709b r2 = f(r0);
        if (r2 == null) goto L12;
        this.r = r2;
        this.e = r2.d;
        this.h = e(r2, r0);
        com.ycloud.toolbox.log.c.l("VideoDataManager", " seekToForExport " + r6 + "segment index for Export " + this.e + " mReadIndexForExport " + this.h + " mStartPTS " + this.a + " mEndPTS " + this.b + " mode " + r8);
        return;
    L12:
        com.ycloud.toolbox.log.c.e("VideoDataManager", "seekTo " + r0 + " error! ");
    }

    public void z() {
        C0709b r0 = new C0709b(this, null);
        r0.h = new SparseArray();
        r0.a = 0;
        r0.b = 0;
        r0.c = 0;
        r0.e = -1;
        r0.f = -1;
        r0.d = this.c;
        this.o = r0;
        this.f = 0;
        this.s.set(true);
        com.ycloud.toolbox.log.c.l("VideoDataManager", "video segment [" + this.c + "] record start.");
    }
}
