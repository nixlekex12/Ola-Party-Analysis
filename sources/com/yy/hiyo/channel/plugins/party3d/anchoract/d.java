package com.yy.hiyo.channel.plugins.party3d.anchoract;

import android.content.Context;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.plugins.party3d.anchoract.ui.PictureTxtView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.busitask.TaskInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.yy.weight.advance.b<PictureTxtView, Pair<? extends Boolean, ? extends TaskInfo>> {
    public d(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    @Override // com.yy.weight.advance.b
    public /* bridge */ /* synthetic */ View b(Pair<? extends Boolean, ? extends TaskInfo> r1) {
        return m(r1);
    }

    @NotNull
    protected PictureTxtView m(@NotNull Pair<Boolean, TaskInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        PictureTxtView r0 = new PictureTxtView(c());
        r0.setData(r3);
        return r0;
    }
}
