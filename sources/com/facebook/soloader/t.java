package com.facebook.soloader;

import android.content.Context;
import android.os.Parcel;
import android.os.StrictMode;
import android.util.Log;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SyncFailedException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t extends com.facebook.soloader.e {
    protected final Context d;

    @Nullable
    protected String e;

    @Nullable
    protected k f;

    @Nullable
    private String[] g;
    private final Map<String, Object> h;

    class a implements Runnable {
        final /* synthetic */ File a;
        final /* synthetic */ byte[] b;
        final /* synthetic */ c c;
        final /* synthetic */ File d;
        final /* synthetic */ k f;
        final /* synthetic */ Boolean g;
        final /* synthetic */ t h;

        a(t r1, File r2, byte[] r3, c r4, File r5, k r6, Boolean r7) {
            this.h = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // java.lang.Runnable
        public void run() {
            RandomAccessFile r1 = new RandomAccessFile(this.a, "rw");     // Catch: Throwable -> L22
            r1.write(this.b);     // Catch: Throwable -> L16
            r1.setLength(r1.getFilePointer());     // Catch: Throwable -> L16
            r1.close();     // Catch: Throwable -> L22
            RandomAccessFile r2 = new RandomAccessFile(new File(this.h.a, "dso_manifest"), "rw");     // Catch: Throwable -> L22
            this.c.b(r2);     // Catch: Throwable -> L10
            r2.close();     // Catch: Throwable -> L22
            q.f(this.h.a);     // Catch: Throwable -> L22
            t.h(this.d, (byte) 1);     // Catch: Throwable -> L22
            this.f.close();     // Catch: IOException -> L25
            return;
        L10:
            th = move-exception;
            r2.close();     // Catch: Throwable -> L13
        L15:
            throw th;     // Catch: Throwable -> L22
        L13:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L22
            goto L15
        L16:
            th = move-exception;
            r1.close();     // Catch: Throwable -> L19
        L21:
            throw th;     // Catch: Throwable -> L22
        L19:
            th = move-exception;
            th.addSuppressed(th);     // Catch: Throwable -> L22
        L22:
            th = move-exception;
            this.f.close();     // Catch: IOException -> L25
            throw th;     // Catch: IOException -> L25
        L25:
            e = move-exception;
            if (this.g.booleanValue() == false) goto L30;
            return;
        L30:
            throw new RuntimeException(e);
        }
    }

    public static class b {
        public final String a;
        public final String b;

        public b(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public static final class c {
        public final b[] a;

        public c(b[] r1) {
            this.a = r1;
        }

        static final c a(DataInput r6) throws IOException {
            if (r6.readByte() != 1) goto L14;
            int r0 = r6.readInt();
            if (r0 < 0) goto L12;
            b[] r1 = new b[r0];
            int r2 = 0;
        L7:
            if (r2 >= r0) goto L10;
            r1[r2] = new b(r6.readUTF(), r6.readUTF());
            r2 = r2 + 1;
            goto L7
        L10:
            return new c(r1);
        L12:
            throw new RuntimeException("illegal number of shared libraries");
        L14:
            throw new RuntimeException("wrong dso manifest version");
        }

        public final void b(DataOutput r4) throws IOException {
            r4.writeByte(1);
            r4.writeInt(this.a.length);
            int r0 = 0;
        L3:
            b[] r1 = this.a;
            if (r0 >= r1.length) goto L6;
            r4.writeUTF(r1[r0].a);
            r4.writeUTF(this.a[r0].b);
            r0 = r0 + 1;
            goto L3
        }
    }

    protected interface d extends Closeable {
        b A();

        int available() throws IOException;

        String getFileName();

        void r(DataOutput r1, byte[] r2) throws IOException;
    }

    protected static abstract class e implements Closeable {
        protected e() {
        }

        public abstract boolean a();

        @Nullable
        public abstract d b() throws IOException;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    public static class f implements d {
        private final b a;
        private final InputStream b;

        public f(b r1, InputStream r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.facebook.soloader.t.d
        public b A() {
            return this.a;
        }

        @Override // com.facebook.soloader.t.d
        public int available() throws IOException {
            return this.b.available();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.b.close();
        }

        @Override // com.facebook.soloader.t.d
        public String getFileName() {
            return this.a.a;
        }

        @Override // com.facebook.soloader.t.d
        public void r(DataOutput r3, byte[] r4) throws IOException {
            q.a(r3, this.b, Integer.MAX_VALUE, r4);
        }
    }

    protected static abstract class g implements Closeable {
        protected g() {
        }

        public abstract c a() throws IOException;

        public abstract e b() throws IOException;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    protected t(Context r2, String r3) {
        super(r(r2, r3), 1);
        this.h = new HashMap();
        this.d = r2;
    }

    static /* synthetic */ void h(File r0, byte r1) throws IOException {
        x(r0, r1);
    }

    private Runnable i(k r10, byte[] r11, File r12, File r13, c r14, Boolean r15) {
        return new a(this, r13, r11, r14, r12, r10, r15);
    }

    private void j(b[] r9) throws IOException {
        String[] r0 = this.a.list();
        if (r0 == null) goto L31;
        int r2 = 0;
    L6:
        if (r2 >= r0.length) goto L29;
        String r3 = r0[r2];
        if (r3.equals("dso_state") == true) goto L28;
        if (r3.equals("dso_lock") == true) goto L28;
        if (r3.equals("dso_instance_lock") == true) goto L28;
        if (r3.equals("dso_deps") == true) goto L28;
        if (r3.equals("dso_manifest") == true) goto L28;
        boolean r4 = false;
        int r5 = 0;
    L19:
        if (r4 == true) goto L26;
        if (r5 >= r9.length) goto L26;
        if (r9[r5].a.equals(q(r3)) == false) goto L25;
        r4 = true;
    L25:
        r5 = r5 + 1;
    L26:
        if (r4 == true) goto L28;
        q.c(new File(this.a, r3));
    L28:
        r2 = r2 + 1;
        goto L6
    L29:
        return;
    L31:
        throw new IOException("unable to list directory " + this.a);
    }

    private void l(d r7, byte[] r8) throws IOException {
        Log.i("fb-UnpackingSoSource", "extracting DSO " + r7.A().a);
    L12:
        th = move-exception;
        if (this.a.setWritable(false) == true) goto L16;
        Log.w("fb-UnpackingSoSource", "error removing " + this.a.getCanonicalPath() + " write permission");
    L16:
        throw th;
    L4:
        if (this.a.setWritable(true) == false) goto L11;
        m(r7, r8);     // Catch: Throwable -> L12
        if (this.a.setWritable(false) == true) goto L18;
        Log.w("fb-UnpackingSoSource", "error removing " + this.a.getCanonicalPath() + " write permission");
        return;
    L18:
        return;
    L11:
        throw new IOException("cannot make directory writable for us: " + this.a);     // Catch: Throwable -> L12
    }

    private void m(d r12, byte[] r13) throws IOException {
        File r4 = new File(this.a, r12.getFileName());
        RandomAccessFile r6 = null;
    L24:
        th = move-exception;
        if (r4.setWritable(false) == true) goto L32;
        Log.w("fb-UnpackingSoSource", "error removing " + r4 + " write permission");
    L32:
        if (r6 == null) goto L34;
        r6.close();
    L34:
        throw th;
    L26:
        e = move-exception;
        q.c(r4);     // Catch: Throwable -> L24
        throw e;     // Catch: Throwable -> L24
    L4:
        if (r4.exists() == true) goto L6;
    L37:
        RandomAccessFile r7 = new RandomAccessFile(r4, "rw");     // Catch: IOException -> L10 Throwable -> L24
    L9:
        r6 = r7;
        int r0 = r12.available();     // Catch: Throwable -> L24 IOException -> L26
        if (r0 <= 1) goto L15;
        q.d(r6.getFD(), r0);     // Catch: Throwable -> L24 IOException -> L26
    L15:
        r12.r(r6, r13);     // Catch: Throwable -> L24 IOException -> L26
        r6.setLength(r6.getFilePointer());     // Catch: Throwable -> L24 IOException -> L26
        if (r4.setExecutable(true, false) == false) goto L23;
        if (r4.setWritable(false) == true) goto L20;
        Log.w("fb-UnpackingSoSource", "error removing " + r4 + " write permission");
    L20:
        r6.close();
        return;
    L23:
        throw new IOException("cannot make file executable: " + r4);     // Catch: Throwable -> L24 IOException -> L26
    L10:
        e = move-exception;
        Log.w("fb-UnpackingSoSource", "error overwriting " + r4 + " trying to delete and start over", e);     // Catch: Throwable -> L24 IOException -> L26
        q.c(r4);     // Catch: Throwable -> L24 IOException -> L26
        r7 = new RandomAccessFile(r4, "rw");     // Catch: Throwable -> L24 IOException -> L26
        goto L9
    L6:
        if (r4.setWritable(true) == true) goto L37;
        Log.w("fb-UnpackingSoSource", "error adding write permission to: " + r4);     // Catch: Throwable -> L24 IOException -> L26
        goto L37
    }

    private Object o(String r4) {
        Map<String, Object> r0 = this.h;
        monitor-enter(r0);
        Object r1 = this.h.get(r4);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new Object();     // Catch: Throwable -> L9
        this.h.put(r4, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    public static File r(Context r2, String r3) {
        return new File(r2.getApplicationInfo().dataDir + "/" + r3);
    }

    private void v(byte r9, c r10, e r11) throws IOException {
        RandomAccessFile r1 = new RandomAccessFile(new File(this.a, "dso_manifest"), "rw");
        if (r9 == 1) goto L53;
    L10:
        c r12 = null;
    L12:
        if (r12 != null) goto L14;
        r12 = new c(new b[0]);     // Catch: Throwable -> L6
    L14:
        j(r10.a);     // Catch: Throwable -> L6
        byte[] r13 = new byte[32768];     // Catch: Throwable -> L6
    L16:
        if (r11.a() == false) goto L42;
        d r3 = r11.b();     // Catch: Throwable -> L6
        boolean r4 = true;
        int r5 = 0;
    L19:
        if (r4 == false) goto L29;
        if (r5 >= r12.a.length) goto L29;
        String r6 = r3.A().a;     // Catch: Throwable -> L35
        if (r12.a[r5].a.equals(r6) == false) goto L27;
        if (r12.a[r5].b.equals(r3.A().b) == false) goto L27;
        r4 = false;
    L27:
        r5 = r5 + 1;     // Catch: Throwable -> L35
        goto L19
    L35:
        th = move-exception;
        if (r3 != null) goto L51;
    L41:
        throw th;     // Catch: Throwable -> L6
    L51:
        r3.close();     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L46
    L48:
        throw th;
    L46:
        th = move-exception;
        th.addSuppressed(th);
    L29:
        if (new File(this.a, r3.getFileName()).exists() == true) goto L31;
        r4 = true;
    L31:
        if (r4 == false) goto L33;
        l(r3, r13);     // Catch: Throwable -> L35
    L33:
        r3.close();     // Catch: Throwable -> L6
        goto L16
    L42:
        r1.close();
        return;
    L53:
        r12 = c.a(r1);     // Catch: Throwable -> L6 Exception -> L8
    L8:
        e = move-exception;
        Log.i("fb-UnpackingSoSource", "error reading existing DSO manifest", e);     // Catch: Throwable -> L6
        goto L10
    }

    private static void x(File r3, byte r4) throws IOException {
        RandomAccessFile r0 = new RandomAccessFile(r3, "rw");     // Catch: SyncFailedException -> L13
        r0.seek(0);     // Catch: Throwable -> L7
        r0.write(r4);     // Catch: Throwable -> L7
        r0.setLength(r0.getFilePointer());     // Catch: Throwable -> L7
        r0.getFD().sync();     // Catch: Throwable -> L7
        r0.close();     // Catch: SyncFailedException -> L13
        return;
    L7:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L10
    L12:
        throw th;     // Catch: SyncFailedException -> L13
    L10:
        th = move-exception;
        th.addSuppressed(th);     // Catch: SyncFailedException -> L13
    L13:
        e = move-exception;
        Log.w("fb-UnpackingSoSource", "state file sync failed", e);
    }

    @Override // com.facebook.soloader.e, com.facebook.soloader.p
    public int a(String r3, int r4, StrictMode.ThreadPolicy r5) throws IOException {
        Object r0 = o(r3);
        monitor-enter(r0);
        int r6 = g(r3, r4, this.a, r5);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.soloader.p
    protected void b(int r11) throws IOException {
        q.n(this.a);
        boolean r0 = this.a.canWrite();
        k r3 = null;
        if (r0 == false) goto L35;
    L7:
        k r2 = p(new File(this.a, "dso_lock"), true);     // Catch: Throwable -> L25
    L23:
        th = th;
        r3 = r2;
    L26:
        if (r0 == false) goto L28;
    L30:
        if (r3 == null) goto L32;
        r3.close();
    L32:
        throw th;
    L28:
        if (this.a.setWritable(false) == true) goto L30;
        Log.w("fb-UnpackingSoSource", "error removing " + this.a.getCanonicalPath() + " write permission");
        goto L30
    L9:
        if (this.f != null) goto L12;
        this.f = p(new File(this.a, "dso_instance_lock"), false);     // Catch: Throwable -> L23
    L12:
        if (u(r2, r11, n()) == true) goto L16;
        Log.i("fb-UnpackingSoSource", "dso store is up-to-date: " + this.a);     // Catch: Throwable -> L23
        r3 = r2;
    L16:
        if (r0 == false) goto L18;
    L20:
        if (r3 == null) goto L37;
        r3.close();
        return;
    L37:
        return;
    L18:
        if (this.a.setWritable(false) == true) goto L20;
        Log.w("fb-UnpackingSoSource", "error removing " + this.a.getCanonicalPath() + " write permission");
    L25:
        th = th;
        goto L26
    L35:
        if (this.a.setWritable(true) == true) goto L7;
        Log.w("fb-UnpackingSoSource", "error adding " + this.a.getCanonicalPath() + " write permission");     // Catch: Throwable -> L25
        goto L7
    }

    protected boolean k(byte[] r1, byte[] r2) {
        return !Arrays.equals(r1, r2);
    }

    protected byte[] n() throws IOException {
        Parcel r0 = Parcel.obtain();
        g r2 = s((byte) 1);
        b[] r3 = r2.a().a;     // Catch: Throwable -> L10
        r0.writeByte((byte) 1);     // Catch: Throwable -> L10
        r0.writeInt(r3.length);     // Catch: Throwable -> L10
        int r1 = 0;
    L5:
        if (r1 >= r3.length) goto L8;
        r0.writeString(r3[r1].a);     // Catch: Throwable -> L10
        r0.writeString(r3[r1].b);     // Catch: Throwable -> L10
        r1 = r1 + 1;
        goto L5
    L8:
        r2.close();
        byte[] r4 = r0.marshall();
        r0.recycle();
        return r4;
    L10:
        th = move-exception;
        if (r2 != null) goto L19;
    L16:
        throw th;
    L19:
        r2.close();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    @Nullable
    protected k p(File r2, boolean r3) throws IOException {
        return q.j(this.a, r2, r3);
    }

    protected String q(String r1) {
        return r1;
    }

    protected abstract g s(byte r1) throws IOException;

    protected synchronized void t(String r2) throws IOException {
        monitor-enter(this);
        Object r0 = o(r2);     // Catch: Throwable -> L12
        monitor-enter(r0);     // Catch: Throwable -> L12
        this.e = r2;     // Catch: Throwable -> L9
        b(2);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    protected boolean u(k r11, int r12, byte[] r13) throws IOException {
        File r3 = new File(this.a, "dso_state");
        RandomAccessFile r0 = new RandomAccessFile(r3, "rw");
        byte r4 = r0.readByte();     // Catch: Throwable -> L6 EOFException -> L63
        if (r4 != 1) goto L12;
    L13:
        r0.close();
        File r5 = new File(this.a, "dso_deps");
        RandomAccessFile r6 = new RandomAccessFile(r5, "rw");
        int r1 = (int) r6.length();     // Catch: Throwable -> L57
        byte[] r8 = new byte[r1];     // Catch: Throwable -> L57
        if (r6.read(r8) == r1) goto L18;
        r4 = 0;
    L18:
        if (k(r8, r13) == false) goto L20;
        r4 = 0;
    L20:
        if (r4 != 0) goto L22;
    L25:
        x(r3, (byte) 0);     // Catch: Throwable -> L57
        g r2 = s(r4);     // Catch: Throwable -> L57
        c r7 = r2.a();     // Catch: Throwable -> L50
        e r9 = r2.b();     // Catch: Throwable -> L50
        v(r4, r7, r9);     // Catch: Throwable -> L43
        if (r9 == null) goto L30;
        r9.close();     // Catch: Throwable -> L50
    L30:
        r2.close();     // Catch: Throwable -> L57
        c r10 = r7;
    L32:
        r6.close();
        if (r10 != null) goto L36;
        return false;
    L36:
        if ((r12 & 4) == 0) goto L38;
        return true;
    L38:
        Runnable r14 = i(r11, r13, r3, r5, r10, Boolean.FALSE);
        if ((r12 & 1) == 0) goto L41;
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(r14, "SoSync:" + this.a.getName(), "\u200bcom.facebook.soloader.UnpackingSoSource", "com.facebook.soloader.UnpackingSoSource#refreshLocked"), "\u200bcom.facebook.soloader.UnpackingSoSource").start();
    L42:
        return true;
    L41:
        r14.run();
        goto L42
    L43:
        th = move-exception;
        if (r9 != null) goto L71;
    L49:
        throw th;     // Catch: Throwable -> L50
    L71:
        r9.close();     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L50
    L50:
        th = move-exception;
        if (r2 != null) goto L69;
    L56:
        throw th;     // Catch: Throwable -> L57
    L69:
        r2.close();     // Catch: Throwable -> L54
    L54:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L57
        goto L56
    L22:
        if ((r12 & 2) != 0) goto L25;
        r10 = null;
    L57:
        th = move-exception;
        r6.close();     // Catch: Throwable -> L60
    L62:
        throw th;
    L60:
        th = move-exception;
        th.addSuppressed(th);
        goto L62
    L6:
        th = move-exception;
        r0.close();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
    L12:
        r4 = 0;
        goto L13
    }

    public void w(String[] r1) {
        this.g = r1;
    }
}
