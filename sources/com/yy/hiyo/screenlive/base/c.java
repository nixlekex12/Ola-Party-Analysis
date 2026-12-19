package com.yy.hiyo.screenlive.base;

import android.view.View;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c implements f {

    @Nullable
    private WeakReference<ScreenLivePresenter> a;

    @Nullable
    private com.yy.hiyo.channel.base.service.j b;

    public c() {
    }

    @Override // com.yy.hiyo.screenlive.base.f
    public boolean a() {
        return f.a.a(this);
    }

    @Override // com.yy.hiyo.screenlive.base.f
    public void b(@NotNull com.yy.hiyo.channel.base.service.j r2, @Nullable ScreenLivePresenter r3, @NotNull View r4) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r4, "holder");
        f.a.b(this, r2, r3, r4);
        if (r3 == null) goto L5;
        this.a = new WeakReference(r3);
    L5:
        this.b = r2;
    }

    @Nullable
    public final com.yy.hiyo.channel.base.service.j c() {
        return this.b;
    }

    @Nullable
    public final <P extends BasePresenter<?>> P d(@Nullable Class<P> r3) {
        WeakReference<ScreenLivePresenter> r0 = this.a;
        if (r0 == null) goto L7;
        ScreenLivePresenter r1 = r0.get();
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.isDestroyed());
    L9:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L11;
        return null;
    L11:
        WeakReference<ScreenLivePresenter> r4 = this.a;
        if (r4 == null) goto L17;
        ScreenLivePresenter r5 = r4.get();
        if (r5 != null) goto L16;
        return null;
    L16:
        return (P) r5.getPresenter(r3);
    L17:
        return null;
    L7:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.screenlive.base.f
    public void onResume() {
        f.a.c(this);
    }

    @Override // com.yy.hiyo.screenlive.base.f, com.yy.hiyo.screenlive.base.g
    public void onStop() {
        f.a.d(this);
    }
}
