package com.yy.hiyo.channel.component.channelswipe;

import biz.PluginType;
import com.yy.hiyo.channel.base.callback.n;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements n {
    public h() {
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean a(long r1) {
        return n.a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean b(@NotNull com.yy.appbase.recommend.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        if (r2.getVideo() == true) goto L5;
    L7:
        return false;
    L5:
        if (r2.getPluginType() != PluginType.PT_RADIO.getValue()) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean c(@NotNull RoomTabItem r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        Boolean r0 = r3.video;
        Intrinsics.checkNotNullExpressionValue(r0, "item.video");
        if (r0.booleanValue() == false) goto L10;
        Integer r4 = r3.plugin_type;
        int r1 = PluginType.PT_RADIO.getValue();
        if (r4 == null) goto L10;
        if (r4.intValue() != r1) goto L10;
        return true;
    L10:
        return false;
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
