package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.match;

import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.core.d;
import com.yy.base.event.fw.FWEventActionKey;
import com.yy.base.event.fw.FWEventAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.game.GamePlayPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.InteractiveGameContext;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.RoomState;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.UtilsKt;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.c;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.j;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.interactivegamematch.AcceptNotify;
import net.ihago.ymicro.api.interactivegamematch.InviteNotify;
import net.ihago.ymicro.api.interactivegamematch.MatchNotify;
import net.ihago.ymicro.api.interactivegamematch.NotifyUri;
import net.ihago.ymicro.api.interactivegamematch.RandomMatchNotify;
import net.ihago.ymicro.api.interactivegamematch.ReplyinvitationCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WorldFightingMatchPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, InteractiveGameContext> {

    @NotNull
    private final String h;

    @NotNull
    private final b i;

    @NotNull
    private final j.a<MatchNotify> j;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NotifyUri.values().length];
            r0[NotifyUri.ENU_ACCEPT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[NotifyUri.ENU_REJECT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[NotifyUri.ENU_RANDOM_MATCH_OK.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class b extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ WorldFightingMatchPresenter a;

        b(WorldFightingMatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(@Nullable com.yy.hiyo.game.service.bean.j r1, int r2, @Nullable DefaultWindow r3) {
            super.onLoadGameFinish(r1, r2, r3);
            WorldFightingMatchPresenter.kf(this.a, r2);
        }
    }

    public WorldFightingMatchPresenter() {
        this.h = "WorldFightingMatchPresenter";
        this.i = new b(this);
        this.j = new com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.match.a(this);
    }

    public static /* synthetic */ void jf(WorldFightingMatchPresenter r0, MatchNotify r1) {
        lf(r0, r1);
    }

    public static final /* synthetic */ void kf(WorldFightingMatchPresenter r0, int r1) {
        r0.tf(r1);
    }

    private static final void lf(WorldFightingMatchPresenter r1, MatchNotify r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        r1.uf(r2);
    }

    private final void pf(RandomMatchNotify r6) {
        m.l(this.h, "notifyGameRandomMatchSuccess " + com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.match.b.b(r6), new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        Boolean r0 = r6.match_ok;
        Intrinsics.checkNotNullExpressionValue(r0, "randomMatchNotify.match_ok");
        if (r0.booleanValue() == false) goto L8;
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("type", 2);
        Long r2 = r6.red_team_uid;
        Intrinsics.checkNotNullExpressionValue(r2, "randomMatchNotify.red_team_uid");
        r1.put("ownUid", r2.longValue());
        Long r3 = r6.blue_team_uid;
        Intrinsics.checkNotNullExpressionValue(r3, "randomMatchNotify.blue_team_uid");
        r1.put("opponentUid", r3.longValue());
        r1.put("ownRoomId", r6.red_team_cid);
        r1.put("opponentRoomId", r6.blue_team_cid);
        Long r7 = r6.red_team_uid;
        Intrinsics.checkNotNullExpressionValue(r7, "randomMatchNotify.red_team_uid");
        r1.put("controllerUid", r7.longValue());
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.WorldFightingMatchSuccess, r1.toString());
        return;
    L8:
        mf(2, -1);
    }

    private final void qf(InviteNotify r6) {
        m.l(this.h, "notifyInviteeMatchSuccess " + UtilsKt.g(r6), new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("type", 1);
        Long r1 = r6.invitee;
        Intrinsics.checkNotNullExpressionValue(r1, "inviteNotify.invitee");
        r0.put("ownUid", r1.longValue());
        Long r2 = r6.inviter;
        Intrinsics.checkNotNullExpressionValue(r2, "inviteNotify.inviter");
        r0.put("opponentUid", r2.longValue());
        r0.put("ownRoomId", e());
        String r3 = r6.inviter_cid;
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        r0.put("opponentRoomId", r3);
        Long r7 = r6.inviter;
        Intrinsics.checkNotNullExpressionValue(r7, "inviteNotify.inviter");
        r0.put("controllerUid", r7.longValue());
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.WorldFightingMatchSuccess, r0.toString());
    }

    private final void rf(AcceptNotify r6) {
        m.l(this.h, "notifyInviterMatchSuccess " + com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.match.b.a(r6), new Object[0]);
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("type", 1);
        Long r1 = r6.inviter;
        Intrinsics.checkNotNullExpressionValue(r1, "acceptNotify.inviter");
        r0.put("ownUid", r1.longValue());
        Long r2 = r6.invitee;
        Intrinsics.checkNotNullExpressionValue(r2, "acceptNotify.invitee");
        r0.put("opponentUid", r2.longValue());
        r0.put("ownRoomId", e());
        String r3 = r6.invitee_cid;
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        r0.put("opponentRoomId", r3);
        Long r7 = r6.inviter;
        Intrinsics.checkNotNullExpressionValue(r7, "acceptNotify.inviter");
        r0.put("controllerUid", r7.longValue());
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.WorldFightingMatchSuccess, r0.toString());
    }

    private final void tf(int r15) {
        c r1 = ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().getSendAcceptInviteEvent();
        if (r1 != null) goto L6;
        return;
    L6:
        if (r15 != 0) goto L8;
        com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b r5 = (com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class);
        Long r16 = r1.a().inviter;
        Intrinsics.checkNotNullExpressionValue(r16, "acceptInviteEvent.notify.inviter");
        long r6 = r16.longValue();
        String r8 = r1.a().invite_id;
        Intrinsics.checkNotNullExpressionValue(r8, "acceptInviteEvent.notify.invite_id");
        String r9 = r1.a().gid;
        Intrinsics.checkNotNullExpressionValue(r9, "acceptInviteEvent.notify.gid");
        com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.a.a(r5, r6, r8, r9, e(), null, 16, null);
        return;
    L8:
        com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b r7 = (com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class);
        Long r17 = r1.a().inviter;
        Intrinsics.checkNotNullExpressionValue(r17, "acceptInviteEvent.notify.inviter");
        long r10 = r17.longValue();
        String r11 = r1.a().invite_id;
        Intrinsics.checkNotNullExpressionValue(r11, "acceptInviteEvent.notify.invite_id");
        String r12 = r1.a().gid;
        Intrinsics.checkNotNullExpressionValue(r12, "acceptInviteEvent.notify.gid");
        r7.oL(r10, r11, r12, ReplyinvitationCode.ERIC_REFUSE_BY_SYSTEM.getValue());
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().setSendAcceptInviteEvent(null);
    }

    private final void uf(MatchNotify r15) {
        List<Integer> r0 = r15.uris;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uris");
        Iterator<T> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L32;
        Integer r2 = (Integer) r1.next();
        Intrinsics.checkNotNullExpressionValue(r2, "uri");
        NotifyUri r3 = NotifyUri.fromValue(r2.intValue());
        if (r3 != null) goto L8;
        int r4 = -1;
    L10:
        if (r4 != 1) goto L12;
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().getPlayInfo().g(RoomState.Ready);
        AcceptNotify r5 = r15.accept;
        Intrinsics.checkNotNullExpressionValue(r5, "notify.accept");
        rf(r5);
        goto L4
    L12:
        if (r4 != 2) goto L14;
        Integer r6 = r15.reject.code;
        if (r6 == null) goto L24;
        if (r6.intValue() != 5) goto L24;
        int r7 = R.string.tips_world_fighting_invite_failed_gaming_other_plugin;
    L30:
        ToastUtils.r(x0.k(r7));
        mf(1, -1);
    L24:
        if (r6 != null) goto L27;
    L29:
        r7 = R.string.tips_world_fighting_invite_failed_unknown;
        goto L30
    L27:
        if (r6.intValue() != 6) goto L29;
        r7 = R.string.tips_world_fighting_invite_failed_gaming;
        goto L30
    L14:
        if (r4 != 3) goto L15;
        RandomMatchNotify r8 = r15.random_match;
        Intrinsics.checkNotNullExpressionValue(r8, "notify.random_match");
        pf(r8);
        goto L4
    L15:
        String r9 = this.h;
        StringBuilder r10 = new StringBuilder();
        r10.append("onReceiveMatchNotify 不处理 uri: ");
        List<Integer> r11 = r15.uris;
        Intrinsics.checkNotNullExpressionValue(r11, "notify.uris");
        r10.append(r.r0(r11, null, null, null, 0, null, null, 63, null));
        m.w(r9, r10.toString(), new Object[0]);
        goto L4
    L8:
        r4 = a.a[r3.ordinal()];
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        sf((InteractiveGameContext) r1);
    }

    public final void mf(int r3, int r4) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("code", r4);
        r0.put("type", r3);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.WorldFightingMatchFail, r0.toString());
    }

    public final void nf(int r3) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("type", r3);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).hd(AppNotifyGameDefine.WorldFightingMatchStart, r0.toString());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).unRegisterGameLifecycle(this.i);
        com.yy.base.event.fw.b.c(this);
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).gL().b(this.j);
        super.onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        sf((InteractiveGameContext) r1);
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_WorldFightingReceiveInvite)
    public final void onReceiveInvite(@NotNull d r3) {
        Intrinsics.checkNotNullParameter(r3, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        c r1 = ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().getSendAcceptInviteEvent();
        if (r1 != null) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.b();
        if (r4 != null) goto L9;
        r4 = Boolean.FALSE;
    L9:
        if (r4.booleanValue() == false) goto L11;
        qf(r1.a());
    L12:
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).M().setSendAcceptInviteEvent(null);
        return;
    L11:
        mf(1, -1);
        goto L12
    }

    @FWEventAnnotation(name = FWEventActionKey.FWAction_On_WorldFightingSendInvite)
    public final void onSendInvite(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Boolean r3 = (Boolean) r2.b();
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.booleanValue() == false) goto L8;
        nf(1);
        return;
    L8:
        mf(1, -1);
    }

    public void sf(@NotNull InteractiveGameContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        ((GamePlayPresenter) getPresenter(GamePlayPresenter.class)).registerGameLifecycle(this.i);
        com.yy.base.event.fw.b.b(this);
        ((com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class)).gL().a(this.j);
    }
}
