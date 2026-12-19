package org.chromium.net.impl;

import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.Collections;
import org.chromium.net.CronetException;
import org.chromium.net.e0;

/* JADX INFO: loaded from: classes10.dex */
public class RequestFinishedInfoImpl extends org.chromium.net.x {
    private final String a;
    private final Collection<Object> b;
    private final org.chromium.net.x.b c;
    private final int d;
    private final Object e;

    @Nullable
    private final e0 f;

    @Nullable
    private final CronetException g;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FinishedReason {
    }

    public RequestFinishedInfoImpl(String r1, Collection<Object> r2, org.chromium.net.x.b r3, int r4, @Nullable e0 r5, @Nullable CronetException r6, Object r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.e = r7;
    }

    @Override // org.chromium.net.x
    public Collection<Object> a() {
        Collection<Object> r0 = this.b;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return Collections.emptyList();
    }

    @Override // org.chromium.net.x
    @Nullable
    public CronetException b() {
        return this.g;
    }

    @Override // org.chromium.net.x
    public int c() {
        return this.d;
    }

    @Override // org.chromium.net.x
    public org.chromium.net.x.b d() {
        return this.c;
    }

    @Override // org.chromium.net.x
    @Nullable
    public e0 e() {
        return this.f;
    }

    @Override // org.chromium.net.x
    public Object f() {
        return this.e;
    }

    @Override // org.chromium.net.x
    public String g() {
        return this.a;
    }
}
