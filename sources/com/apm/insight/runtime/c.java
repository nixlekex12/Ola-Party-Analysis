package com.apm.insight.runtime;

import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final List<ICrashCallback> a;
    private final List<ICrashCallback> b;
    private final List<ICrashCallback> c;
    private final List<ICrashCallback> d;
    private final List<IOOMCallback> e;

    /* JADX INFO: renamed from: com.apm.insight.runtime.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CrashType.values().length];
            a = r0;
            r0[CrashType.ALL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[CrashType.ANR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[CrashType.JAVA.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[CrashType.LAUNCH.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[CrashType.NATIVE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public c() {
        this.a = new CopyOnWriteArrayList();
        this.b = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
        this.d = new CopyOnWriteArrayList();
        this.e = new CopyOnWriteArrayList();
    }

    @NonNull
    public List<IOOMCallback> a() {
        return this.e;
    }

    void a(ICrashCallback r2, CrashType r3) {
        int r4 = AnonymousClass1.a[r3.ordinal()];
        if (r4 != 1) goto L5;
        this.a.add(r2);
        this.b.add(r2);
        this.c.add(r2);
    L17:
        List<ICrashCallback> r5 = this.d;
    L18:
        r5.add(r2);
        return;
    L5:
        if (r4 == 2) goto L17;
        if (r4 != 3) goto L9;
        r5 = this.b;
        goto L18
    L9:
        if (r4 != 4) goto L11;
        r5 = this.a;
        goto L18
    L11:
        if (r4 != 5) goto L20;
        r5 = this.c;
        goto L18
    }

    void a(IOOMCallback r2) {
        this.e.add(r2);
    }

    @NonNull
    public List<ICrashCallback> b() {
        return this.a;
    }

    void b(ICrashCallback r2, CrashType r3) {
        int r4 = AnonymousClass1.a[r3.ordinal()];
        if (r4 != 1) goto L5;
        this.a.remove(r2);
        this.b.remove(r2);
        this.c.remove(r2);
    L17:
        List<ICrashCallback> r5 = this.d;
    L18:
        r5.remove(r2);
        return;
    L5:
        if (r4 == 2) goto L17;
        if (r4 != 3) goto L9;
        r5 = this.b;
        goto L18
    L9:
        if (r4 != 4) goto L11;
        r5 = this.a;
        goto L18
    L11:
        if (r4 != 5) goto L20;
        r5 = this.c;
        goto L18
    }

    void b(IOOMCallback r2) {
        this.e.remove(r2);
    }

    @NonNull
    public List<ICrashCallback> c() {
        return this.b;
    }

    @NonNull
    public List<ICrashCallback> d() {
        return this.c;
    }

    @NonNull
    public List<ICrashCallback> e() {
        return this.d;
    }
}
