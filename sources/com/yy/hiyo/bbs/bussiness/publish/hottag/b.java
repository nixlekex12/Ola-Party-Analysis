package com.yy.hiyo.bbs.bussiness.publish.hottag;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.databinding.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends BaseItemBinder.a<com.yy.hiyo.bbs.bussiness.publish.data.b> {

    @NotNull
    private final g b;

    public b(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        v((com.yy.hiyo.bbs.bussiness.publish.data.b) r1);
    }

    public void v(@NotNull com.yy.hiyo.bbs.bussiness.publish.data.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        this.b.f.setText(r3.b());
        this.b.d.setText(r3.a());
    }
}
