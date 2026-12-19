package com.yy.hiyo.channel.service.plugin;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.channel.cbase.model.bean.RoomInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements l {

    @NotNull
    private final com.yy.hiyo.channel.base.service.j a;

    @Nullable
    private RoomData b;

    public a(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.service.plugin.l
    public boolean a(@NotNull NotifyDataDefine.o r1) {
        return l.a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.service.plugin.k
    public /* bridge */ /* synthetic */ ChannelPluginData b(ChannelPluginData r1) {
        return f(r1);
    }

    @Override // com.yy.hiyo.channel.service.plugin.l
    public void clear() {
        this.b = null;
    }

    @NotNull
    public final com.yy.hiyo.channel.base.service.j d() {
        return this.a;
    }

    @NotNull
    public final RoomData e(@NotNull ChannelPluginData r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        ChannelDetailInfo r0 = this.a.x().U5(null);
        RoomInfo r1 = new RoomInfo();
        r1.setId(this.a.e());
        r1.setOwner(r0.baseInfo.ownerUid);
        r1.setName(r0.baseInfo.name);
        r1.setVid(r0.baseInfo.cvid);
        r1.setRoomShowType(r0.baseInfo.roomShowType);
        r1.setShowUid(r0.baseInfo.showUid);
        r1.setTags(r0.baseInfo.tag.getTags());
        com.yy.hiyo.channel.cbase.model.bean.a r2 = new com.yy.hiyo.channel.cbase.model.bean.a();
        r2.b(r0.baseInfo.isLock());
        r2.c(r0.baseInfo.password);
        r2.d("");
        RoomData r6 = RoomData.newBuilder().o(this.a.e()).m(r1).i(this.a.v()).j(r2).l(new ChannelPluginData(r5.mode, r5.getId())).k(this.a.D3().E8()).n(this.a.T2().g6()).h();
        Intrinsics.checkNotNullExpressionValue(r6, "newBuilder()\n           …a())\n            .build()");
        return r6;
    }

    @NotNull
    public ChannelPluginData f(@NotNull ChannelPluginData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        RoomData r0 = this.b;
        if (r0 != null) goto L5;
        r0 = e(r3);
        this.b = r0;
    L5:
        r3.putExt("voiceroom", r0);
        RoomData r1 = this.b;
        Intrinsics.e(r1);
        r1.getGameInfo().update(r3);
        RoomData r4 = this.b;
        Intrinsics.e(r4);
        ChannelPluginData r5 = r4.getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r5, "roomData!!.gameInfo");
        return r5;
    }
}
