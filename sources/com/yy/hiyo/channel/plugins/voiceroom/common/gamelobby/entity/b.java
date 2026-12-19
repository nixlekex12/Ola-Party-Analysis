package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.featurelog.d;
import com.yy.hiyo.channel.base.bean.x1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.teamBattle.TeamInfo;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements x1 {

    @NotNull
    private final TeamInfo a;
    private final long b;

    @NotNull
    private List<UserInfo> c;
    private boolean d;
    private boolean e;

    public b(@NotNull TeamInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "originData");
        this.a = r3;
        Long r0 = r3.initiator;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.initiator");
        this.b = r0.longValue();
        List<UserInfo> r1 = r3.userInfos;
        Intrinsics.checkNotNullExpressionValue(r1, "originData.userInfos");
        this.c = g(r1);
        Boolean r2 = r3.hasJoined;
        Intrinsics.checkNotNullExpressionValue(r2, "originData.hasJoined");
        this.d = r2.booleanValue();
        Boolean r4 = r3.isDisable;
        Intrinsics.checkNotNullExpressionValue(r4, "originData.isDisable");
        this.e = r4.booleanValue();
    }

    private final List<UserInfo> g(List<UserInfo> r6) {
        List<UserInfo> r0 = r.X0(r6);
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        i r2 = (i) r1.U(i.class);
        if (r2 == null) goto L7;
        GameInfo r3 = r2.getGameInfoByGid(this.a.gameInfo.gameID);
    L8:
        boolean r4 = false;
        d.b(com.yy.appbase.extensions.b.a(this), "userInfo:" + r6, new Object[0]);
        if (r3 != null) goto L11;
    L13:
        boolean r5 = false;
    L14:
        if (r5 == true) goto L21;
        if (r3 != null) goto L17;
    L19:
        if (r4 == true) goto L21;
    L23:
        return r0;
    L17:
        if (r3.getGameMode() != 7) goto L19;
        r4 = true;
    L21:
        if ((true ^ r0.isEmpty()) == false) goto L23;
        int r7 = r0.size() / 2;
        UserInfo r8 = new UserInfo.Builder().uid(-1L).build();
        Intrinsics.checkNotNullExpressionValue(r8, "Builder().uid(-1).build()");
        r0.add(r7, r8);
        goto L23
    L11:
        if (r3.getGameMode() != 1) goto L13;
        r5 = true;
    L7:
        r3 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.bean.x1
    @NotNull
    public String a() {
        String r0 = this.a.teamID;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.teamID");
        return r0;
    }

    public final int b() {
        Integer r0 = this.a.gameInfo.gameMode;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.gameInfo.gameMode");
        return r0.intValue();
    }

    public final boolean c() {
        return this.d;
    }

    public final long d() {
        return this.b;
    }

    public int e() {
        Integer r0 = this.a.tableNum;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.tableNum");
        return r0.intValue();
    }

    @NotNull
    public final List<UserInfo> f() {
        return this.c;
    }

    public final void h(boolean r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.channel.base.bean.x1
    @NotNull
    public String z() {
        String r0 = this.a.gameInfo.gameID;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.gameInfo.gameID");
        return r0;
    }
}
