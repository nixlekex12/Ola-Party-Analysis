package com.facebook.internal;

import com.facebook.LoggingBehavior;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b0 {

    @NotNull
    public static final c i = null;
    private static final String j = null;

    @NotNull
    private static final AtomicLong k = null;

    @NotNull
    private final String a;

    @NotNull
    private final e b;

    @NotNull
    private final File c;
    private boolean d;
    private boolean e;

    @NotNull
    private final ReentrantLock f;
    private final Condition g;

    @NotNull
    private final AtomicLong h;

    @Metadata
    private static final class a {

        @NotNull
        public static final a a = null;

        @NotNull
        private static final FilenameFilter b = null;

        @NotNull
        private static final FilenameFilter c = null;

        static {
            a = new a();
            b = new z();
            c = new a0();
        }

        private a() {
        }

        public static /* synthetic */ boolean a(File r0, String r1) {
            return g(r0, r1);
        }

        public static /* synthetic */ boolean b(File r0, String r1) {
            return f(r0, r1);
        }

        private static final boolean f(File r3, String r4) {
            Intrinsics.checkNotNullExpressionValue(r4, "filename");
            return !kotlin.text.h.P(r4, "buffer", false, 2, null);
        }

        private static final boolean g(File r3, String r4) {
            Intrinsics.checkNotNullExpressionValue(r4, "filename");
            return kotlin.text.h.P(r4, "buffer", false, 2, null);
        }

        public final void c(@NotNull File r4) {
            Intrinsics.checkNotNullParameter(r4, "root");
            File[] r5 = r4.listFiles(e());
            if (r5 == null) goto L7;
            int r0 = 0;
            int r1 = r5.length;
        L5:
            if (r0 >= r1) goto L9;
            File r2 = r5[r0];
            r0 = r0 + 1;
            r2.delete();
            goto L5
        L9:
            return;
        }

        @NotNull
        public final FilenameFilter d() {
            return b;
        }

        @NotNull
        public final FilenameFilter e() {
            return c;
        }

        @NotNull
        public final File h(@Nullable File r3) {
            return new File(r3, Intrinsics.o("buffer", Long.valueOf(b0.b().incrementAndGet())));
        }
    }

    @Metadata
    private static final class b extends OutputStream {

        @NotNull
        private final OutputStream a;

        @NotNull
        private final g b;

        public b(@NotNull OutputStream r2, @NotNull g r3) {
            Intrinsics.checkNotNullParameter(r2, "innerStream");
            Intrinsics.checkNotNullParameter(r3, "callback");
            this.a = r2;
            this.b = r3;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();     // Catch: Throwable -> L5
            this.b.onClose();
            return;
        L5:
            th = move-exception;
            this.b.onClose();
            throw th;
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int r2) throws IOException {
            this.a.write(r2);
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] r2) throws IOException {
            Intrinsics.checkNotNullParameter(r2, "buffer");
            this.a.write(r2);
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] r2, int r3, int r4) throws IOException {
            Intrinsics.checkNotNullParameter(r2, "buffer");
            this.a.write(r2, r3, r4);
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        public final String a() {
            return b0.d();
        }
    }

    @Metadata
    private static final class d extends InputStream {

        @NotNull
        private final InputStream a;

        @NotNull
        private final OutputStream b;

        public d(@NotNull InputStream r2, @NotNull OutputStream r3) {
            Intrinsics.checkNotNullParameter(r2, "input");
            Intrinsics.checkNotNullParameter(r3, "output");
            this.a = r2;
            this.b = r3;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.a.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.close();     // Catch: Throwable -> L5
            this.b.close();
            return;
        L5:
            th = move-exception;
            this.b.close();
            throw th;
        }

        @Override // java.io.InputStream
        public void mark(int r1) {
            throw new UnsupportedOperationException();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return false;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            int r0 = this.a.read();
            if (r0 < 0) goto L5;
            this.b.write(r0);
        L5:
            return r0;
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] r4) throws IOException {
            Intrinsics.checkNotNullParameter(r4, "buffer");
            int r0 = this.a.read(r4);
            if (r0 <= 0) goto L5;
            this.b.write(r4, 0, r0);
        L5:
            return r0;
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] r2, int r3, int r4) throws IOException {
            Intrinsics.checkNotNullParameter(r2, "buffer");
            int r5 = this.a.read(r2, r3, r4);
            if (r5 <= 0) goto L5;
            this.b.write(r2, r3, r5);
        L5:
            return r5;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            monitor-enter(this);
        L5:
            th = move-exception;
            throw th;
        L4:
            throw new UnsupportedOperationException();     // Catch: Throwable -> L5
        }

        @Override // java.io.InputStream
        public long skip(long r10) throws IOException {
            byte[] r1 = new byte[Segment.SHARE_MINIMUM];
            long r2 = 0;
        L4:
            if (r2 >= r10) goto L9;
            int r4 = read(r1, 0, (int) Math.min(r10 - r2, Segment.SHARE_MINIMUM));
            if (r4 < 0) goto L7;
            r2 = r2 + ((long) r4);
            goto L4
        L7:
            return r2;
        L9:
            return r2;
        }
    }

    @Metadata
    public static final class e {
        private int a;
        private int b;

        public e() {
            this.a = 1048576;
            this.b = Segment.SHARE_MINIMUM;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }
    }

    @Metadata
    private static final class f implements Comparable<f> {

        @NotNull
        public static final a c = null;

        @NotNull
        private final File a;
        private final long b;

        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            c = new a(null);
        }

        public f(@NotNull File r3) {
            Intrinsics.checkNotNullParameter(r3, "file");
            this.a = r3;
            this.b = r3.lastModified();
        }

        public int a(@NotNull f r6) {
            Intrinsics.checkNotNullParameter(r6, "another");
            long r0 = this.b;
            long r2 = r6.b;
            if (r0 >= r2) goto L6;
            return -1;
        L6:
            if (r0 <= r2) goto L9;
            return 1;
        L9:
            return this.a.compareTo(r6.a);
        }

        @NotNull
        public final File b() {
            return this.a;
        }

        public final long c() {
            return this.b;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(f r1) {
            return a(r1);
        }

        public boolean equals(@Nullable Object r2) {
            if ((r2 instanceof f) == true) goto L5;
        L7:
            return false;
        L5:
            if (a((f) r2) != 0) goto L7;
            return true;
        }

        public int hashCode() {
            return ((1073 + this.a.hashCode()) * 37) + ((int) (this.b % ((long) Integer.MAX_VALUE)));
        }
    }

    @Metadata
    private interface g {
        void onClose();
    }

    @Metadata
    private static final class h {

        @NotNull
        public static final h a = null;

        static {
            a = new h();
        }

        private h() {
        }

        @Nullable
        public final JSONObject a(@NotNull InputStream r9) throws IOException {
            Intrinsics.checkNotNullParameter(r9, "stream");
            if (r9.read() == 0) goto L5;
            return null;
        L5:
            int r2 = 0;
            int r3 = 0;
            int r4 = 0;
        L7:
            if (r3 >= 3) goto L13;
            int r6 = r9.read();
            if (r6 == (-1)) goto L10;
            r4 = (r4 << 8) + (r6 & 255);
            r3 = r3 + 1;
            goto L7
        L10:
            n0.a r10 = n0.e;
            LoggingBehavior r0 = LoggingBehavior.CACHE;
            String r5 = b0.i.a();
            Intrinsics.checkNotNullExpressionValue(r5, "TAG");
            r10.b(r0, r5, "readHeader: stream.read returned -1 while reading header size");
            return null;
        L13:
            byte[] r1 = new byte[r4];
        L14:
            if (r2 >= r4) goto L30;
            int r7 = r9.read(r1, r2, r4 - r2);
            if (r7 < 1) goto L17;
            r2 = r2 + r7;
            goto L14
        L17:
            n0.a r11 = n0.e;
            LoggingBehavior r8 = LoggingBehavior.CACHE;
            String r12 = b0.i.a();
            Intrinsics.checkNotNullExpressionValue(r12, "TAG");
            r11.b(r8, r12, "readHeader: stream.read stopped at " + Integer.valueOf(r2) + " when expected " + r4);
            return null;
        L30:
            Object r13 = new JSONTokener(new String(r1, kotlin.text.b.b)).nextValue();     // Catch: JSONException -> L27
            if ((r13 instanceof JSONObject) == true) goto L26;
            n0.a r14 = n0.e;     // Catch: JSONException -> L27
            LoggingBehavior r15 = LoggingBehavior.CACHE;     // Catch: JSONException -> L27
            String r16 = b0.i.a();     // Catch: JSONException -> L27
            Intrinsics.checkNotNullExpressionValue(r16, "TAG");     // Catch: JSONException -> L27
            r14.b(r15, r16, Intrinsics.o("readHeader: expected JSONObject, got ", r13.getClass().getCanonicalName()));     // Catch: JSONException -> L27
            return null;
        L26:
            return (JSONObject) r13;
        L27:
            e = move-exception;
            throw new IOException(e.getMessage());
        }

        public final void b(@NotNull OutputStream r3, @NotNull JSONObject r4) throws IOException {
            Intrinsics.checkNotNullParameter(r3, "stream");
            Intrinsics.checkNotNullParameter(r4, "header");
            String r5 = r4.toString();
            Intrinsics.checkNotNullExpressionValue(r5, "header.toString()");
            byte[] r6 = r5.getBytes(kotlin.text.b.b);
            Intrinsics.checkNotNullExpressionValue(r6, "(this as java.lang.String).getBytes(charset)");
            r3.write(0);
            r3.write((r6.length >> 16) & 255);
            r3.write((r6.length >> 8) & 255);
            r3.write((r6.length >> 0) & 255);
            r3.write(r6);
        }
    }

    @Metadata
    public static final class i implements g {
        final /* synthetic */ long a;
        final /* synthetic */ b0 b;
        final /* synthetic */ File c;
        final /* synthetic */ String d;

        i(long r1, b0 r3, File r4, String r5) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.facebook.internal.b0.g
        public void onClose() {
            if (this.a >= b0.c(this.b).get()) goto L5;
            this.c.delete();
            return;
        L5:
            b0.e(this.b, this.d, this.c);
        }
    }

    static {
        i = new c(null);
        j = b0.class.getSimpleName();
        k = new AtomicLong();
    }

    public b0(@NotNull String r3, @NotNull e r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r4, "limits");
        this.a = r3;
        this.b = r4;
        File r5 = new File(com.facebook.w.q(), r3);
        this.c = r5;
        ReentrantLock r6 = new ReentrantLock();
        this.f = r6;
        this.g = r6.newCondition();
        this.h = new AtomicLong(0);
        if (r5.mkdirs() == false) goto L5;
    L6:
        a.a.c(r5);
        return;
    L5:
        if (r5.isDirectory() == true) goto L6;
    }

    public static /* synthetic */ void a(b0 r0) {
        l(r0);
    }

    public static final /* synthetic */ AtomicLong b() {
        return k;
    }

    public static final /* synthetic */ AtomicLong c(b0 r0) {
        return r0.h;
    }

    public static final /* synthetic */ String d() {
        return j;
    }

    public static final /* synthetic */ void e(b0 r0, String r1, File r2) {
        r0.m(r1, r2);
    }

    public static /* synthetic */ InputStream g(b0 r0, String r1, String r2, int r3, Object r4) throws IOException {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.f(r1, r2);
    }

    public static /* synthetic */ OutputStream j(b0 r0, String r1, String r2, int r3, Object r4) throws IOException {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return r0.i(r1, r2);
    }

    private final void k() {
        ReentrantLock r0 = this.f;
        r0.lock();
    L9:
        th = move-exception;
        r0.unlock();
        throw th;
    L4:
        if (this.d == true) goto L6;
        this.d = true;     // Catch: Throwable -> L9
        com.facebook.w.u().execute(new y(this));     // Catch: Throwable -> L9
    L6:
        Unit r1 = Unit.a;     // Catch: Throwable -> L9
        r0.unlock();
    }

    private static final void l(b0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n();
    }

    private final void m(String r3, File r4) {
        if (r4.renameTo(new File(this.c, z0.o0(r3))) == true) goto L5;
        r4.delete();
    L5:
        k();
    }

    private final void n() {
        ReentrantLock r2 = this.f;
        r2.lock();
        this.d = false;     // Catch: Throwable -> L34
        this.e = true;     // Catch: Throwable -> L34
        Unit r4 = Unit.a;     // Catch: Throwable -> L34
        r2.unlock();
        n0.a r3 = n0.e;     // Catch: Throwable -> L26
        LoggingBehavior r5 = LoggingBehavior.CACHE;     // Catch: Throwable -> L26
        String r6 = j;     // Catch: Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Throwable -> L26
        r3.b(r5, r6, "trim started");     // Catch: Throwable -> L26
        PriorityQueue r7 = new PriorityQueue();     // Catch: Throwable -> L26
        File[] r8 = this.c.listFiles(a.a.d());     // Catch: Throwable -> L26
        long r9 = 0;
        if (r8 == null) goto L10;
        int r10 = r8.length;     // Catch: Throwable -> L26
        long r11 = 0;
        int r12 = 0;
    L8:
        if (r12 >= r10) goto L11;
        File r13 = r8[r12];     // Catch: Throwable -> L26
        r12 = r12 + 1;     // Catch: Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r13, "file");     // Catch: Throwable -> L26
        f r14 = new f(r13);     // Catch: Throwable -> L26
        r7.add(r14);     // Catch: Throwable -> L26
        n0.a r15 = n0.e;     // Catch: Throwable -> L26
        LoggingBehavior r16 = LoggingBehavior.CACHE;     // Catch: Throwable -> L26
        String r17 = j;     // Catch: Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r17, "TAG");     // Catch: Throwable -> L26
        StringBuilder r18 = new StringBuilder();     // Catch: Throwable -> L26
        r18.append("  trim considering time=");     // Catch: Throwable -> L26
        r18.append(Long.valueOf(r14.c()));     // Catch: Throwable -> L26
        r18.append(" name=");     // Catch: Throwable -> L26
        r18.append(r14.b().getName());     // Catch: Throwable -> L26
        r15.b(r16, r17, r18.toString());     // Catch: Throwable -> L26
        r9 = r9 + r13.length();     // Catch: Throwable -> L26
        r11 = r11 + 1;     // Catch: Throwable -> L26
        r8 = r8;
    L11:
        if (r9 > this.b.a()) goto L24;
        if (r11 > this.b.b()) goto L24;
        ReentrantLock r19 = this.f;
        r19.lock();
        this.e = false;     // Catch: Throwable -> L21
        this.g.signalAll();     // Catch: Throwable -> L21
        Unit r0 = Unit.a;     // Catch: Throwable -> L21
        r19.unlock();
        return;
    L21:
        th = move-exception;
        r19.unlock();
        throw th;
    L24:
        File r20 = ((f) r7.remove()).b();     // Catch: Throwable -> L26
        n0.a r21 = n0.e;     // Catch: Throwable -> L26
        LoggingBehavior r22 = LoggingBehavior.CACHE;     // Catch: Throwable -> L26
        String r110 = j;     // Catch: Throwable -> L26
        Intrinsics.checkNotNullExpressionValue(r110, "TAG");     // Catch: Throwable -> L26
        r21.b(r22, r110, Intrinsics.o("  trim removing ", r20.getName()));     // Catch: Throwable -> L26
        r9 = r9 - r20.length();     // Catch: Throwable -> L26
        r11 = r11 - 1;     // Catch: Throwable -> L26
        r20.delete();     // Catch: Throwable -> L26
        goto L11
    L10:
        r11 = 0;
    L26:
        th = move-exception;
        ReentrantLock r23 = this.f;
        r23.lock();
        this.e = false;     // Catch: Throwable -> L31
        this.g.signalAll();     // Catch: Throwable -> L31
        Unit r24 = Unit.a;     // Catch: Throwable -> L31
        r23.unlock();
        throw th;
    L31:
        th = move-exception;
        r23.unlock();
        throw th;
    L34:
        th = move-exception;
        r2.unlock();
        throw th;
    }

    @JvmOverloads
    @Nullable
    public final InputStream f(@NotNull String r8, @Nullable String r9) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "key");
        File r1 = new File(this.c, z0.o0(r8));
        BufferedInputStream r4 = new BufferedInputStream(new FileInputStream(r1), Segment.SIZE);
        JSONObject r3 = h.a.a(r4);     // Catch: Throwable -> L21
        if (r3 != null) goto L10;
        r4.close();
        return null;
    L10:
        if (Intrinsics.c(r3.optString("key"), r8) == true) goto L13;
        r4.close();
        return null;
    L13:
        String r10 = r3.optString(RemoteMessageConst.Notification.TAG, null);     // Catch: Throwable -> L21
        if (r9 == null) goto L16;
    L19:
        long r11 = new Date().getTime();     // Catch: Throwable -> L21
        n0.a r0 = n0.e;     // Catch: Throwable -> L21
        LoggingBehavior r2 = LoggingBehavior.CACHE;     // Catch: Throwable -> L21
        String r5 = j;     // Catch: Throwable -> L21
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");     // Catch: Throwable -> L21
        r0.b(r2, r5, "Setting lastModified to " + Long.valueOf(r11) + " for " + r1.getName());     // Catch: Throwable -> L21
        r1.setLastModified(r11);     // Catch: Throwable -> L21
        return r4;
    L16:
        if (Intrinsics.c(r9, r10) == true) goto L19;
        r4.close();
        return null;
    L21:
        th = move-exception;
        r4.close();
        throw th;
    L24:
        return null;
    }

    @NotNull
    public final InputStream h(@NotNull String r3, @NotNull InputStream r4) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "input");
        return new d(r4, j(this, r3, null, 2, null));
    }

    @JvmOverloads
    @NotNull
    public final OutputStream i(@NotNull String r12, @Nullable String r13) throws IOException {
        Intrinsics.checkNotNullParameter(r12, "key");
        File r8 = a.a.h(this.c);
        r8.delete();
        if (r8.createNewFile() == false) goto L23;
        FileOutputStream r3 = new FileOutputStream(r8);     // Catch: FileNotFoundException -> L19
        BufferedOutputStream r4 = new BufferedOutputStream(new b(r3, new i(System.currentTimeMillis(), this, r8, r12)), Segment.SIZE);
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L12 JSONException -> L14
        r5.put("key", r12);     // Catch: Throwable -> L12 JSONException -> L14
        if (z0.e0(r13) == true) goto L10;
        r5.put(RemoteMessageConst.Notification.TAG, r13);     // Catch: Throwable -> L12 JSONException -> L14
    L10:
        h.a.b(r4, r5);     // Catch: Throwable -> L12 JSONException -> L14
        return r4;
    L14:
        e = move-exception;
        n0.a r14 = n0.e;     // Catch: Throwable -> L12
        LoggingBehavior r1 = LoggingBehavior.CACHE;     // Catch: Throwable -> L12
        String r6 = j;     // Catch: Throwable -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Throwable -> L12
        r14.a(r1, 5, r6, Intrinsics.o("Error creating JSON header for cache file: ", e));     // Catch: Throwable -> L12
        throw new IOException(e.getMessage());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        r4.close();
        throw th;
    L19:
        e = move-exception;
        n0.a r15 = n0.e;
        LoggingBehavior r2 = LoggingBehavior.CACHE;
        String r7 = j;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r15.a(r2, 5, r7, Intrinsics.o("Error creating buffer output stream: ", e));
        throw new IOException(e.getMessage());
    L23:
        throw new IOException(Intrinsics.o("Could not create file at ", r8.getAbsolutePath()));
    }

    @NotNull
    public String toString() {
        return "{FileLruCache: tag:" + this.a + " file:" + this.c.getName() + '}';
    }
}
