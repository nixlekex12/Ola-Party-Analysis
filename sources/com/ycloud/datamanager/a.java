package com.ycloud.datamanager;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.SparseArray;
import com.ycloud.mediarecord.audio.AudioRecordWrapper;
import com.ycloud.mediarecord.utils.MediaUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static a v;
    private static final byte[] w = null;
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
    private b o;
    private b p;
    private b q;
    private b r;
    private AtomicBoolean s;
    private MediaFormat t;
    private LinkedList<b> u;

    /* JADX INFO: renamed from: com.ycloud.datamanager.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0708a {
    }

    private class b {
        int a;
        int b;
        int c;
        int d;
        long e;
        long f;
        SparseArray<c> g;
        final /* synthetic */ a h;

        private b(a r1) {
            this.h = r1;
        }

        /* synthetic */ b(a r1, C0708a r2) {
            this(r1);
        }
    }

    static {
        w = new byte[1];
    }

    private a() {
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.s = new AtomicBoolean(false);
        this.t = null;
        this.u = null;
        this.u = new LinkedList();
    }

    private int e(b r8, long r9) {
        if (r8 != null) goto L5;
    L27:
        return -1;
    L5:
        if (r8.g == null) goto L27;
        int r1 = 0;
        int r2 = r8.b;
    L8:
        if (r1 > r2) goto L19;
        int r3 = ((r2 - r1) / 2) + r1;
        long r4 = r8.g.get(r3).e;
        if (r4 == r9) goto L11;
        if (r4 > r9) goto L14;
        if (r4 >= r9) goto L8;
        r1 = r3 + 1;
        goto L8
    L14:
        r2 = r3 - 1;
        goto L8
    L11:
        return r3;
    L19:
        if (r8.g.get(r1) == null) goto L27;
        if (r8.g.get(r2) == null) goto L27;
        if (Math.abs(r8.g.get(r1).e - r9) > Math.abs(r8.g.get(r2).e - r9)) goto L26;
        return r1;
    L26:
        return r2;
    }

    private b f(long r6) {
        Iterator<b> r0 = this.u.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        b r1 = r0.next();
        if (r6 < r1.e) goto L4;
        if (r6 > r1.f) goto L4;
        return r1;
    L10:
        return null;
    }

    public static a n() {
        if (v != null) goto L15;
        byte[] r0 = w;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (v != null) goto L9;
        v = new a();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return v;
    }

    private c o(int r9) {
        if (this.q != null) goto L10;
        Iterator<b> r0 = this.u.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        b r1 = r0.next();
        if (r1.d != this.d) goto L6;
        this.q = r1;
    L10:
        b r2 = this.q;
        if (r2 != null) goto L14;
        return null;
    L14:
        if (r9 >= 0) goto L16;
    L32:
        StringBuilder r3 = new StringBuilder();
        r3.append(" end of Audio segment [");
        r3.append(this.d);
        r3.append("] index ");
        r3.append(r9);
        r3.append(" start index ");
        r3.append(0);
        r3.append(" end index ");
        int r10 = this.q.b;
    L28:
        r3.append(r10);
        com.ycloud.toolbox.log.c.v("AudioDataManager", r3.toString());
        return null;
    L16:
        if (r9 > r2.b) goto L32;
        SparseArray<c> r4 = r2.g;
        if (r4 == null) goto L32;
        int r5 = this.n;
        if (r5 == (-1)) goto L31;
        int r7 = this.m;
        if (r7 == (-1)) goto L31;
        if (this.d != r5) goto L31;
        if (r9 < r7) goto L31;
        r3 = new StringBuilder();
        r3.append(" end of Audio segment [");
        r3.append(this.d);
        r3.append("] index ");
        r3.append(r9);
        r3.append(" mAudioSegmentIndexToDelete ");
        r3.append(this.n);
        r3.append(" mAudioIndexToDelete ");
        r10 = this.m;
    L31:
        return r4.get(r9);
    }

    private c p(int r5) {
        if (this.r != null) goto L10;
        Iterator<b> r0 = this.u.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        b r1 = r0.next();
        if (r1.d != this.e) goto L6;
        this.r = r1;
    L10:
        b r2 = this.r;
        if (r2 != null) goto L13;
        return null;
    L13:
        if (r5 >= 0) goto L15;
    L21:
        com.ycloud.toolbox.log.c.v("AudioDataManager", " end of Audio segment [" + this.e + "] index " + r5 + " start index 0 end index " + this.r.b);
        return null;
    L15:
        if (r5 > r2.b) goto L21;
        SparseArray<c> r3 = r2.g;
        if (r3 == null) goto L21;
        return r3.get(r5);
    }

    public boolean a() {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "Should init first !");
        return false;
    L6:
        int r0 = this.g + 1;
        this.g = r0;
        if (r0 <= this.q.b) goto L23;
        b r1 = null;
    L9:
        int r4 = this.d;
        if (r4 >= this.j) goto L19;
        this.d = r4 + 1;
        Iterator<b> r5 = this.u.iterator();
    L13:
        if (r5.hasNext() == false) goto L17;
        b r6 = r5.next();
        if (r6.d != this.d) goto L13;
        r1 = r6;
    L17:
        if (r1 == null) goto L9;
    L19:
        if (r1 != null) goto L22;
        com.ycloud.toolbox.log.c.l("AudioDataManager", "end of Audio,mCurReadSegIndex " + this.d + " mReadIndex " + this.g);
        return false;
    L22:
        this.q = r1;
        this.g = 0;
        com.ycloud.toolbox.log.c.l("AudioDataManager", "new Read segment index " + this.d + " mReadIndex " + this.g);
    L23:
        return true;
    }

    public boolean b() {
        int r0 = this.h + 1;
        this.h = r0;
        if (r0 <= this.r.b) goto L19;
        b r1 = null;
    L5:
        int r2 = this.e;
        if (r2 >= this.j) goto L15;
        this.e = r2 + 1;
        Iterator<b> r3 = this.u.iterator();
    L9:
        if (r3.hasNext() == false) goto L13;
        b r4 = r3.next();
        if (r4.d != this.e) goto L9;
        r1 = r4;
    L13:
        if (r1 == null) goto L5;
    L15:
        if (r1 != null) goto L18;
        com.ycloud.toolbox.log.c.l("AudioDataManager", "end of Audio,mCurReadSegIndexForExport " + this.e + " mReadIndexForExport " + this.h);
        return false;
    L18:
        this.r = r1;
        this.h = 0;
        com.ycloud.toolbox.log.c.l("AudioDataManager", "new Read segment index " + this.e + " mReadIndexForExport " + this.h);
    L19:
        return true;
    }

    public long c() {
        b r0 = this.u.peekFirst();
        b r1 = this.u.peekLast();
        if (r0 == null) goto L6;
        if (r1 == null) goto L6;
        return r1.f - r0.e;
    L6:
        return 0;
    }

    @TargetApi(18)
    public int d(String r15) {
        if (this.u.size() > 0) goto L5;
    L49:
        String r16 = "No Audio Data in Memory !";
    L9:
        com.ycloud.toolbox.log.c.e("AudioDataManager", r16);
        return -1;
    L5:
        if (this.k <= 0) goto L49;
        if (r15 != null) goto L52;
        r16 = "path == null !";
        goto L9
    L52:
        long r4 = System.currentTimeMillis();     // Catch: IOException -> L43
        MediaMuxer r8 = new MediaMuxer(r15, 0);     // Catch: IOException -> L43
        MediaFormat r17 = this.t;     // Catch: IOException -> L43
        if (r17 != null) goto L16;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "audioFormat == null ! ");     // Catch: IOException -> L43
        return -1;
    L16:
        int r18 = r8.addTrack(r17);     // Catch: IOException -> L43
        MediaCodec.BufferInfo r9 = new MediaCodec.BufferInfo();     // Catch: IOException -> L43
        r8.start();     // Catch: IllegalStateException -> L19 IOException -> L43
    L21:
        u(0, 0);     // Catch: IOException -> L43
        int r6 = 0;
    L53:
        c r7 = r();     // Catch: IOException -> L41
        if (r7 == null) goto L55;
        r7.a.rewind();     // Catch: IOException -> L41
        ByteBuffer r10 = ByteBuffer.allocate(r7.c);     // Catch: IOException -> L41
        r10.clear();     // Catch: IOException -> L41
        r10.put(r7.a.array(), r7.b, r7.c);     // Catch: IOException -> L41
        r10.rewind();     // Catch: IOException -> L41
        r7.a.rewind();     // Catch: IOException -> L41
        r9.flags = r7.d;     // Catch: IOException -> L41
        r9.offset = r7.b;     // Catch: IOException -> L41
        r9.presentationTimeUs = r7.e;     // Catch: IOException -> L41
        r9.size = r7.c;     // Catch: IOException -> L41
        r8.writeSampleData(r18, r10, r9);     // Catch: IllegalArgumentException -> L28 IllegalStateException -> L31 IOException -> L41
    L33:
        b();     // Catch: IOException -> L41
        r6 = r6 + 1;
        goto L53
    L28:
        e = move-exception;
        String r11 = "IllegalArgumentException " + e.toString() + " " + e.getMessage();     // Catch: IOException -> L41
    L30:
        com.ycloud.toolbox.log.c.e("AudioDataManager", r11);     // Catch: IOException -> L41
    L31:
        e = move-exception;
        r11 = "IllegalStateException " + e.toString() + " " + e.getMessage();     // Catch: IOException -> L41
        goto L30
    L55:
        r8.stop();     // Catch: IllegalStateException -> L37 IOException -> L41
        r8.release();     // Catch: IllegalStateException -> L37 IOException -> L41
    L39:
        com.ycloud.toolbox.log.c.l("AudioDataManager", "exportAudioToMp4 cost " + (System.currentTimeMillis() - r4));     // Catch: IOException -> L41
    L46:
        if (r6 <= 0) goto L48;
        return 0;
    L48:
        return -1;
    L37:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "muxer.stop exception :" + e.getMessage());     // Catch: IOException -> L41
    L41:
        e = e;
    L45:
        com.ycloud.toolbox.log.c.e("AudioDataManager", "IOException : " + e.getMessage());
        goto L46
    L19:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "muxer.start exception : " + e.getMessage());     // Catch: IOException -> L43
    L43:
        e = e;
        r6 = 0;
        goto L45
    }

    public MediaFormat g() {
        return this.t;
    }

    public long h() {
        return -1;
    }

    public long i() {
        return this.k;
    }

    public int j() {
        c r0 = o(this.g);
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.d;
    }

    public int k() {
        c r0 = p(this.h);
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.d;
    }

    public long l() {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "Should init first !");
        return 0;
    L6:
        int r0 = this.g;
        if (r0 == 0) goto L9;
    L11:
        c r1 = o(r0);
        if (r1 != null) goto L16;
        return -1;
    L16:
        return r1.e;
    L9:
        if (this.d != 0) goto L11;
        return 0;
    }

    public long m() {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "Should init first !");
        return 0;
    L6:
        int r0 = this.h;
        if (r0 == 0) goto L9;
    L11:
        c r1 = p(r0);
        if (r1 != null) goto L16;
        return -1;
    L16:
        return r1.e;
    L9:
        if (this.e != 0) goto L11;
        return 0;
    }

    public c q() {
        if (this.s.get() == true) goto L7;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "Should init first !");
        return null;
    L7:
        return o(this.g);
    }

    public c r() {
        return p(this.h);
    }

    public void s() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.f = 0;
        this.g = 0;
        this.i = 0;
        this.o = null;
        this.p = null;
        this.q = null;
        this.t = null;
        this.r = null;
        this.u.clear();
        this.s.set(false);
        com.ycloud.toolbox.log.c.l("AudioDataManager", "reset.");
    }

    public void t(long r6, int r8) {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "Should init first !");
        return;
    L6:
        long r2 = this.a;
        if (r6 < r2) goto L13;
        r2 = this.b;
        if (r6 > r2) goto L13;
        r2 = r6;
    L13:
        b r0 = f(r2);
        if (r0 == null) goto L16;
        this.q = r0;
        this.d = r0.d;
        this.g = e(r0, r2);
        com.ycloud.toolbox.log.c.l("AudioDataManager", " seekto " + r6 + "segment index " + this.d + " mReadIndex " + this.g + " mStartPTS " + this.a + " mEndPTS " + this.b + " mode " + r8);
        return;
    L16:
        com.ycloud.toolbox.log.c.e("AudioDataManager", "seekTo " + r2 + " error! ");
    }

    public void u(long r6, int r8) {
        long r0 = this.a;
        if (r6 < r0) goto L9;
        r0 = this.b;
        if (r6 > r0) goto L9;
        r0 = r6;
    L9:
        b r2 = f(r0);
        if (r2 == null) goto L12;
        this.r = r2;
        this.e = r2.d;
        this.h = e(r2, r0);
        com.ycloud.toolbox.log.c.l("AudioDataManager", " seekToForExport " + r6 + "segment index for Export " + this.e + " mReadIndexForExport " + this.h + " mStartPTS " + this.a + " mEndPTS " + this.b + " mode " + r8);
        return;
    L12:
        com.ycloud.toolbox.log.c.e("AudioDataManager", "seekTo " + r0 + " error! ");
    }

    public void v() {
        b r0 = new b(this, null);
        r0.g = new SparseArray();
        r0.a = 0;
        r0.b = 0;
        r0.c = 0;
        r0.e = -1;
        r0.f = -1;
        r0.d = this.c;
        this.o = r0;
        this.f = 0;
        this.s.set(true);
        com.ycloud.toolbox.log.c.l("AudioDataManager", "Audio segment [" + this.c + "] record start.");
    }

    @TargetApi(16)
    public void w() {
        b r0 = this.o;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.f != 0) goto L9;
        this.o = null;
        com.ycloud.toolbox.log.c.l("AudioDataManager", "Audio segment [" + this.c + "] record stop with no frame write, drop it.");
        return;
    L9:
        SparseArray<c> r1 = r0.g;
        c r2 = r1.get(r0.a);
        if (r2 == null) goto L12;
        this.o.e = r2.e;
    L12:
        b r3 = this.o;
        int r5 = this.f - 1;
        r3.b = r5;
        c r4 = r1.get(r5);
        if (r4 == null) goto L15;
        this.o.f = r4.e;
        com.ycloud.toolbox.log.c.l("AudioDataManager", "mCurWriteSegment [" + this.c + "] end  pts " + r4.e);
    L15:
        this.u.add(this.o);
        if (this.t == null) goto L18;
        long r6 = c();
        this.k = r6;
        this.t.setLong("durationUs", r6);
        StringBuilder r7 = new StringBuilder();
        r7.append("Audio segment [");
        r7.append(this.c);
        r7.append("] end index ");
        r7.append(this.o.b);
        r7.append(" duration ");
        b r8 = this.o;
        r7.append(r8.f - r8.e);
        r7.append(" Total duration ");
        r7.append(this.k);
        r7.append(" frame count ");
        r7.append(this.i);
        com.ycloud.toolbox.log.c.l("AudioDataManager", r7.toString());
    L18:
        this.p = this.o;
        int r9 = this.c + 1;
        this.c = r9;
        this.o = null;
        this.j = r9;
    }

    public int x(c r12) {
        if (this.s.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "Should init first !");
        return -1;
    L6:
        b r0 = this.o;
        if (r0 != null) goto L10;
        return -1;
    L10:
        if (r12.c <= 0) goto L29;
        b r1 = this.p;
        if (r1 == null) goto L16;
        long r5 = r1.f;
        if (r5 == (-1)) goto L16;
        r12.e += r5 + ((long) AudioRecordWrapper.US_PER_FRAME);
    L16:
        SparseArray<c> r2 = r0.g;
        if (r2 == null) goto L20;
        r2.put(this.f, r12);
        this.i++;
    L20:
        if (this.a != 0) goto L22;
        this.a = r12.e;
    L22:
        long r3 = r12.e;
        this.b = r3;
        b r6 = this.o;
        if (r6.e != (-1)) goto L25;
        r6.e = r3;
        com.ycloud.toolbox.log.c.l("AudioDataManager", "mCurWriteSegment.mStartPts " + r12.e);
    L25:
        b r4 = this.o;
        r4.f = r12.e;
        int r13 = this.f;
        r4.b = r13;
        this.f = r13 + 1;
        this.k = this.b - this.a;
        b r14 = this.u.peekFirst();
        if (r14 == null) goto L29;
        this.k = this.b - r14.e;
    L29:
        return this.f - 1;
    }

    @TargetApi(16)
    public void y(MediaFormat r3) {
        if (r3 != null) goto L6;
        com.ycloud.toolbox.log.c.e("AudioDataManager", "writeMediaFormat error ! format == null");
        return;
    L6:
        if (this.t != null) goto L9;
        this.t = MediaUtils.createAacFormat(r3.getInteger("sample-rate"), r3.getInteger("channel-count"));
        return;
    }
}
