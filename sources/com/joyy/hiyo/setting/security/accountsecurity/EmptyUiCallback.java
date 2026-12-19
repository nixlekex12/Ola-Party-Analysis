package com.joyy.hiyo.setting.security.accountsecurity;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public class EmptyUiCallback extends com.yy.framework.core.k {

    @NotNull
    private final Function0<Boolean> a;

    public EmptyUiCallback(@NotNull com.yy.framework.core.m r2, @NotNull Function0<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "onBackPress");
        super(r2);
        this.a = r3;
    }

    public /* synthetic */ EmptyUiCallback(com.yy.framework.core.m r1, Function0 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = AnonymousClass1.INSTANCE;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        if (this.a.invoke().booleanValue() == false) goto L6;
        return true;
    L6:
        return super.onWindowBackKeyEvent();
    }
}
