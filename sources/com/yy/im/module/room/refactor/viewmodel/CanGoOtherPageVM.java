package com.yy.im.module.room.refactor.viewmodel;

import com.yy.im.chatim.IMViewModel;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class CanGoOtherPageVM extends IMViewModel {
    private volatile boolean f;

    @NotNull
    private final Runnable g;

    public CanGoOtherPageVM() {
        this.f = true;
        this.g = new a(this);
    }

    public static /* synthetic */ void bf(CanGoOtherPageVM r0) {
        ff(r0);
    }

    private static final void ff(CanGoOtherPageVM r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f = true;
    }

    public final void cf() {
        this.f = false;
        com.yy.base.taskexecutor.u.r(this.g, 3000);
    }

    public final boolean df() {
        return this.f;
    }

    public final boolean ef() {
        if (this.f == true) goto L6;
        return true;
    L6:
        cf();
        return false;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.taskexecutor.u.Z(this.g);
    }
}
