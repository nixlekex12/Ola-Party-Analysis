package com.yy.im.module.room.ai;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class d implements com.yy.weight.reddot.a, Runnable {

    @NotNull
    private final com.yy.weight.reddot.a a;

    @NotNull
    private final Function0<Unit> b;

    public d(@NotNull com.yy.weight.reddot.a r2, @NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "redDot");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
    }

    @Override // com.yy.weight.reddot.a
    public void a(com.yy.weight.reddot.b r2) {
        this.a.a(r2);
    }

    @Override // com.yy.weight.reddot.a
    public boolean isVisible() {
        return this.a.isVisible();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.invoke();
        setVisible(false);
    }

    @Override // com.yy.weight.reddot.a
    public void setVisible(boolean r2) {
        this.a.setVisible(r2);
    }
}
