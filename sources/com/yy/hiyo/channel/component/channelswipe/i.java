package com.yy.hiyo.channel.component.channelswipe;

import biz.PluginType;
import com.yy.hiyo.channel.base.callback.n;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements n {
    public i() {
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean a(long r1) {
        return n.a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean b(@NotNull com.yy.appbase.recommend.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        if (r2.getPluginType() != PluginType.PT_MULTIVIDEO.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean c(@NotNull RoomTabItem r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        Integer r3 = r2.plugin_type;
        int r0 = PluginType.PT_MULTIVIDEO.getValue();
        if (r3 != null) goto L6;
    L8:
        return false;
    L6:
        if (r3.intValue() != r0) goto L8;
        return true;
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean d(@NotNull com.yy.appbase.recommend.bean.c r1) {
        return n.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean e(long r1, @NotNull com.yy.appbase.recommend.bean.c r3) {
        return n.a.a(this, r1, r3);
    }
}
