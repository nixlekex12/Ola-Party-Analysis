package com.yy.hiyo.channel.module.recommend.mixmodule;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.yy.hiyo.bbs.base.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements h {

    @NotNull
    private final MixContext a;
    private int b;

    public a(@NotNull FragmentActivity r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = new MixContext(r2);
        this.b = r3;
    }

    @NotNull
    public h.a a() {
        return (h.a) this.a.getPresenter(MixPresenter.class);
    }

    @Override // com.yy.hiyo.bbs.base.h
    @NotNull
    public h.b getView(@NotNull FragmentActivity r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        MixPage r0 = new MixPage(r3, this.b);
        r0.setPresenter(a());
        return r0;
    }

    @Override // com.yy.hiyo.bbs.base.h
    public void onDestroy() {
        this.a.E0(Lifecycle.Event.ON_DESTROY);
    }

    @Override // com.yy.hiyo.bbs.base.h
    public void onHide() {
        this.a.E0(Lifecycle.Event.ON_STOP);
    }

    @Override // com.yy.hiyo.bbs.base.h
    public void onShow() {
        this.a.E0(Lifecycle.Event.ON_RESUME);
    }
}
