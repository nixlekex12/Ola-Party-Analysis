package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseAnimatableVH<T> extends com.yy.hiyo.channel.module.recommend.v2.viewholder.d<T> {
    private boolean f;

    @NotNull
    private final kotlin.j g;

    public BaseAnimatableVH(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.g = kotlin.k.b(new BaseAnimatableVH$playSvgaTask$2(this, r2));
    }

    private final void D() {
        com.yy.base.taskexecutor.u.Z(y());
        com.yy.base.taskexecutor.u.W(y());
    }

    private final void F() {
        com.yy.base.taskexecutor.u.Z(y());
        A();
    }

    private final Runnable y() {
        return (Runnable) this.g.getValue();
    }

    public abstract void A();

    protected final void B(boolean r1) {
        this.f = r1;
    }

    public final void C() {
        this.f = true;
        if (isViewHide() == true) goto L6;
        D();
        return;
    }

    public void E() {
        this.f = false;
        F();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        F();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        if (this.f == false) goto L6;
        D();
        return;
    }

    protected final boolean x() {
        return this.f;
    }

    public abstract void z();
}
