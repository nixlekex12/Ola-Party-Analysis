package com.yy.base.utils;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes5.dex */
public class e1 implements SharedPreferences {
    private static final Object r = null;
    static Handler s;
    static HandlerThread t;
    private static volatile d u;
    private static volatile e v;
    private String a;
    private final File b;
    private final File c;
    private final File d;
    private final int e;
    private final Object f;
    private final WeakHashMap<SharedPreferences.OnSharedPreferenceChangeListener, Object> g;
    private Map<String, Object> h;
    private int i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private long n;
    private final c o;
    private final Handler p;
    private com.yy.base.utils.bridge.a q;

    class a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ e1 b;

        a(e1 r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Process.setThreadPriority(0);
            e1 r1 = this.b;
            monitor-enter(r1);
            e1.p(this.b);     // Catch: Throwable -> L8
            monitor-exit(r1);     // Catch: Throwable -> L8
            com.yy.base.a.l("SharedPreferencesImpl", "startLoadFromDisk newThread end, fileName = " + e1.c(this.b).getName() + ", costTime = " + (SystemClock.elapsedRealtime() - this.a), new Object[0]);
            return;
        L8:
            th = move-exception;
            throw th;
        }
    }

    class b implements Runnable {
        final /* synthetic */ f a;
        final /* synthetic */ c b;
        final /* synthetic */ boolean c;
        final /* synthetic */ Runnable d;
        final /* synthetic */ e1 f;

        b(e1 r1, f r2, c r3, boolean r4, Runnable r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = e1.j(this.f);
            monitor-enter(r0);
        L30:
            th = move-exception;
            throw th;
        L5:
            if ((e1.h(this.f) & 4) != 0) goto L7;
        L17:
            e1.q(this.f, this.a, this.c);     // Catch: Throwable -> L30
            monitor-exit(r0);     // Catch: Throwable -> L30
            e1 r1 = this.f;
            monitor-enter(r1);
            e1 r2 = this.f;     // Catch: Throwable -> L27
            e1.l(r2, e1.b(r2) - 1);     // Catch: Throwable -> L27
            monitor-exit(r1);     // Catch: Throwable -> L27
            Runnable r3 = this.d;
            if (r3 == null) goto L38;
            r3.run();
            return;
        L38:
            return;
        L27:
            th = move-exception;
            throw th;
        L7:
            if (this.f.K(true) == false) goto L17;
            e1 r4 = this.f;     // Catch: Throwable -> L30
            monitor-enter(r4);     // Catch: Throwable -> L30
            f r5 = this.a;     // Catch: Throwable -> L14
            r5.f = new HashMap(e1.g(this.f));     // Catch: Throwable -> L14
            monitor-exit(r4);     // Catch: Throwable -> L14
            this.b.j(this.a);     // Catch: Throwable -> L30
            goto L17
        L14:
            th = move-exception;
            throw th;     // Catch: Throwable -> L30
        }
    }

    public final class c implements SharedPreferences.Editor {
        private final Map<String, Object> a;
        private boolean b;
        final /* synthetic */ e1 c;

        class a implements Runnable {
            final /* synthetic */ f a;
            final /* synthetic */ c b;

            /* JADX INFO: renamed from: com.yy.base.utils.e1$c$a$a, reason: collision with other inner class name */
            class RunnableC0846a implements Runnable {
                final /* synthetic */ a a;

                RunnableC0846a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.a;
                    r0.b.d(r0.a);
                }
            }

            a(c r1, f r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.c(this.b, new RunnableC0846a(this)) == true) goto L6;
                this.b.d(this.a);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ f a;
            final /* synthetic */ c b;

            b(c r1, f r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.b.await();     // Catch: InterruptedException -> L4
                return;
            L4:
                e = move-exception;
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: com.yy.base.utils.e1$c$c, reason: collision with other inner class name */
        class RunnableC0847c implements Runnable {
            final /* synthetic */ f a;
            final /* synthetic */ c b;

            /* JADX INFO: renamed from: com.yy.base.utils.e1$c$c$a */
            class a implements Runnable {
                final /* synthetic */ RunnableC0847c a;

                a(RunnableC0847c r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    RunnableC0847c r0 = this.a;
                    c.a(r0.b, r0.a);
                }
            }

            RunnableC0847c(c r1, f r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.c(this.b, new a(this)) == true) goto L6;
                c.a(this.b, this.a);
                return;
            }
        }

        class d implements Runnable {
            final /* synthetic */ f a;
            final /* synthetic */ c b;

            d(c r1, f r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.a(this.b, this.a);
            }
        }

        class e implements Runnable {
            final /* synthetic */ f a;
            final /* synthetic */ c b;

            e(c r1, f r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.b(this.b, this.a);
            }
        }

        public c(e1 r1) {
            this.c = r1;
            this.a = new HashMap();
            this.b = false;
        }

        static /* bridge */ /* synthetic */ boolean a(c r0, f r1) {
            return r0.f(r1);
        }

        static /* bridge */ /* synthetic */ void b(c r0, f r1) {
            r0.k(r1);
        }

        static /* bridge */ /* synthetic */ boolean c(c r0, Runnable r1) {
            return r0.l(r1);
        }

        private boolean f(f r3) {
            e1.o(this.c, r3, null, this);
            r3.b.await();     // Catch: InterruptedException -> L6
            k(r3);
            return r3.g;
        L6:
            return false;
        }

        private f g() {
            f r0 = new f(null);
            e1 r1 = this.c;
            monitor-enter(r1);
        L16:
            th = move-exception;
            throw th;
        L5:
            if (e1.b(this.c) <= 0) goto L7;
            e1.m(this.c, new HashMap(e1.g(this.c)));     // Catch: Throwable -> L16
        L7:
            r0.f = e1.g(this.c);     // Catch: Throwable -> L16
            e1 r2 = this.c;     // Catch: Throwable -> L16
            boolean r4 = true;
            e1.l(r2, e1.b(r2) + 1);     // Catch: Throwable -> L16
            if (e1.e(this.c).size() > 0) goto L11;
            r4 = false;
        L11:
            if (r4 == false) goto L13;
            r0.d = new ArrayList();     // Catch: Throwable -> L16
            r0.e = new HashSet(e1.e(this.c).keySet());     // Catch: Throwable -> L16
        L13:
            j(r0);     // Catch: Throwable -> L16
            monitor-exit(r1);     // Catch: Throwable -> L16
            return r0;
        }

        private void i() {
            monitor-enter(this);
        L8:
            th = move-exception;
            throw th;
        L4:
            if (e1.i(this.c) != null) goto L6;
            e1.n(this.c, com.yy.base.utils.bridge.d.c());     // Catch: Throwable -> L8
        L6:
            monitor-exit(this);     // Catch: Throwable -> L8
        }

        private void k(f r6) {
            if (r6.e == null) goto L28;
            List<String> r0 = r6.d;
            if (r0 != null) goto L7;
            return;
        L7:
            if (r0.size() != 0) goto L10;
            return;
        L10:
            if (Looper.myLooper() != Looper.getMainLooper()) goto L20;
            int r1 = r6.d.size() - 1;
        L12:
            if (r1 < 0) goto L31;
            String r2 = r6.d.get(r1);
            Iterator<SharedPreferences.OnSharedPreferenceChangeListener> r3 = r6.e.iterator();
        L15:
            if (r3.hasNext() == false) goto L19;
            SharedPreferences.OnSharedPreferenceChangeListener r4 = r3.next();
            if (r4 == null) goto L15;
            r4.onSharedPreferenceChanged(this.c, r2);
            goto L15
        L19:
            r1 = r1 - 1;
            goto L12
        L31:
            return;
        L20:
            e1.f(this.c).post(new e(this, r6));
            return;
        }

        private boolean l(Runnable r2) {
            if (e1.s() != null) goto L5;
            return false;
        L5:
            if (e1.s().b() == false) goto L10;
            i();
            e1.i(this.c).execute(r2);
            return true;
        L10:
            return false;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            a r1 = new a(this, h());
            if (e1.s() != null) goto L5;
        L7:
            r1.run();
            return;
        L5:
            if (e1.s().c(this.c, r1, true) == false) goto L7;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            monitor-enter(this);
            this.b = true;     // Catch: Throwable -> L7
            monitor-exit(this);     // Catch: Throwable -> L7
            return this;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            f r0 = h();
            RunnableC0847c r1 = new RunnableC0847c(this, r0);
            if (e1.s() == null) goto L8;
            if (e1.s().c(this.c, r1, false) == false) goto L8;
            return true;
        L8:
            if (l(new d(this, r0)) == false) goto L10;
            return true;
        L10:
            return f(r0);
        }

        public void d(f r3) {
            b r0 = new b(this, r3);
            e1.o(this.c, r3, r0, this);
            k(r3);
        }

        public void e() {
            com.yy.base.a.q("SharedPreferencesImpl", "commitForce", new Object[0]);
            f(h());
        }

        public f h() {
            if (e1.s() == null) goto L5;
            e1.s().a(this.c, true);
        L5:
            e1 r0 = this.c;
            monitor-enter(r0);
        L17:
            th = move-exception;
            throw th;
        L8:
            if (e1.r() != null) goto L10;
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L17
            return g();
        L10:
            if (e1.g(this.c) == null) goto L14;
            if (e1.r().a(e1.d(this.c), e1.g(this.c).size()) != 2) goto L14;
            e1.g(this.c).clear();     // Catch: Throwable -> L17
            goto L14
        }

        public void j(f r7) {
            e1 r0 = this.c;
            monitor-enter(r0);
            monitor-enter(this);     // Catch: Throwable -> L43
        L40:
            th = move-exception;
            throw th;     // Catch: Throwable -> L43
        L6:
            if (this.b == true) goto L8;
        L11:
            Iterator<Map.Entry<String, Object>> r1 = this.a.entrySet().iterator();     // Catch: Throwable -> L40
        L13:
            if (r1.hasNext() == false) goto L33;
            Map.Entry<String, Object> r3 = r1.next();     // Catch: Throwable -> L40
            String r4 = r3.getKey();     // Catch: Throwable -> L40
            Object r5 = r3.getValue();     // Catch: Throwable -> L40
            if (r5 == this) goto L27;
            if (r5 == null) goto L27;
            if (r7.f.containsKey(r4) == false) goto L25;
            Object r6 = r7.f.get(r4);     // Catch: Throwable -> L40
            if (r6 == null) goto L25;
            if (r6.equals(r5) == true) goto L13;
        L25:
            r7.f.put(r4, r5);     // Catch: Throwable -> L40
        L30:
            r7.c = true;     // Catch: Throwable -> L40
            List<String> r8 = r7.d;     // Catch: Throwable -> L40
            if (r8 == null) goto L13;
            r8.add(r4);     // Catch: Throwable -> L40
        L27:
            if (r7.f.containsKey(r4) == false) goto L13;
            r7.f.remove(r4);     // Catch: Throwable -> L40
            goto L30
        L33:
            this.a.clear();     // Catch: Throwable -> L40
            if (r7.c == false) goto L36;
            e1 r2 = this.c;     // Catch: Throwable -> L40
            e1.k(r2, e1.a(r2) + 1);     // Catch: Throwable -> L40
        L36:
            r7.a = e1.a(this.c);     // Catch: Throwable -> L40
            monitor-exit(this);     // Catch: Throwable -> L40
            monitor-exit(r0);     // Catch: Throwable -> L43
            return;
        L8:
            if (r7.f.isEmpty() == true) goto L10;
            r7.c = true;     // Catch: Throwable -> L40
            r7.f.clear();     // Catch: Throwable -> L40
        L10:
            this.b = false;     // Catch: Throwable -> L40
        L43:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String r2, boolean r3) {
            monitor-enter(this);
            this.a.put(r2, Boolean.valueOf(r3));     // Catch: Throwable -> L6
            monitor-exit(this);     // Catch: Throwable -> L6
            return this;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String r2, float r3) {
            monitor-enter(this);
            this.a.put(r2, Float.valueOf(r3));     // Catch: Throwable -> L6
            monitor-exit(this);     // Catch: Throwable -> L6
            return this;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String r2, int r3) {
            monitor-enter(this);
            this.a.put(r2, Integer.valueOf(r3));     // Catch: Throwable -> L6
            monitor-exit(this);     // Catch: Throwable -> L6
            return this;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String r2, long r3) {
            monitor-enter(this);
            this.a.put(r2, Long.valueOf(r3));     // Catch: Throwable -> L6
            monitor-exit(this);     // Catch: Throwable -> L6
            return this;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String r2, String r3) {
            monitor-enter(this);
            this.a.put(r2, r3);     // Catch: Throwable -> L6
            monitor-exit(this);     // Catch: Throwable -> L6
            return this;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String r3, Set<String> r4) {
            monitor-enter(this);
            Map<String, Object> r0 = this.a;     // Catch: Throwable -> L10
            if (r4 != null) goto L6;
            HashSet r5 = null;
        L7:
            r0.put(r3, r5);     // Catch: Throwable -> L10
            monitor-exit(this);     // Catch: Throwable -> L10
            return this;
        L6:
            r5 = new HashSet(r4);     // Catch: Throwable -> L10
        L10:
            th = move-exception;
            throw th;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String r2) {
            monitor-enter(this);
            this.a.put(r2, this);     // Catch: Throwable -> L6
            monitor-exit(this);     // Catch: Throwable -> L6
            return this;
        L6:
            th = move-exception;
            throw th;
        }
    }

    public interface d {
        int a(String r1, int r2);

        int b(String r1, int r2);

        int c(String r1, long r2);
    }

    public interface e {
        void a(e1 r1, boolean r2);

        boolean b();

        boolean c(e1 r1, Runnable r2, boolean r3);
    }

    private static class f {
        public long a;
        public final CountDownLatch b;
        public boolean c;
        public List<String> d;
        public Set<SharedPreferences.OnSharedPreferenceChangeListener> e;
        public Map<String, Object> f;
        public volatile boolean g;

        private f() {
            this.b = new CountDownLatch(1);
            this.g = false;
        }

        /* synthetic */ f(f1 r1) {
            this();
        }

        public void a(boolean r1) {
            this.g = r1;
            this.b.countDown();
        }
    }

    static {
        r = new Object();
    }

    public e1(File r4, int r5) {
        this.f = new Object();
        this.g = new WeakHashMap();
        this.i = 0;
        this.j = false;
        this.o = new c(this);
        this.p = new Handler(Looper.getMainLooper());
        this.q = null;
        this.b = r4;
        this.c = C(r4);
        this.d = B(r4);
        this.e = r5;
        this.j = false;
        this.h = null;
        H();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A() {
        String r0 = " error:";
        if (this.j == false) goto L6;
        return;
    L6:
        if (this.c.exists() == false) goto L8;
        this.b.delete();
        this.c.renameTo(this.b);
    L8:
        Map<String, Object> r1 = null;
        Map<String, Object> r2 = null;
        long r3 = 0;
        long r6 = this.b.lastModified();     // Catch: OutOfMemoryError -> L24 Exception -> L31
        long r8 = this.b.length();     // Catch: Exception -> L21 OutOfMemoryError -> L24
        this.a = this.b.getName();     // Catch: Exception -> L19 OutOfMemoryError -> L24
        if (u != null) goto L14;
    L17:
        r2 = D(this.b);     // Catch: Exception -> L19 OutOfMemoryError -> L24
    L34:
        r3 = r8;
        r1 = r2;
    L35:
        if (r1 == null) goto L39;
        if (r1.size() == 0) goto L39;
    L54:
        Map<String, Object> r9 = this.h;
        if (r9 != null) goto L57;
    L58:
        if (r1 != null) goto L60;
    L109:
        File r10 = this.d;     // Catch: OutOfMemoryError -> L72 Exception -> L79
        if (r10 != null) goto L64;
    L70:
        Map<String, Object> r4 = D(this.d);     // Catch: OutOfMemoryError -> L72 Exception -> L79
        r1 = r4;
        r0 = r4;
    L108:
    L82:
        if (u != null) goto L84;
    L89:
        this.j = true;
        if (r1 == null) goto L95;
        if (r1.size() <= 0) goto L95;
        this.h = r1;
        this.k = r6;
        this.l = r3;
    L97:
        notifyAll();
        return;
    L95:
        if (this.h != null) goto L97;
        this.h = new HashMap();
        goto L97
    L84:
        if (this.b == null) goto L89;
        if (r1 == null) goto L89;
        if (u.b(this.b.getName(), r1.size()) != 2) goto L89;
        r1.clear();
        goto L89
    L64:
        if (r10.exists() == false) goto L70;
        if (u == null) goto L70;
        if (u.c(this.d.getName(), this.d.length()) != 1) goto L70;
        this.d.delete();     // Catch: OutOfMemoryError -> L72 Exception -> L79
        r0 = " error:";
        r1 = r1;
    L79:
        e = move-exception;
        e.printStackTrace();
    L72:
        e = move-exception;
        StringBuilder r5 = new StringBuilder();
        File r7 = this.d;
        if (r7 == null) goto L76;
        Object r11 = r7.getName();
    L77:
        r5.append(r11);
        r5.append(r0);
        r5.append(e.toString());
        throw new RuntimeException(r5.toString());
    L76:
        r11 = 0;
        goto L77
    L60:
        if (r1.size() != 0) goto L82;
    L57:
        if (r9.size() != 0) goto L82;
    L39:
        if (this.c.exists() == false) goto L54;
    L47:
        e = move-exception;
        StringBuilder r12 = new StringBuilder();
        File r13 = this.c;
        if (r13 == null) goto L51;
        Object r14 = r13.getName();
    L52:
        r12.append(r14);
        r12.append(" error:");
        r12.append(e.toString());
        throw new RuntimeException(r12.toString());
    L51:
        r14 = 0;
        goto L52
    L41:
        if (u != null) goto L43;
    L45:
        r1 = D(this.c);     // Catch: OutOfMemoryError -> L47
    L102:
        goto L54
    L43:
        if (u.c(this.c.getName(), this.c.length()) != 1) goto L45;
        this.c.delete();     // Catch: OutOfMemoryError -> L47
        r1 = r1;
        goto L102
    L14:
        if (u.c(this.a, r8) != 1) goto L17;
        this.b.delete();     // Catch: Exception -> L21 OutOfMemoryError -> L24
    L19:
        e = move-exception;
        Exception r15 = e;
    L23:
        r3 = r6;
    L33:
        r15.printStackTrace();
        r6 = r3;
    L21:
        e = move-exception;
        r15 = e;
        r8 = 0;
    L24:
        e = move-exception;
        StringBuilder r16 = new StringBuilder();
        File r17 = this.b;
        if (r17 == null) goto L28;
        Object r18 = r17.getName();
    L29:
        r16.append(r18);
        r16.append(" error:");
        r16.append(e.toString());
        throw new RuntimeException(r16.toString());
    L28:
        r18 = 0;
    L31:
        e = move-exception;
        r15 = e;
        r8 = 0;
        goto L33
    }

    private static File B(File r2) {
        return new File(r2.getPath() + ".bak");
    }

    private static File C(File r2) {
        return new File(r2.getPath() + ".tmp");
    }

    private Map D(File r8) {
        HashMap r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        BufferedInputStream r4 = null;
        r3 = null;
        if (r8.canRead() == true) goto L52;
    L45:
        return r3;
    L52:
        BufferedInputStream r5 = new BufferedInputStream(new FileInputStream(r8), 16384);     // Catch: Throwable -> L17 IOException -> L19 FileNotFoundException -> L25 XmlPullParserException -> L31
        r3 = com.yy.base.utils.xml.c.a(r5);     // Catch: IOException -> L11 FileNotFoundException -> L13 XmlPullParserException -> L15 Throwable -> L37
        r5.close();     // Catch: IOException -> L9
    L48:
    L51:
        goto L45
    L13:
        e = e;
    L27:
        com.yy.base.a.q("SharedPreferencesImpl", "getSharedPreferences", new Object[]{e});     // Catch: Throwable -> L37
        if (r5 == null) goto L51;
        r5.close();     // Catch: IOException -> L9
    L11:
        e = e;
    L21:
        com.yy.base.a.q("SharedPreferencesImpl", "getSharedPreferences", new Object[]{e});     // Catch: Throwable -> L37
        if (r5 == null) goto L51;
        r5.close();     // Catch: IOException -> L9
    L15:
        e = e;
    L33:
        com.yy.base.a.q("SharedPreferencesImpl", "getSharedPreferences", new Object[]{e});     // Catch: Throwable -> L37
        if (r5 == null) goto L51;
        r5.close();     // Catch: IOException -> L9
        goto L48
    L9:
        e = move-exception;
        e.printStackTrace();
    L25:
        e = e;
        r5 = null;
    L19:
        e = e;
        r5 = null;
    L31:
        e = e;
        r5 = null;
    L17:
        th = th;
    L39:
        if (r4 != null) goto L46;
    L44:
        throw th;
    L46:
        r4.close();     // Catch: IOException -> L42
    L42:
        e = move-exception;
        e.printStackTrace();
    L37:
        th = th;
        r4 = r5;
        goto L39
    }

    private static void E(String r0, int r1, int r2) {
    }

    public static void F(d r0) {
        u = r0;
    }

    public static void G(e r0) {
        v = r0;
    }

    private void H() {
        monitor-enter(this);
        this.j = false;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        long r1 = SystemClock.elapsedRealtime();
        com.yy.base.a.l("SharedPreferencesImpl", "startLoadFromDisk newThread add, fileName = " + this.b.getName(), new Object[0]);
        com.yy.base.taskexecutor.hook.f.h(new com.yy.base.taskexecutor.hook.f(new a(this, r1), "\u200bcom.yy.base.utils.SharedPreferencesImpl", "com.yy.base.utils.SharedPreferencesImpl#startLoadFromDisk"), "\u200bcom.yy.base.utils.SharedPreferencesImpl").start();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void I() {
        monitor-enter(this);
        this.j = false;     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        A();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private void L() {
        A();
    }

    private void M(f r8, boolean r9) {
        if (this.b.exists() == true) goto L5;
    L69:
        FileOutputStream r10 = v(this.b);     // Catch: IOException -> L50 XmlPullParserException -> L52
        if (r10 != null) goto L33;
        r8.a(false);     // Catch: IOException -> L50 XmlPullParserException -> L52
        return;
    L33:
        com.yy.base.utils.xml.c.k(r8.f, r10);     // Catch: IOException -> L50 XmlPullParserException -> L52
        r10.getFD().sync();     // Catch: Exception -> L36
    L38:
        r10.close();     // Catch: IOException -> L50 XmlPullParserException -> L52
        E(this.b.getPath(), this.e, 0);     // Catch: IOException -> L50 XmlPullParserException -> L52
        monitor-enter(this);     // Catch: Exception -> L61
        this.k = this.b.lastModified();     // Catch: Throwable -> L43
        this.l = this.b.length();     // Catch: Throwable -> L43
        monitor-exit(this);     // Catch: Throwable -> L43
    L43:
        th = move-exception;
        throw th;     // Catch: Exception -> L61
    L46:
        this.c.delete();     // Catch: IOException -> L50 XmlPullParserException -> L52
        this.n = r8.a;     // Catch: IOException -> L50 XmlPullParserException -> L52
        r8.a(true);     // Catch: IOException -> L50 XmlPullParserException -> L52
        if (r8.a != this.m) goto L70;
        r8.f = new HashMap(r8.f);     // Catch: IOException -> L50 XmlPullParserException -> L52
        return;
    L70:
        return;
    L36:
        e = move-exception;
        e.printStackTrace();     // Catch: IOException -> L50 XmlPullParserException -> L52
    L50:
        e = move-exception;
        com.yy.base.a.q("SharedPreferencesImpl", "writeToFile: Got exception:", new Object[]{e});
    L55:
        if (this.b.exists() == true) goto L57;
    L59:
        r8.a(false);
        return;
    L57:
        if (this.b.delete() == true) goto L59;
        com.yy.base.a.c("SharedPreferencesImpl", "Couldn't clean up partially-written file " + this.b, new Object[0]);
    L52:
        e = move-exception;
        com.yy.base.a.q("SharedPreferencesImpl", "writeToFile: Got exception:", new Object[]{e});
        goto L55
    L5:
        if (this.n >= r8.a) goto L18;
        if (r9 == false) goto L8;
        boolean r11 = true;
    L19:
        if (r11 == true) goto L23;
        r8.a(true);
        return;
    L23:
        if (this.c.exists() == false) goto L25;
        this.b.delete();
        goto L69
    L25:
        if (this.b.renameTo(this.c) == true) goto L69;
        com.yy.base.a.c("SharedPreferencesImpl", "Couldn't rename file " + this.b + " to backup file " + this.c, new Object[0]);
        r8.a(false);
        return;
    L8:
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L10:
        if (this.m != r8.a) goto L12;
        r11 = true;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        goto L19
    L12:
        r11 = false;
        goto L13
    L18:
        r11 = false;
        goto L19
    }

    static /* bridge */ /* synthetic */ long a(e1 r2) {
        return r2.m;
    }

    static /* bridge */ /* synthetic */ int b(e1 r0) {
        return r0.i;
    }

    static /* bridge */ /* synthetic */ File c(e1 r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ String d(e1 r0) {
        return r0.a;
    }

    static /* bridge */ /* synthetic */ WeakHashMap e(e1 r0) {
        return r0.g;
    }

    static /* bridge */ /* synthetic */ Handler f(e1 r0) {
        return r0.p;
    }

    static /* bridge */ /* synthetic */ Map g(e1 r0) {
        return r0.h;
    }

    static /* bridge */ /* synthetic */ int h(e1 r0) {
        return r0.e;
    }

    static /* bridge */ /* synthetic */ com.yy.base.utils.bridge.a i(e1 r0) {
        return r0.q;
    }

    static /* bridge */ /* synthetic */ Object j(e1 r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ void k(e1 r0, long r1) {
        r0.m = r1;
    }

    static /* bridge */ /* synthetic */ void l(e1 r0, int r1) {
        r0.i = r1;
    }

    static /* bridge */ /* synthetic */ void m(e1 r0, Map r1) {
        r0.h = r1;
    }

    static /* bridge */ /* synthetic */ void n(e1 r0, com.yy.base.utils.bridge.a r1) {
        r0.q = r1;
    }

    static /* bridge */ /* synthetic */ void o(e1 r0, f r1, Runnable r2, c r3) {
        r0.w(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ void p(e1 r0) {
        r0.L();
    }

    static /* bridge */ /* synthetic */ void q(e1 r0, f r1, boolean r2) {
        r0.M(r1, r2);
    }

    static /* bridge */ /* synthetic */ d r() {
        return u;
    }

    static /* bridge */ /* synthetic */ e s() {
        return v;
    }

    private void t() {
    L3:
        if (this.j == true) goto L8;
        wait();     // Catch: InterruptedException -> L6
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L3
    }

    private static FileOutputStream v(File r6) {
        FileOutputStream r1 = new FileOutputStream(r6);     // Catch: FileNotFoundException -> L5
    L18:
        return r1;
    L6:
        if (r6.getParentFile().mkdir() == true) goto L14;
        com.yy.base.a.c("SharedPreferencesImpl", "Couldn't create directory for SharedPreferences file " + r6, new Object[0]);
        return null;
    L14:
        r1 = new FileOutputStream(r6);     // Catch: FileNotFoundException -> L11
    L11:
        e = move-exception;
        com.yy.base.a.c("SharedPreferencesImpl", "Couldn't create SharedPreferences file " + r6, new Object[]{e});
        return null;
    }

    private void w(f r11, Runnable r12, c r13) {
        boolean r0 = false;
        if (r12 != null) goto L5;
        boolean r8 = true;
    L6:
        b r9 = new b(this, r11, r13, r8, r12);
        if (r8 == false) goto L19;
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L10:
        if (this.i != 1) goto L12;
        r0 = true;
    L12:
        monitor-exit(this);     // Catch: Throwable -> L16
        if (r0 == false) goto L19;
        r9.run();
        return;
    L19:
        x(r9);
        return;
    L5:
        r8 = false;
        goto L6
    }

    private static synchronized void x(Runnable r6) {
        monitor-enter(e1.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (s != null) goto L7;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("SharedPref_HandlerThread", 0, "\u200bcom.yy.base.utils.SharedPreferencesImpl", "com.yy.base.utils.SharedPreferencesImpl#executeRunnable");     // Catch: Throwable -> L10
        t = r1;     // Catch: Throwable -> L10
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.yy.base.utils.SharedPreferencesImpl").start();     // Catch: Throwable -> L10
        s = new Handler(t.getLooper());     // Catch: Throwable -> L10
    L7:
        s.post(r6);     // Catch: Throwable -> L10
        monitor-exit(e1.class);
    }

    private boolean z(boolean r6) {
        boolean r0 = false;
        if (r6 == true) goto L5;
        return false;
    L5:
        monitor-enter(this);
    L29:
        th = move-exception;
        throw th;
    L7:
        if (this.i <= 0) goto L10;
        monitor-exit(this);     // Catch: Throwable -> L29
        return false;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L29
        monitor-enter(this);
        long r1 = this.k;     // Catch: Throwable -> L26
        if (r1 != 0) goto L32;
        monitor-exit(this);     // Catch: Throwable -> L26
        return false;
    L32:
    L22:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L26
    L24:
        monitor-exit(this);     // Catch: Throwable -> L26
        return r0;
    L17:
        if (r1 != this.b.lastModified()) goto L21;
    L20:
        if (this.l == this.b.length()) goto L24;
    L21:
        r0 = true;
    L26:
        th = move-exception;
        throw th;
    }

    public boolean J() {
        return K(false);
    }

    public boolean K(boolean r1) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (z(r1) == false) goto L6;
        I();     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return true;
    L6:
        monitor-exit(this);     // Catch: Throwable -> L11
        return false;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String r2) {
        monitor-enter(this);
        J();     // Catch: Throwable -> L6
        t();     // Catch: Throwable -> L6
        boolean r3 = this.h.containsKey(r2);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        monitor-enter(this);
        t();     // Catch: Throwable -> L6
        c r0 = this.o;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        monitor-enter(this);
        J();     // Catch: Throwable -> L6
        t();     // Catch: Throwable -> L6
        HashMap r0 = new HashMap(this.h);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String r3, boolean r4) {
        monitor-enter(this);
        J();     // Catch: Throwable -> L10
        t();     // Catch: Throwable -> L10
        Object r5 = this.h.get(r3);     // Catch: Throwable -> L10
        Boolean r0 = null;
        if ((r5 instanceof Boolean) == false) goto L6;
        r0 = (Boolean) r5;     // Catch: Throwable -> L10
    L6:
        if (r0 == null) goto L8;
        r4 = r0.booleanValue();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String r3, float r4) {
        monitor-enter(this);
        J();     // Catch: Throwable -> L10
        t();     // Catch: Throwable -> L10
        Object r5 = this.h.get(r3);     // Catch: Throwable -> L10
        Float r0 = null;
        if ((r5 instanceof Float) == false) goto L6;
        r0 = (Float) r5;     // Catch: Throwable -> L10
    L6:
        if (r0 == null) goto L8;
        r4 = r0.floatValue();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String r3, int r4) {
        monitor-enter(this);
        J();     // Catch: Throwable -> L10
        t();     // Catch: Throwable -> L10
        Object r5 = this.h.get(r3);     // Catch: Throwable -> L10
        Integer r0 = null;
        if ((r5 instanceof Integer) == false) goto L6;
        r0 = (Integer) r5;     // Catch: Throwable -> L10
    L6:
        if (r0 == null) goto L8;
        r4 = r0.intValue();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String r3, long r4) {
        monitor-enter(this);
        J();     // Catch: Throwable -> L10
        t();     // Catch: Throwable -> L10
        Object r5 = this.h.get(r3);     // Catch: Throwable -> L10
        Long r0 = null;
        if ((r5 instanceof Long) == false) goto L6;
        r0 = (Long) r5;     // Catch: Throwable -> L10
    L6:
        if (r0 == null) goto L8;
        r4 = r0.longValue();     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public String getString(String r3, String r4) {
        monitor-enter(this);
        J();     // Catch: Throwable -> L10
        t();     // Catch: Throwable -> L10
        Object r5 = this.h.get(r3);     // Catch: Throwable -> L10
        String r0 = null;
        if ((r5 instanceof String) == false) goto L6;
        r0 = (String) r5;     // Catch: Throwable -> L10
    L6:
        if (r0 == null) goto L8;
        r4 = r0;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String r3, Set<String> r4) {
        monitor-enter(this);
        J();     // Catch: Throwable -> L10
        t();     // Catch: Throwable -> L10
        Object r5 = this.h.get(r3);     // Catch: Throwable -> L10
        Set<String> r0 = null;
        if ((r5 instanceof Set) == false) goto L6;
        r0 = (Set) r5;     // Catch: Throwable -> L10
    L6:
        if (r0 == null) goto L8;
        r4 = r0;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return r4;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r4) {
        com.yy.base.a.c("SharedPreferencesImpl", "Android R OnSharedPreferenceChangeListener 失效，请勿用", new Object[0]);
        monitor-enter(this);
        this.g.put(r4, r);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void u() {
        ((c) edit()).e();
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener r4) {
        com.yy.base.a.c("SharedPreferencesImpl", "Android R OnSharedPreferenceChangeListener 失效，请勿用", new Object[0]);
        monitor-enter(this);
        this.g.remove(r4);     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public String y() {
        File r0 = this.b;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getAbsolutePath();
    }
}
