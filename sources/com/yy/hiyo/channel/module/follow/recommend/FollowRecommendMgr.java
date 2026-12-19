package com.yy.hiyo.channel.module.follow.recommend;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.b4;
import com.yy.appbase.unifyconfig.config.g4;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FollowRecommendMgr {

    @NotNull
    private static final a a = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public FollowRecommendMgr() {
    }

    private final void a(final Function1<? super Integer, Unit> r9) {
        int r2 = (int) ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Eq(com.yy.appbase.account.b.n()).getFollowNum();
        if (r2 == (-1)) goto L5;
        r9.invoke(Integer.valueOf(r2));
        return;
    L5:
        com.yy.hiyo.relation.base.a.C2277a.d((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class), com.yy.appbase.account.b.n(), new FollowRecommendMgr$getFollowNum$1(r9), null, 4, null);
    }

    public final void b(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.CHANNEL_ID);
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        final j r7 = ((l) ServiceManagerProxy.getService(l.class)).tm(r6);
        int r0 = r7.R2().yf().mode;
        if (ChannelDefine.a(r0) == false) goto L8;
        return;
    L8:
        if (ChannelDefine.b(r0) == false) goto L10;
        return;
    L10:
        if (ChannelDefine.k(r0) == false) goto L12;
        return;
    L12:
        if (ChannelDefine.n(r0) == true) goto L27;
        EnterParam r1 = r7.v();
        if (r1 == null) goto L17;
        long r2 = r1.enterStartTime;
    L19:
        if ((System.currentTimeMillis() - r2) >= b4.b.a()) goto L22;
        m.l("FollowRecommendMgr", "房间停留时长不满足", new Object[0]);
        return;
    L22:
        a(new FollowRecommendMgr$showPanel$1(r7));
        return;
    L17:
        r2 = System.currentTimeMillis();
        goto L19
    }

    public final void c(@NotNull final String r8) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        if (p1.k(r8, "gupai_yn_dl") == true) goto L11;
        if (p1.k(r8, "ludoduliyouxi_yn") == true) goto L11;
        if (p1.k(r8, "dafuweng_yn_dl") == true) goto L11;
        m.l("FollowRecommendMgr", "非多人游戏", new Object[0]);
        return;
    L11:
        if (s1.r(d1.n("key_last_game_eixt_recommend_show", 0), System.currentTimeMillis()) == true) goto L13;
        d1.w("key_game_eixt_recommend_show_times", 0);
    L13:
        int r0 = d1.l("key_game_eixt_recommend_show_times", 0);
        if (r0 < g4.b.c()) goto L17;
        m.l("FollowRecommendMgr", "今日已展示" + r0 + 27425, new Object[0]);
        return;
    L17:
        a(new FollowRecommendMgr$showPanelAfterExitGame$1(r8));
    }
}
