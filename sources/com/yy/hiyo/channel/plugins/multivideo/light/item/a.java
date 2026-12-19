package com.yy.hiyo.channel.plugins.multivideo.light.item;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseItemBinder.a<c> {
    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((c) r1);
    }

    public void v(@NotNull c r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
    }
}
