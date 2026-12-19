package org.chromium.net.impl;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.IOException;
import java.net.ProtocolException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.concurrent.GuardedBy;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNIAdditionalImport;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;
import org.chromium.net.f0;

/* JADX INFO: loaded from: classes10.dex */
@JNIAdditionalImport
@JNINamespace
@VisibleForTesting
public final class CronetWebSocket extends f0 {
    private final Object a;
    private final CronetUrlRequestContext b;
    private final String c;
    private final y d;
    private final List<String> e;
    private final Map<String, String> f;
    private long g;

    @GuardedBy
    private boolean h;

    @GuardedBy
    private boolean i;

    @GuardedBy
    private boolean j;

    @GuardedBy
    private g k;

    @GuardedBy
    private byte[] l;
    private int m;
    private final ArrayDeque<Object> n;
    private final long o;

    class a implements org.chromium.net.g.b {
        final /* synthetic */ CronetWebSocket a;

        /* JADX INFO: renamed from: org.chromium.net.impl.CronetWebSocket$a$a, reason: collision with other inner class name */
        class RunnableC2823a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2823a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                CronetWebSocket.e(this.a.a);
            }
        }

        a(CronetWebSocket r1) {
            this.a = r1;
        }

        @Override // org.chromium.net.g.b
        public void onFinish() {
            CronetWebSocket.d(this.a, "request context init finish, begin call create channel");
            CronetLibraryLoader.d(new RunnableC2823a(this));
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ String[] d;
        final /* synthetic */ CronetWebSocket f;

        b(CronetWebSocket r1, String r2, long r3, String r5, String[] r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
        }

        @Override // java.lang.Runnable
        public void run() {
            g r0 = new g();
            g.e(r0, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
            g.f(r0, this.a);
            g.g(r0, this.b);
            g.h(r0, this.c);
            HashMap r1 = new HashMap();
            String[] r2 = this.d;
            if (r2 != null) goto L5;
        L12:
            g.i(r0, r1);
            CronetWebSocket.f(this.f, r0);
            CronetWebSocket.g(this.f).e(this.f, r0);
            return;
        L5:
            if (r2.length <= 0) goto L12;
            if ((r2.length % 2) != 0) goto L12;
            int r3 = 0;
        L9:
            String[] r4 = this.d;
            if (r3 >= r4.length) goto L12;
            r1.put(r4[r3], r4[r3 + 1]);
            r3 = r3 + 2;
            goto L9
        }
    }

    class c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ CronetWebSocket c;

        c(CronetWebSocket r1, int r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetWebSocket.g(this.c).c(this.c, this.a, this.b);
        }
    }

    class d implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ String b;
        final /* synthetic */ CronetWebSocket c;

        d(CronetWebSocket r1, int r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetWebSocket.g(this.c).d(this.c, this.a, this.b);
        }
    }

    class e implements Runnable {
        final /* synthetic */ Throwable a;
        final /* synthetic */ f0.b b;
        final /* synthetic */ CronetWebSocket c;

        e(CronetWebSocket r1, Throwable r2, f0.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetWebSocket.g(this.c).f(this.c, this.a, this.b);
        }
    }

    class f implements Runnable {
        final /* synthetic */ Exception a;
        final /* synthetic */ CronetWebSocket b;

        f(CronetWebSocket r1, Exception r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetWebSocket.h(this.b, this.a, null);
        }
    }

    static class g extends f0.b {
        private String a;
        private int b;
        private Map<String, String> c;
        private long d;
        private String e;

        g() {
        }

        static /* synthetic */ int e(g r0, int r1) {
            r0.b = r1;
            return r1;
        }

        static /* synthetic */ String f(g r0, String r1) {
            r0.a = r1;
            return r1;
        }

        static /* synthetic */ long g(g r0, long r1) {
            r0.d = r1;
            return r1;
        }

        static /* synthetic */ String h(g r0, String r1) {
            r0.e = r1;
            return r1;
        }

        static /* synthetic */ Map i(g r0, Map r1) {
            r0.c = r1;
            return r1;
        }

        @Override // org.chromium.net.f0.b
        public int a() {
            return this.b;
        }

        @Override // org.chromium.net.f0.b
        public Map<String, String> b() {
            return this.c;
        }

        @Override // org.chromium.net.f0.b
        public String c() {
            return this.e;
        }

        @Override // org.chromium.net.f0.b
        public long d() {
            return this.d;
        }
    }

    public interface h {
        @NativeClassQualifiedName
        boolean a(long r1, CronetWebSocket r3, int r4, byte[] r5, int r6);

        @NativeClassQualifiedName
        void b(long r1, CronetWebSocket r3);

        long c(CronetWebSocket r1, long r2, boolean r4);

        @NativeClassQualifiedName
        boolean d(long r1, CronetWebSocket r3, int r4, String r5);

        @NativeClassQualifiedName
        boolean e(long r1, CronetWebSocket r3, String r4, String[] r5, String[] r6);
    }

    static class i {
        public int a;
        public String b;

        i(int r1, String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static class j {
        public int a;
        public byte[] b;

        j(int r1, byte[] r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public CronetWebSocket(@NonNull CronetUrlRequestContext r1, @NonNull String r2, @Nullable List<String> r3, @Nullable Map<String, String> r4, int r5, @NonNull f0.a r6) {
        this.a = new Object();
        this.b = r1;
        this.c = r2;
        this.e = r3;
        this.f = r4;
        this.d = new y(r6);
        this.n = new ArrayDeque();
        this.o = System.currentTimeMillis();
        r1.m(new a(this));
        r(String.format("create websocket url: %s, header: %s", new Object[]{r2, r4}));
    }

    static /* synthetic */ void d(CronetWebSocket r0, String r1) {
        r0.r(r1);
    }

    static /* synthetic */ void e(CronetWebSocket r0) {
        r0.i();
    }

    static /* synthetic */ void f(CronetWebSocket r0, g r1) {
        r0.q(r1);
    }

    static /* synthetic */ y g(CronetWebSocket r0) {
        return r0.d;
    }

    static /* synthetic */ void h(CronetWebSocket r0, Throwable r1, String r2) {
        r0.n(r1, r2);
    }

    private void i() {
        Map<String, String> r0 = this.f;     // Catch: Exception -> L31
        if (r0 != null) goto L5;
    L10:
        String[] r1 = new String[0];     // Catch: Exception -> L31
    L11:
        String[] r8 = r1;
        List<String> r2 = this.e;     // Catch: Exception -> L31
        if (r2 != null) goto L14;
    L17:
        String[] r3 = new String[0];     // Catch: Exception -> L31
    L18:
        String[] r7 = r3;
        Object r4 = this.a;     // Catch: Exception -> L31
        monitor-enter(r4);     // Catch: Exception -> L31
        this.g = l().c(this, this.b.q(), p());     // Catch: Throwable -> L28
        this.b.x();     // Catch: Throwable -> L28
        r("createChannel websocketAdapter: " + this.g);     // Catch: Throwable -> L28
        if (this.g == 0) goto L27;
        l().e(this.g, this, this.c, r7, r8);     // Catch: Throwable -> L28
        monitor-exit(r4);     // Catch: Throwable -> L28
        k();     // Catch: Exception -> L31
        r("createChannel done");     // Catch: Exception -> L31
        return;
    L27:
        throw new IOException("create websocket adapter fail");     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;     // Catch: Exception -> L31
    L14:
        if (r2.isEmpty() == true) goto L17;
        r3 = (String[]) this.e.toArray(new String[0]);     // Catch: Exception -> L31
        goto L18
    L5:
        if (r0.isEmpty() == true) goto L10;
        r1 = new String[this.f.size() * 2];     // Catch: Exception -> L31
        Iterator<Map.Entry<String, String>> r5 = this.f.entrySet().iterator();     // Catch: Exception -> L31
        int r6 = 0;
    L8:
        if (r5.hasNext() == false) goto L11;
        Map.Entry<String, String> r9 = r5.next();     // Catch: Exception -> L31
        int r10 = r6 + 1;     // Catch: Exception -> L31
        r1[r6] = r9.getKey();     // Catch: Exception -> L31
        r6 = r10 + 1;     // Catch: Exception -> L31
        r1[r10] = r9.getValue();     // Catch: Exception -> L31
    L31:
        e = move-exception;
        j(e);
    }

    private void j(Exception r2) {
        s("failWithException", r2);
        CronetLibraryLoader.d(new f(this, r2));
    }

    private void k() {
    L2:
        Object r0 = this.a;
        monitor-enter(r0);
    L31:
        th = move-exception;
        throw th;
    L5:
        if (this.i == true) goto L29;
        if (this.h == true) goto L29;
        Object r1 = this.n.poll();     // Catch: Throwable -> L31
        if (r1 == null) goto L27;
        if (this.g == 0) goto L27;
        if ((r1 instanceof j) == false) goto L21;
        j r2 = (j) r1;     // Catch: Throwable -> L31
        h r3 = l();     // Catch: Throwable -> L31
        long r4 = this.g;     // Catch: Throwable -> L31
        int r6 = r2.a;     // Catch: Throwable -> L31
        byte[] r7 = r2.b;     // Catch: Throwable -> L31
        if (r3.a(r4, this, r6, r7, r7.length) == true) goto L25;
        String r5 = "flushPending write message fail, opcode: " + r2.a + ", payload: " + r2.b.length;     // Catch: Throwable -> L31
    L19:
        r(r5);     // Catch: Throwable -> L31
    L25:
        monitor-exit(r0);     // Catch: Throwable -> L31
        goto L2
    L21:
        if ((r1 instanceof i) == false) goto L25;
        i r8 = (i) r1;     // Catch: Throwable -> L31
        if (l().d(this.g, this, r8.a, r8.b) == true) goto L25;
        r5 = "flushPending write close fail, command: " + r8.a + ", reason: " + r8.b;     // Catch: Throwable -> L31
    L27:
        monitor-exit(r0);     // Catch: Throwable -> L31
        return;
    L29:
        this.n.clear();     // Catch: Throwable -> L31
        goto L27
    }

    private h l() {
        return org.chromium.net.impl.h.f();
    }

    @CalledByNative
    private void log(String r3) {
        r("native log: " + r3);
    }

    private void m(int r3, String r4) {
        Object r0 = this.a;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.h == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L8:
        this.h = true;     // Catch: Throwable -> L12
        this.j = true;     // Catch: Throwable -> L12
        t();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        CronetLibraryLoader.d(new c(this, r3, r4));
        CronetLibraryLoader.d(new d(this, r3, r4));
    }

    private void n(Throwable r4, String r5) {
        Object r0 = this.a;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (this.i == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L8:
        this.i = true;     // Catch: Throwable -> L16
        g r1 = this.k;     // Catch: Throwable -> L16
        t();     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        if (r5 != null) goto L12;
    L13:
        r5 = r4.getMessage();
    L14:
        s("call onFailure: " + r5, r4);
        CronetLibraryLoader.d(new e(this, r4, r1));
        return;
    L12:
        if (r5.equals("") == false) goto L14;
        goto L13
    }

    private boolean o(int r9, byte[] r10) {
        Object r0 = this.a;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.i == true) goto L18;
        if (this.j == true) goto L18;
        r("call send opcode: " + r9 + ", bytes: " + r10.length);     // Catch: Throwable -> L20
        if (this.g != 0) goto L14;
        r("natvie websocket adapter is null, send msg add to queue");     // Catch: Throwable -> L20
        this.n.add(new j(r9, r10));     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return true;
    L14:
        boolean r11 = l().a(this.g, this, r9, r10, r10.length);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r11;
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return false;
    }

    @CalledByNative
    private void onClosed(int r3, String r4) {
        r("native onClosed code: " + r3 + ", reason: " + r4);
        m(r3, r4);
    }

    @CalledByNative
    private void onClosing() {
        r("native onClosing");
        Object r0 = this.a;
        monitor-enter(r0);
        this.j = true;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @CalledByNative
    private void onFailure(int r9, String r10, String r11, String[] r12) {
        r("native onFailure code: " + r9 + ", message: " + r10);
        Object r0 = this.a;
        monitor-enter(r0);
    L21:
        th = move-exception;
        throw th;
    L5:
        if (this.k != null) goto L17;
        g r1 = new g();     // Catch: Throwable -> L21
        g.g(r1, System.currentTimeMillis() - this.o);     // Catch: Throwable -> L21
        g.h(r1, r11);     // Catch: Throwable -> L21
        HashMap r13 = new HashMap();     // Catch: Throwable -> L21
        if (r12 != null) goto L9;
    L16:
        g.i(r1, r13);     // Catch: Throwable -> L21
        this.k = r1;     // Catch: Throwable -> L21
        goto L17
    L9:
        if (r12.length <= 0) goto L16;
        if ((r12.length % 2) != 0) goto L16;
        int r4 = 0;
    L14:
        if (r4 >= r12.length) goto L16;
        r13.put(r12[r4], r12[r4 + 1]);     // Catch: Throwable -> L21
        r4 = r4 + 2;     // Catch: Throwable -> L21
    L17:
        g.e(this.k, r9);     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        n(new IOException(String.format("failure: %s, reason: %s", new Object[]{Integer.valueOf(r9), r10})), r10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    @CalledByNative
    private void onMessage(boolean r9, int r10, byte[] r11) throws IOException {
        StringBuilder r0 = new StringBuilder();
        r0.append("native onMessage isFinal: ");
        r0.append(r9);
        r0.append(", opcode: ");
        r0.append(r10);
        r0.append(", payload: ");
        if (r11 != null) goto L5;
        int r3 = 0;
    L6:
        r0.append(r3);
        r(r0.toString());
        if (r10 == 2) goto L13;
        if (r10 == 1) goto L13;
        if (r10 == 0) goto L13;
        throw new ProtocolException("Unknown opcode: " + Integer.toHexString(r10));
    L13:
        byte[] r4 = this.l;
        if (r11 != null) goto L16;
    L22:
        StringBuilder r5 = new StringBuilder();
        r5.append("native onMessage isFinal: ");
        r5.append(r9);
        r5.append(", payload is null: ");
        if (r11 != null) goto L25;
        boolean r12 = true;
    L26:
        r5.append(r12);
        r(r5.toString());
        int r1 = 0;
    L27:
        this.l = r4;
        if (r9 == 0) goto L43;
        if (r10 != 0) goto L50;
        r10 = this.m;     // Catch: Exception -> L46
    L50:
        if (r4 != null) goto L33;
    L38:
        r9 = 0;
    L39:
        this.l = null;     // Catch: Exception -> L41
        return;
    L33:
        if (r4.length <= 0) goto L38;
        int r13 = r4.length;     // Catch: Exception -> L46
        if (r10 != 1) goto L37;
        this.d.a(this, new String(r4, StandardCharsets.UTF_8));     // Catch: Exception -> L41
        r9 = r13;
        goto L39
    L37:
        this.d.b(this, r4);     // Catch: Exception -> L41
        r9 = r13;
    L41:
        e = move-exception;
        ?? r14 = r9;
        e = e;
    L48:
        j(new RuntimeException(String.format("onMessage fail, receive: %s, response: %s", new Object[]{Integer.valueOf(r1), Integer.valueOf(r14)}), e));
        return;
    L43:
        if (r10 == 0) goto L53;
        this.m = r10;     // Catch: Exception -> L46
        return;
    L53:
        return;
    L46:
        e = e;
        r14 = 0;
        goto L48
    L25:
        r12 = false;
        goto L26
    L16:
        if (r11.length == 0) goto L22;
        r1 = r11.length;
        if (r4 != null) goto L21;
        r4 = new byte[r11.length];
        System.arraycopy(r11, 0, r4, 0, r11.length);
        goto L27
    L21:
        byte[] r6 = new byte[r4.length + r11.length];
        System.arraycopy(r4, 0, r6, 0, r4.length);
        System.arraycopy(r11, 0, r6, r4.length, r11.length);
        r4 = r6;
        goto L27
    L5:
        r3 = r11.length;
        goto L6
    }

    @CalledByNative
    private void onOpen(String r9, String r10, String[] r11, long r12) {
        r("native onOpen url: " + r9);
        CronetLibraryLoader.d(new b(this, r9, r12, r10, r11));
    }

    @CalledByNative
    private void onOpening() {
        r("native onOpening");
    }

    @CalledByNative
    private void onWriteDone() {
        r("native onWriteDone");
    }

    private boolean p() {
        if (this.b.p() == 3) goto L5;
        return true;
    L5:
        return false;
    }

    private void q(g r2) {
        r("onChannelCreated");
        Object r0 = this.a;
        monitor-enter(r0);
        this.k = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void r(String r1) {
        p();
    }

    private void s(String r2, Throwable r3) {
        if (p() == false) goto L6;
        Log.e("CronetWebSocket", r2, r3);
        return;
    }

    private void t() {
        r("recycle");
        Object r0 = this.a;
        monitor-enter(r0);
        this.l = null;     // Catch: Throwable -> L10
        this.k = null;     // Catch: Throwable -> L10
        this.b.w();     // Catch: Throwable -> L10
        if (this.g == 0) goto L8;
        l().b(this.g, this);     // Catch: Throwable -> L10
        this.g = 0;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.f0
    public boolean a(int r8, String r9) {
        Object r0 = this.a;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (this.i == false) goto L7;
    L17:
        r("call close ignore, already failed: " + this.i + ", closed: " + this.h);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return false;
    L7:
        if (this.j == true) goto L17;
        this.j = true;     // Catch: Throwable -> L20
        r("call close, code: " + r8 + ", reason: " + r9);     // Catch: Throwable -> L20
        if (this.g != 0) goto L14;
        r("natvie websocket adapter is null, close msg add to queue");     // Catch: Throwable -> L20
        this.n.add(new i(r8, r9));     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return true;
    L14:
        boolean r10 = l().d(this.g, this, r8, r9);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r10;
    }

    @Override // org.chromium.net.f0
    public boolean b(String r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return o(1, r3.getBytes(StandardCharsets.UTF_8));
    }

    @Override // org.chromium.net.f0
    public boolean c(byte[] r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        return o(2, Arrays.copyOf(r3, r3.length));
    }
}
