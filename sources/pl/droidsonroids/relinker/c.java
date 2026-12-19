package pl.droidsonroids.relinker;

import android.content.Context;
import android.util.Log;
import com.yy.base.taskexecutor.hook.f;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import pl.droidsonroids.relinker.elf.i;

/* JADX INFO: loaded from: classes12.dex */
public class c {
    protected final Set<String> a;
    protected final pl.droidsonroids.relinker.b.InterfaceC2834b b;
    protected final pl.droidsonroids.relinker.b.a c;
    protected boolean d;
    protected boolean e;
    protected pl.droidsonroids.relinker.b.d f;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ pl.droidsonroids.relinker.b.c d;
        final /* synthetic */ c f;

        a(c r1, Context r2, String r3, String r4, pl.droidsonroids.relinker.b.c r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a(this.f, this.a, this.b, this.c);     // Catch: Throwable -> L4 UnsatisfiedLinkError -> L6
            this.d.success();     // Catch: Throwable -> L4 UnsatisfiedLinkError -> L6
            return;
        L4:
            e = move-exception;
            this.d.a(e);
        }
    }

    class b implements FilenameFilter {
        final /* synthetic */ String a;
        final /* synthetic */ c b;

        b(c r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File r1, String r2) {
            return r2.startsWith(this.a);
        }
    }

    protected c() {
        this(new d(), new pl.droidsonroids.relinker.a());
    }

    protected c(pl.droidsonroids.relinker.b.InterfaceC2834b r2, pl.droidsonroids.relinker.b.a r3) {
        this.a = new HashSet();
        if (r2 == null) goto L10;
        if (r3 == null) goto L8;
        this.b = r2;
        this.c = r3;
        return;
    L8:
        throw new IllegalArgumentException("Cannot pass null library installer");
    L10:
        throw new IllegalArgumentException("Cannot pass null library loader");
    }

    static /* synthetic */ void a(c r0, Context r1, String r2, String r3) {
        r0.g(r1, r2, r3);
    }

    private void g(Context r12, String r13, String r14) {
        if (this.a.contains(r13) == false) goto L37;
        if (this.d == true) goto L37;
        i("%s already loaded previously!", new Object[]{r13});
        return;
    L37:
        this.b.loadLibrary(r13);     // Catch: UnsatisfiedLinkError -> L11
        this.a.add(r13);     // Catch: UnsatisfiedLinkError -> L11
        i("%s (%s) was loaded normally!", new Object[]{r13, r14});     // Catch: UnsatisfiedLinkError -> L11
        return;
    L11:
        e = move-exception;
        i("Loading the library normally failed: %s", new Object[]{Log.getStackTraceString(e)});
        i("%s (%s) was not loaded normally, re-linking...", new Object[]{r13, r14});
        File r3 = d(r12, r13, r14);
        if (r3.exists() == false) goto L17;
        if (this.d == true) goto L17;
    L43:
        if (this.e == false) goto L34;
        i r4 = null;
        i r5 = new i(r3);     // Catch: Throwable -> L31
        List<String> r6 = r5.c();     // Catch: Throwable -> L29
        r5.close();     // Catch: IOException -> L36
        Iterator<String> r7 = r6.iterator();     // Catch: IOException -> L36
    L27:
        if (r7.hasNext() == false) goto L34;
        e(r12, this.b.a(r7.next()));     // Catch: IOException -> L36
    L29:
        th = th;
        r4 = r5;
    L32:
        r4.close();     // Catch: IOException -> L36
        throw th;     // Catch: IOException -> L36
    L31:
        th = th;
    L34:
        this.b.c(r3.getAbsolutePath());
        this.a.add(r13);
        i("%s (%s) was re-linked!", new Object[]{r13, r14});
        return;
    L17:
        if (this.d == false) goto L19;
        i("Forcing a re-link of %s (%s)...", new Object[]{r13, r14});
    L19:
        b(r12, r13, r14);
        this.c.a(r12, this.b.b(), this.b.d(r13), r3, this);
        goto L43
    }

    protected void b(Context r5, String r6, String r7) {
        File r0 = c(r5);
        File r8 = d(r5, r6, r7);
        File[] r9 = r0.listFiles(new b(this, this.b.d(r6)));
        if (r9 != null) goto L5;
        return;
    L5:
        int r10 = r9.length;
        int r1 = 0;
    L6:
        if (r1 >= r10) goto L13;
        File r2 = r9[r1];
        if (this.d == false) goto L10;
    L11:
        r2.delete();
    L12:
        r1 = r1 + 1;
        goto L6
    L10:
        if (r2.getAbsolutePath().equals(r8.getAbsolutePath()) == true) goto L12;
    }

    protected File c(Context r3) {
        return r3.getDir("lib", 0);
    }

    protected File d(Context r3, String r4, String r5) {
        String r6 = this.b.d(r4);
        if (e.a(r5) == false) goto L7;
        return new File(c(r3), r6);
    L7:
        return new File(c(r3), r6 + "." + r5);
    }

    public void e(Context r2, String r3) {
        f(r2, r3, null, null);
    }

    public void f(Context r9, String r10, String r11, pl.droidsonroids.relinker.b.c r12) {
        if (r9 == null) goto L13;
        if (e.a(r10) == true) goto L11;
        i("Beginning load of %s...", new Object[]{r10});
        if (r12 != null) goto L8;
        g(r9, r10, r11);
        return;
    L8:
        f.h(new f(new a(this, r9, r10, r11, r12), "\u200bpl.droidsonroids.relinker.ReLinkerInstance", "pl.droidsonroids.relinker.ReLinkerInstance#loadLibrary"), "\u200bpl.droidsonroids.relinker.ReLinkerInstance").start();
        return;
    L11:
        throw new IllegalArgumentException("Given library is either null or empty");
    L13:
        throw new IllegalArgumentException("Given context is null");
    }

    public void h(String r2) {
        pl.droidsonroids.relinker.b.d r0 = this.f;
        if (r0 == null) goto L6;
        r0.log(r2);
        return;
    }

    public void i(String r2, Object... r3) {
        h(String.format(Locale.US, r2, r3));
    }
}
