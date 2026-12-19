package com.yy.appbase.service;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class d extends com.yy.framework.core.l {

    @NotNull
    private final com.yy.framework.core.m a;

    @Nullable
    private Function0<Boolean> b;

    public d(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        Function0<Boolean> r0 = this.b;
        if (r0 == null) goto L5;
        Boolean r1 = r0.invoke();
    L7:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L9;
    L12:
        return true;
    L9:
        if (super.onWindowBackKeyEvent() == true) goto L12;
        return false;
    L5:
        r1 = null;
        goto L7
    }

    public final void tO(@Nullable Function0<Boolean> r1) {
        this.b = r1;
    }
}
