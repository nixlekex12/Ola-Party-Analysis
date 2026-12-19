package com.yy.hiyo.channel.component.teamup.quicktool;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.databinding.c4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseItemBinder.a<a> {

    @NotNull
    private final c4 b;

    public b(@NotNull c4 r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((a) r1);
    }

    public void v(@NotNull a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.Z(r4.a(), this.b.b, com.yy.base.imageloader.d.a());
        this.b.c.setText(r4.c());
    }
}
