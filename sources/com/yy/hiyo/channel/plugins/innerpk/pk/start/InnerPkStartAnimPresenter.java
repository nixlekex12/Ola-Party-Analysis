package com.yy.hiyo.channel.plugins.innerpk.pk.start;

import android.content.Context;
import com.yy.hiyo.channel.plugins.audiopk.pk.start.PkStartAnimPresenter;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkStartAnimPresenter extends PkStartAnimPresenter {
    public InnerPkStartAnimPresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.start.PkStartAnimPresenter
    public void Af(@NotNull YYPlaceHolderView r9) {
        Intrinsics.checkNotNullParameter(r9, "container");
        Context r2 = r9.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "container.context");
        InnerPkStartAnimView r0 = new InnerPkStartAnimView(r2, null, 0, InnerPkStartAnimPresenter$initStartAnimView$animView$1.INSTANCE, 6, null);
        r9.c(r0);
        r0.setPresenter(this);
    }
}
