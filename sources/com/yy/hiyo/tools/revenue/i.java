package com.yy.hiyo.tools.revenue;

import android.view.View;
import com.yy.hiyo.channel.base.s;
import com.yy.hiyo.tools.revenue.actbanner.RightBannerActPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class i implements com.yy.hiyo.channel.cbase.tools.g {
    public i() {
    }

    @Override // com.yy.hiyo.channel.cbase.tools.g
    public void Tt(@Nullable View r2, @NotNull com.yy.hiyo.mvp.base.h r3, @Nullable s r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        if (r2 != null) goto L5;
        return;
    L5:
        RightBannerActPresenter r5 = (RightBannerActPresenter) r3.getPresenter(RightBannerActPresenter.class);
        if (r4 == null) goto L8;
        r5.u5(r4);
    L8:
        r5.ta(r2);
        r5.K0();
    }

    @Override // com.yy.hiyo.channel.cbase.tools.g
    @NotNull
    public com.yy.hiyo.channel.cbase.tools.actweb.b pi(@NotNull com.yy.hiyo.mvp.base.h r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return (com.yy.hiyo.channel.cbase.tools.actweb.b) r2.getPresenter(RightBannerActPresenter.class);
    }
}
