package com.apm.insight;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private Map<CrashType, List<AttachUserData>> a;
    private Map<CrashType, List<AttachUserData>> b;
    private Map<String, String> c;
    private ICrashFilter d;

    public a() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = null;
    }

    private void c(CrashType r3, AttachUserData r4) {
        if (this.a.get(r3) != null) goto L5;
        List<AttachUserData> r0 = new ArrayList();
        this.a.put(r3, r0);
    L6:
        r0.add(r4);
        return;
    L5:
        r0 = this.a.get(r3);
        goto L6
    }

    private void d(CrashType r3, AttachUserData r4) {
        if (this.b.get(r3) != null) goto L5;
        List<AttachUserData> r0 = new ArrayList();
        this.b.put(r3, r0);
    L6:
        r0.add(r4);
        return;
    L5:
        r0 = this.b.get(r3);
        goto L6
    }

    private void e(CrashType r2, AttachUserData r3) {
        List<AttachUserData> r4 = this.a.get(r2);
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    private void f(CrashType r2, AttachUserData r3) {
        List<AttachUserData> r4 = this.b.get(r2);
        if (r4 == null) goto L6;
        r4.remove(r3);
        return;
    }

    @Nullable
    public List<AttachUserData> a(CrashType r2) {
        return this.a.get(r2);
    }

    public Map<String, String> a() {
        return this.c;
    }

    void a(AttachUserData r2, CrashType r3) {
        if (r3 != CrashType.ALL) goto L5;
        c(CrashType.LAUNCH, r2);
        c(CrashType.JAVA, r2);
        c(CrashType.CUSTOM_JAVA, r2);
        c(CrashType.NATIVE, r2);
        c(CrashType.ANR, r2);
        r3 = CrashType.DART;
    L5:
        c(r3, r2);
    }

    void a(CrashType r2, AttachUserData r3) {
        if (r2 != CrashType.ALL) goto L5;
        e(CrashType.LAUNCH, r3);
        e(CrashType.JAVA, r3);
        e(CrashType.CUSTOM_JAVA, r3);
        e(CrashType.NATIVE, r3);
        e(CrashType.ANR, r3);
        r2 = CrashType.DART;
    L5:
        e(r2, r3);
    }

    void a(ICrashFilter r1) {
        this.d = r1;
    }

    void a(Map<? extends String, ? extends String> r2) {
        this.c.putAll(r2);
    }

    @Nullable
    public ICrashFilter b() {
        return this.d;
    }

    @Nullable
    public List<AttachUserData> b(CrashType r2) {
        return this.b.get(r2);
    }

    void b(AttachUserData r2, CrashType r3) {
        if (r3 != CrashType.ALL) goto L5;
        d(CrashType.LAUNCH, r2);
        d(CrashType.JAVA, r2);
        d(CrashType.CUSTOM_JAVA, r2);
        d(CrashType.NATIVE, r2);
        d(CrashType.ANR, r2);
        r3 = CrashType.DART;
    L5:
        d(r3, r2);
    }

    void b(CrashType r2, AttachUserData r3) {
        if (r2 != CrashType.ALL) goto L5;
        f(CrashType.LAUNCH, r3);
        f(CrashType.JAVA, r3);
        f(CrashType.CUSTOM_JAVA, r3);
        f(CrashType.NATIVE, r3);
        f(CrashType.ANR, r3);
        r2 = CrashType.DART;
    L5:
        f(r2, r3);
    }
}
