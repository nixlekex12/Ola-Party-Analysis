package com.yy.hiyo.gamelist.home.adapter.item.follower;

import com.yy.appbase.growth.m;
import com.yy.hiyo.channel.module.recommend.base.bean.i;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.data.parse.j0;
import com.yy.hiyo.gamelist.home.data.t;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FollowerOnlineModuleParser extends com.yy.hiyo.gamelist.home.data.parse.a {

    @NotNull
    private final String b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public FollowerOnlineModuleParser(@NotNull j0 r2) {
        Intrinsics.checkNotNullParameter(r2, "mainParser");
        super(r2);
        this.b = "FollowerOnlineModuleParser";
        this.c = k.b(new FollowerOnlineModuleParser$mModuleData$2(this));
        this.d = k.b(new FollowerOnlineModuleParser$mCallback$2(this));
    }

    public static final /* synthetic */ m e(FollowerOnlineModuleParser r0) {
        return r0.h();
    }

    public static final /* synthetic */ FollowerOnlineModuleData f(FollowerOnlineModuleParser r0) {
        return r0.i();
    }

    public static final /* synthetic */ FollowerOnlineItemData g(FollowerOnlineModuleParser r0, i r1, int r2) {
        return r0.j(r1, r2);
    }

    private final m h() {
        return (m) this.d.getValue();
    }

    private final FollowerOnlineModuleData i() {
        return (FollowerOnlineModuleData) this.c.getValue();
    }

    private final FollowerOnlineItemData j(i r4, int r5) {
        FollowerOnlineItemData r0 = new FollowerOnlineItemData();
        r0.itemId = r4.b();
        r0.contentId = r4.b();
        r0.roomId = r4.b();
        r0.setFollowerUid(r4.i());
        r0.setFollowerAvatar(r4.a());
        r0.setFollowerNick(r4.d());
        r0.setOnSeat(r4.e());
        r0.name = r4.c();
        r0.playNum = r4.g();
        r0.ownerUid = r4.f();
        r0.pluginType = r4.h();
        r0.setFriend(r4.j());
        r0.moduleRow = 0;
        r0.moduleColumn = r5;
        r0.moduleData = i();
        return r0;
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    @Nullable
    public AModuleData b(@NotNull Map<Long, t> r3, @NotNull TabStatic r4, @NotNull Tab r5) {
        Intrinsics.checkNotNullParameter(r3, "gameStaticMap");
        Intrinsics.checkNotNullParameter(r4, "tabStatic");
        Intrinsics.checkNotNullParameter(r5, "tab");
        i().setMaxCount((int) r4.MaxColumn.longValue());
        d().b(i(), r4, r5);
        return i();
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.k0
    public boolean c(@NotNull Tab r2, @NotNull TabStatic r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "tabStatic");
        if (r3.TabType != TabTypeEnum.TabFriendInRoom) goto L5;
        return true;
    L5:
        return false;
    }
}
