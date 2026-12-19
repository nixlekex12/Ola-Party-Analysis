package com.yy.hiyo.component.publicscreen.biz;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.component.publicscreen.msg.AvatarContentMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowBackMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowThanksMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowUserMsg;
import com.yy.hiyo.relation.base.RelationModuleData;
import java.util.LinkedHashMap;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class FollowMsgController extends k {

    @Nullable
    private e a;

    @NotNull
    private final j b;

    public FollowMsgController(@Nullable m r1) {
        super(r1);
        this.b = kotlin.k.b(new FollowMsgController$binder$2(this));
    }

    public static final /* synthetic */ void tO(FollowMsgController r0, boolean r1, long r2, e r4) {
        r0.xO(r1, r2, r4);
    }

    private final void uO(String r1, com.yy.hiyo.channel.base.service.j r2, long r3, e r5) {
        if (r2 != null) goto L4;
    L6:
        FollowThanksMsg r4 = com.yy.hiyo.component.publicscreen.j.n(r3);
        r4.setMsgState(1);
        Intrinsics.checkNotNullExpressionValue(r4, "thxMsg");
        r5.a(r4);
        return;
    L4:
        if (r2.R2().yf().isVideoMode() == false) goto L6;
    }

    private final com.yy.base.event.kvo.helper.a vO() {
        return (com.yy.base.event.kvo.helper.a) this.b.getValue();
    }

    private final void xO(boolean r8, long r9, e r11) {
        com.yy.hiyo.channel.base.service.j r0 = r11.getChannel();
        if (r0 == null) goto L5;
        String r1 = r0.e();
    L6:
        String r2 = r1;
        if (r8 == false) goto L15;
        RoomTrack.INSTANCE.reportFollowGuideSuccShow(r2, String.valueOf(r9));
        com.yy.hiyo.channel.base.service.j r3 = r11.getChannel();
        com.yy.hiyo.channel.base.service.j r10 = r11.getChannel();
        if (r10 == null) goto L17;
        com.yy.hiyo.channel.base.service.plugin.a r12 = r10.R2();
        if (r12 != null) goto L13;
        return;
    L13:
        if (r12.yf() == null) goto L19;
        uO(r2, r3, r9, r11);
        return;
    L19:
        return;
    L17:
        return;
    L15:
        RoomTrack.INSTANCE.reportFollowGuideFailShow(r2, String.valueOf(r9));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void destroy() {
        super.destroy();
        this.a = null;
        vO().a();
    }

    @KvoMethodAnnotation(name = "relationChangeNotify", sourceClass = RelationModuleData.class, thread = 1)
    public final void onRelationChanged(@NotNull com.yy.base.event.kvo.b r20) {
        Intrinsics.checkNotNullParameter(r20, "eventIntent");
        if (r20.i() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.relation.base.b r1 = (com.yy.hiyo.relation.base.b) r20.o();
        if (r1 != null) goto L8;
        return;
    L8:
        long r2 = r1.b();
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "uid: " + r2 + " , isFollow: " + r1.c(), new Object[0]);
        if (r1.c() == true) goto L11;
        return;
    L11:
        if (r1.d() == false) goto L81;
        e r4 = this.a;
        String r6 = null;
        if (r4 == null) goto L18;
        com.yy.hiyo.channel.base.service.j r5 = r4.getChannel();
        if (r5 == null) goto L18;
        String r7 = r5.e();
    L20:
        if (r7 != null) goto L22;
    L25:
        boolean r8 = true;
    L26:
        if (r8 == false) goto L28;
        return;
    L28:
        e r9 = this.a;
        if (r9 == null) goto L73;
        com.yy.hiyo.channel.base.service.j r10 = r9.getChannel();
        if (r10 == null) goto L74;
        com.yy.hiyo.channel.base.service.plugin.a r11 = r10.R2();
        if (r11 == null) goto L75;
        ChannelPluginData r12 = r11.yf();
        if (r12 == null) goto L76;
        int r13 = r12.mode;
        if (ChannelDefine.n(r13) == false) goto L60;
        UserInfoKS r14 = ((g0) getServiceManager().U(g0.class)).u3(r2);
        Intrinsics.checkNotNullExpressionValue(r14, "serviceManager.getServic…ss.java).getUserInfo(uid)");
        String r15 = x0.l(R.string.short_tips_fans, new Object[]{r14.nick});
        e r16 = this.a;
        if (r16 == null) goto L43;
        com.yy.hiyo.channel.base.service.j r17 = r16.getChannel();
        if (r17 == null) goto L43;
        r6 = r17.e();
    L43:
        if (r6 != null) goto L45;
        r6 = "";
    L45:
        String r18 = r6;
        e r19 = this.a;
        if (r19 == null) goto L52;
        com.yy.hiyo.channel.base.service.j r21 = r19.getChannel();
        if (r21 == null) goto L52;
        d1 r22 = r21.t3();
        if (r22 == null) goto L52;
        int r110 = r22.d4();
    L53:
        AvatarContentMsg r23 = com.yy.hiyo.component.publicscreen.j.w(r18, r15, r110, r14.uid, r14.avatar, 1);
        r23.setMsgState(1);
        e r24 = this.a;
        if (r24 == null) goto L56;
        Intrinsics.checkNotNullExpressionValue(r23, "thxMsg");
        r24.b(r23);
    L56:
        e r25 = this.a;
        if (r25 == null) goto L60;
        Intrinsics.checkNotNullExpressionValue(r23, "thxMsg");
        r25.a(r23);
    L52:
        r110 = 0;
    L60:
        if (ChannelDefine.a(r13) == false) goto L62;
        return;
    L62:
        if (ChannelDefine.k(r13) == false) goto L64;
        return;
    L64:
        if (ChannelDefine.n(r13) == false) goto L66;
        return;
    L66:
        if (ChannelDefine.b(r13) == true) goto L82;
        FollowBackMsg r3 = com.yy.hiyo.component.publicscreen.j.k(r2, r1.a());
        r3.setMsgState(1);
        e r26 = this.a;
        if (r26 == null) goto L80;
        Intrinsics.checkNotNullExpressionValue(r3, "followBackMsg");
        r26.a(r3);
        return;
    L80:
        return;
    L82:
        return;
    L76:
        return;
    L75:
        return;
    L74:
        return;
    L73:
        return;
    L22:
        if (kotlin.text.h.C(r7) == true) goto L25;
        r8 = false;
    L18:
        r7 = null;
        goto L20
    }

    public final void wO(@NotNull FollowUserMsg r13, @NotNull final e r14) {
        Intrinsics.checkNotNullParameter(r13, "item");
        Intrinsics.checkNotNullParameter(r14, "callback");
        com.yy.hiyo.channel.base.service.j r0 = r14.getChannel();
        EnterParam r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.e();
    L6:
        Long r3 = r13.getFollowUid();
        if (r3 == null) goto L9;
        long r4 = r3.longValue();
    L10:
        String r5 = String.valueOf(r4);
        RoomTrack r6 = RoomTrack.INSTANCE;
        r6.reportFollowGuideClick(r2, r5);
        LinkedHashMap r7 = new LinkedHashMap();
        com.yy.hiyo.channel.base.service.j r8 = r14.getChannel();
        if (r8 == null) goto L15;
        EnterParam r9 = r8.v();
        if (r9 == null) goto L15;
        h1 r10 = (h1) r9.getExtra("from_recommend_info", null);
    L17:
        if (r10 == null) goto L19;
        r7.put("token", r10.a());
    L79:
        com.yy.hiyo.channel.base.hiido.b.h(r4, r2, 12, r7);
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L83;
        ToastUtils.l(this.mContext, R.string.check_network_and_retry);
        com.yy.base.featurelog.d.b("FTVoiceRoomFollow", "onFollow not network", new Object[0]);
        r6.reportFollowGuideFailShow(r2, r5);
        return;
    L83:
        r13.setEnableClick(false);
        Long r15 = r13.getFollowUid();
        if (r15 == null) goto L87;
        final long r11 = r15.longValue();
        ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).Bd(r11, com.yy.hiyo.relation.base.follow.c.a.b(String.valueOf(12)), new FollowMsgController$onFollowClick$1(this, r11, r14), new FollowMsgController$onFollowClick$2(this, r11, r14));
        return;
    L87:
        return;
    L19:
        com.yy.hiyo.channel.base.service.j r12 = r14.getChannel();
        if (r12 == null) goto L26;
        EnterParam r16 = r12.v();
        if (r16 == null) goto L26;
        if (r16.matchedUid != r4) goto L26;
        boolean r17 = true;
    L27:
        if (r17 == false) goto L79;
        com.yy.hiyo.channel.base.service.j r18 = r14.getChannel();
        if (r18 == null) goto L33;
        EnterParam r19 = r18.v();
        if (r19 == null) goto L33;
        String r20 = r19.postId;
    L35:
        if (r.e(r20) == true) goto L79;
        com.yy.hiyo.channel.base.service.j r21 = r14.getChannel();
        if (r21 == null) goto L41;
        EnterParam r22 = r21.v();
        if (r22 == null) goto L41;
        String r23 = r22.postToken;
    L43:
        if (r.e(r23) == true) goto L49;
        com.yy.hiyo.channel.base.service.j r24 = r14.getChannel();
        if (r24 == null) goto L47;
        EnterParam r25 = r24.v();
    L48:
        Intrinsics.e(r25);
        String r26 = r25.postToken;
        Intrinsics.checkNotNullExpressionValue(r26, "callback.getChannel()?.enterParam!!.postToken");
        r7.put("token", r26);
        goto L49
    L47:
        r25 = null;
    L49:
        com.yy.hiyo.channel.base.service.j r27 = r14.getChannel();
        if (r27 == null) goto L54;
        EnterParam r28 = r27.v();
        if (r28 == null) goto L54;
        String r29 = r28.postId;
    L56:
        if (r.e(r29) == true) goto L62;
        com.yy.hiyo.channel.base.service.j r30 = r14.getChannel();
        if (r30 == null) goto L60;
        EnterParam r31 = r30.v();
    L61:
        Intrinsics.e(r31);
        String r32 = r31.postId;
        Intrinsics.checkNotNullExpressionValue(r32, "callback.getChannel()?.enterParam!!.postId");
        r7.put("post_id", r32);
        goto L62
    L60:
        r31 = null;
    L62:
        com.yy.hiyo.channel.base.service.j r33 = r14.getChannel();
        if (r33 == null) goto L67;
        EnterParam r34 = r33.v();
        if (r34 == null) goto L67;
        String r35 = r34.postPageSource;
    L69:
        if (r.e(r35) == true) goto L75;
        com.yy.hiyo.channel.base.service.j r36 = r14.getChannel();
        if (r36 == null) goto L73;
        EnterParam r37 = r36.v();
    L74:
        Intrinsics.e(r37);
        String r38 = r37.postPageSource;
        Intrinsics.checkNotNullExpressionValue(r38, "callback.getChannel()?.enterParam!!.postPageSource");
        r7.put("post_pg_source", r38);
        goto L75
    L73:
        r37 = null;
    L75:
        com.yy.hiyo.channel.base.service.j r39 = r14.getChannel();
        if (r39 == null) goto L78;
        r1 = r39.v();
    L78:
        Intrinsics.e(r1);
        r7.put("send_post_uid", String.valueOf(r1.matchedUid));
    L67:
        r35 = null;
    L54:
        r29 = null;
    L41:
        r23 = null;
    L33:
        r20 = null;
    L26:
        r17 = false;
    L15:
        r10 = null;
        goto L17
    L9:
        r4 = 0;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    public final void yO(@NotNull e r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r3;
        com.yy.base.featurelog.d.b("FTVoiceRoomChat", "observerFollowNotify", new Object[0]);
        vO().a();
        vO().d(((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).M());
    }
}
