package com.yy.hiyo.channel.service.plugin;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends a {
    public o(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    @Override // com.yy.hiyo.channel.service.plugin.a, com.yy.hiyo.channel.service.plugin.l
    public boolean a(@NotNull NotifyDataDefine.o r9) {
        Intrinsics.checkNotNullParameter(r9, "start");
        long r0 = r9.b;
        if (r0 < 0) goto L8;
        if (r0 != com.yy.appbase.account.b.n()) goto L8;
        return true;
    L8:
        if (r9.b == 0) goto L10;
    L12:
        return false;
    L10:
        if (d().T2().W8() == true) goto L12;
        return true;
    }

    @Override // com.yy.hiyo.channel.service.plugin.k
    public /* bridge */ /* synthetic */ boolean c(ChannelPluginData r1) {
        return g(r1);
    }

    public boolean g(@NotNull ChannelPluginData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (r2.mode != 200) goto L5;
        return true;
    L5:
        return false;
    }
}
