package com.yy.appbase.service;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class b extends com.yy.framework.core.k {

    @NotNull
    private final String a;

    public b(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        String r3 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r3, "this::class.java.simpleName");
        this.a = r3;
        com.yy.framework.core.z r4 = com.yy.framework.core.z.i();
        r4.p(com.yy.framework.core.e.q, this);
        r4.p(com.yy.framework.core.e.r, this);
        r4.p(com.yy.framework.core.e.s, this);
        r4.p(com.yy.framework.core.e.p, this);
        r4.p(com.yy.framework.core.e.h, this);
        r4.p(com.yy.appbase.notify.a.v, this);
        r4.p(com.yy.appbase.notify.a.w, this);
    }

    protected void AO() {
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r8) {
        super.notify(r8);
        Integer r0 = null;
        Boolean r1 = null;
        Long r2 = null;
        Long r3 = null;
        if (r8 == null) goto L5;
        Integer r4 = Integer.valueOf(r8.a);
    L6:
        int r5 = com.yy.framework.core.e.q;
        boolean r6 = false;
        if (r4 != null) goto L10;
    L17:
        int r7 = com.yy.framework.core.e.r;
        long r9 = 0;
        if (r4 != null) goto L21;
    L28:
        int r10 = com.yy.framework.core.e.s;
        if (r4 != null) goto L32;
    L39:
        int r11 = com.yy.framework.core.e.p;
        if (r4 != null) goto L43;
    L51:
        int r12 = com.yy.framework.core.e.h;
        if (r4 != null) goto L55;
    L57:
        int r13 = com.yy.appbase.notify.a.v;
        if (r4 != null) goto L61;
    L63:
        int r14 = com.yy.appbase.notify.a.w;
        if (r4 != null) goto L67;
        return;
    L67:
        if (r4.intValue() != r14) goto L76;
        zO(false);
        return;
    L76:
        return;
    L61:
        if (r4.intValue() != r13) goto L63;
        zO(true);
        return;
    L55:
        if (r4.intValue() != r12) goto L57;
        yO();
        return;
    L43:
        if (r4.intValue() != r11) goto L51;
        Object r15 = r8.b;
        if ((r15 instanceof Integer) == false) goto L47;
        r0 = (Integer) r15;
    L47:
        if (r0 == null) goto L49;
        int r16 = r0.intValue();
    L50:
        xO(r16);
        return;
    L49:
        r16 = 5;
        goto L50
    L32:
        if (r4.intValue() != r10) goto L39;
        Object r17 = r8.b;
        if ((r17 instanceof Long) == false) goto L36;
        r3 = (Long) r17;
    L36:
        if (r3 == null) goto L38;
        r9 = r3.longValue();
    L38:
        uO(r9);
        return;
    L21:
        if (r4.intValue() != r7) goto L28;
        Object r18 = r8.b;
        if ((r18 instanceof Long) == false) goto L25;
        r2 = (Long) r18;
    L25:
        if (r2 == null) goto L27;
        r9 = r2.longValue();
    L27:
        wO(r9);
        return;
    L10:
        if (r4.intValue() != r5) goto L17;
        Object r19 = r8.b;
        if ((r19 instanceof Boolean) == false) goto L14;
        r1 = (Boolean) r19;
    L14:
        if (r1 == null) goto L16;
        r6 = r1.booleanValue();
    L16:
        vO(r6);
        return;
    L5:
        r4 = null;
        goto L6
    }

    @NotNull
    protected final String tO() {
        return this.a;
    }

    protected void uO(long r1) {
    }

    protected void vO(boolean r1) {
    }

    protected void wO(long r1) {
        AO();
    }

    protected void xO(int r1) {
    }

    protected void yO() {
    }

    protected void zO(boolean r1) {
    }
}
