package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.entity;

import com.yy.hiyo.channel.base.bean.x1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.teamBattle.ChallengeInfo;
import net.ihago.channel.srv.teamBattle.UserInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements x1 {

    @NotNull
    private final ChallengeInfo a;
    private long b;
    private int c;

    @NotNull
    private UserInfo d;
    private final int e;
    private boolean f;
    private boolean g;
    private int h;

    @NotNull
    private UserInfo i;

    public a(@NotNull ChallengeInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "originData");
        this.a = r3;
        Long r0 = r3.defenderUid;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.defenderUid");
        this.b = r0.longValue();
        Integer r1 = r3.winstreak;
        Intrinsics.checkNotNullExpressionValue(r1, "originData.winstreak");
        this.c = r1.intValue();
        UserInfo r2 = r3.userInfo;
        Intrinsics.checkNotNullExpressionValue(r2, "originData.userInfo");
        this.d = r2;
        Integer r4 = r3.winstreakAll;
        Intrinsics.checkNotNullExpressionValue(r4, "originData.winstreakAll");
        this.e = r4.intValue();
        Boolean r5 = r3.isDisable;
        Intrinsics.checkNotNullExpressionValue(r5, "originData.isDisable");
        this.f = r5.booleanValue();
        Boolean r6 = r3.isDisable;
        Intrinsics.checkNotNullExpressionValue(r6, "originData.isDisable");
        this.g = r6.booleanValue();
        Integer r7 = r3.started;
        Intrinsics.checkNotNullExpressionValue(r7, "originData.started");
        this.h = r7.intValue();
        UserInfo r8 = r3.fUserInfo;
        Intrinsics.checkNotNullExpressionValue(r8, "originData.fUserInfo");
        this.i = r8;
    }

    @Override // com.yy.hiyo.channel.base.bean.x1
    @NotNull
    public String a() {
        String r0 = this.a.teamID;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.teamID");
        return r0;
    }

    @NotNull
    public final UserInfo b() {
        return this.i;
    }

    public final long c() {
        return this.b;
    }

    public final int d() {
        return this.h;
    }

    public int e() {
        Integer r0 = this.a.tableNum;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.tableNum");
        return r0.intValue();
    }

    @NotNull
    public final UserInfo f() {
        return this.d;
    }

    public final int g() {
        return this.c;
    }

    public final int h() {
        return this.e;
    }

    @Override // com.yy.hiyo.channel.base.bean.x1
    @NotNull
    public String z() {
        String r0 = this.a.gameInfo.gameID;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.gameInfo.gameID");
        return r0;
    }
}
