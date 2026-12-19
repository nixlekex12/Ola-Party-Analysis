package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class e2 extends ContextWrapper {
    private static final Object c = null;
    private static ArrayList<WeakReference<e2>> d;
    private final Resources a;
    private final Resources.Theme b;

    static {
        c = new Object();
    }

    private e2(@NonNull Context r3) {
        super(r3);
        if (o2.c() == false) goto L5;
        o2 r0 = new o2(this, r3.getResources());
        this.a = r0;
        Resources.Theme r1 = r0.newTheme();
        this.b = r1;
        r1.setTo(r3.getTheme());
        return;
    L5:
        this.a = new g2(this, r3.getResources());
        this.b = null;
    }

    private static boolean a(@NonNull Context r2) {
        if ((r2 instanceof e2) == false) goto L5;
        return false;
    L5:
        if ((r2.getResources() instanceof g2) == false) goto L7;
        return false;
    L7:
        if ((r2.getResources() instanceof o2) == false) goto L10;
        return false;
    L10:
        if (o2.c() == false) goto L15;
        return true;
    L15:
        return false;
    }

    public static Context b(@NonNull Context r4) {
        if (a(r4) == false) goto L35;
        Object r0 = c;
        monitor-enter(r0);
        ArrayList<WeakReference<e2>> r1 = d;     // Catch: Throwable -> L32
        if (r1 != null) goto L9;
        d = new ArrayList();     // Catch: Throwable -> L32
    L29:
        e2 r2 = new e2(r4);     // Catch: Throwable -> L32
        d.add(new WeakReference(r2));     // Catch: Throwable -> L32
        monitor-exit(r0);     // Catch: Throwable -> L32
        return r2;
    L9:
        int r3 = r1.size() - 1;     // Catch: Throwable -> L32
    L10:
        if (r3 < 0) goto L17;
        WeakReference<e2> r5 = d.get(r3);     // Catch: Throwable -> L32
        if (r5 != null) goto L14;
    L15:
        d.remove(r3);     // Catch: Throwable -> L32
    L16:
        r3 = r3 - 1;     // Catch: Throwable -> L32
        goto L10
    L14:
        if (r5.get() != null) goto L16;
    L17:
        int r6 = d.size() - 1;     // Catch: Throwable -> L32
    L18:
        if (r6 < 0) goto L29;
        WeakReference<e2> r7 = d.get(r6);     // Catch: Throwable -> L32
        if (r7 == null) goto L22;
        e2 r8 = r7.get();     // Catch: Throwable -> L32
    L23:
        if (r8 == null) goto L28;
        if (r8.getBaseContext() != r4) goto L28;
        monitor-exit(r0);     // Catch: Throwable -> L32
        return r8;
    L28:
        r6 = r6 - 1;     // Catch: Throwable -> L32
        goto L18
    L22:
        r8 = null;
    L32:
        th = move-exception;
        throw th;
    L35:
        return r4;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return super.getTheme();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int r3) {
        Resources.Theme r0 = this.b;
        if (r0 != null) goto L5;
        super.setTheme(r3);
        return;
    L5:
        r0.applyStyle(r3, true);
    }
}
