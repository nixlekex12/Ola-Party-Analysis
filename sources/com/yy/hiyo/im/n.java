package com.yy.hiyo.im;

import android.text.TextUtils;
import android.util.Pair;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.im.GameMessageModel;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.k0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.im.base.FeedbackBean;
import com.yy.hiyo.im.base.MsgContentCreator;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import ikxd.msg.MsgInnerType;
import ikxd.msg.MsgType;
import ikxd.msg.PushPayloadType;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class n {

    @NotNull
    public static final n a = null;

    @Nullable
    private static Map<Long, Long> b;

    public static final class a extends com.google.gson.reflect.a<Map<Long, Long>> {
        a() {
        }
    }

    static {
        a = new n();
    }

    private n() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ImMessageDBBean E(n r19, String r20, String r21, double r22, long r24, long r26, int r28, String r29, String r30, boolean r31, Integer r32, String r33, int r34, Map r35, int r36, Object r37) {
        if ((r36 & 512) == 0) goto L5;
        Integer r15 = 0;
    L7:
        if ((r36 & Segment.SHARE_MINIMUM) == 0) goto L9;
        String r16 = null;
    L11:
        if ((r36 & 4096) == 0) goto L13;
        Map r18 = null;
    L15:
        return r19.C(r20, r21, r22, r24, r26, r28, r29, r30, r31, r15, r16, r34, r18);
    L13:
        r18 = r35;
        goto L15
    L9:
        r16 = r33;
        goto L11
    L5:
        r15 = r32;
        goto L7
    }

    public static /* synthetic */ Pair H(n r22, long r23, String r25, String r26, String r27, String r28, String r29, String r30, String r31, int r32, boolean r33, String r34, int r35, String r36, boolean r37, String r38, String r39, String r40, String r41, int r42, Object r43) {
        if ((r42 & 32768) == 0) goto L5;
        String r19 = "";
    L7:
        if ((r42 & 65536) == 0) goto L9;
        String r20 = "";
    L11:
        if ((r42 & 131072) == 0) goto L13;
        String r21 = "";
    L15:
        return r22.G(r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r19, r20, r21);
    L13:
        r21 = r41;
        goto L15
    L9:
        r20 = r40;
        goto L11
    L5:
        r19 = r39;
        goto L7
    }

    public static /* synthetic */ Pair K(n r9, String r10, long r11, String r13, String r14, h r15, boolean r16, int r17, Object r18) {
        if ((r17 & 16) == 0) goto L5;
        h r7 = null;
    L7:
        if ((r17 & 32) == 0) goto L9;
        boolean r8 = false;
    L11:
        return r9.J(r10, r11, r13, r14, r7, r8);
    L9:
        r8 = r16;
        goto L11
    L5:
        r7 = r15;
        goto L7
    }

    private final String i() {
        long r0 = com.yy.appbase.account.b.n();
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L7;
        g0 r3 = (g0) r2.U(g0.class);
        if (r3 == null) goto L7;
        UserInfoKS r1 = r3.u3(r0);
    L8:
        if (r1 != null) goto L10;
    L17:
        return ":";
    L10:
        if (r1.ver <= 0) goto L17;
        String r4 = r1.nick;
        Intrinsics.checkNotNullExpressionValue(r4, "myUserInfo.nick");
        if (TextUtils.isEmpty(r4) == true) goto L19;
        if (r4.length() <= 7) goto L19;
        StringBuilder r5 = new StringBuilder();
        String r6 = r4.substring(0, 7);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        r5.append(r6);
        r5.append("...");
        r4 = r5.toString();
    L19:
        return r4 + ':';
    L7:
        r1 = null;
        goto L8
    }

    private final String j() {
        long r0 = com.yy.appbase.account.b.n();
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L7;
        g0 r3 = (g0) r2.U(g0.class);
        if (r3 == null) goto L7;
        UserInfoKS r1 = r3.u3(r0);
    L8:
        String r4 = x0.k(R.string.hago_app_name);
        if (r1 != null) goto L11;
    L15:
        Intrinsics.checkNotNullExpressionValue(r4, "name");
        return r4;
    L11:
        if (r1.ver <= 0) goto L15;
        String r5 = r1.nick;
        Intrinsics.checkNotNullExpressionValue(r5, "myUserInfo.nick");
        if (TextUtils.isEmpty(r5) == true) goto L15;
        r4 = r5;
    L7:
        r1 = null;
        goto L8
    }

    private final ImMessageDBBean r(long r5, GameMessageModel r7) {
        ImMessageDBBean r6 = com.yy.hiyo.im.base.data.f.F().j(r5).z0(r5).y0(true).B0(v.e(com.yy.appbase.account.b.n(), r7.getToUserId())).K0(com.yy.appbase.account.b.n()).l(6).I0(r7.getToUserId()).m(r7).g();
        z.i().l(y.b(q.a, r6));
        return r6;
    }

    public static /* synthetic */ Pair w(n r18, String r19, String r20, boolean r21, String r22, long r23, String r25, String r26, int r27, int r28, int r29, String r30, int r31, boolean r32, h r33, boolean r34, int r35, Object r36) {
        if ((r35 & 16384) == 0) goto L5;
        boolean r17 = false;
    L7:
        return r18.v(r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r17);
    L5:
        r17 = r34;
        goto L7
    }

    @Nullable
    public final com.yy.hiyo.im.base.m A(@Nullable GameMessageModel r2) {
        return B(r2, false);
    }

    @Nullable
    public final com.yy.hiyo.im.base.m B(@Nullable GameMessageModel r21, boolean r22) {
        if (r21 != null) goto L6;
        return null;
    L6:
        String r2 = v.e(r21.getToUserId(), com.yy.appbase.account.b.n());
        int r3 = r21.getType();
        JSONObject r4 = com.yy.base.utils.json.a.e();
        r4.put("gameId", r21.getGameId());     // Catch: JSONException -> L16
        r4.put("toUserId", r21.getToUserId());     // Catch: JSONException -> L16
        r4.put("fromUserId", com.yy.appbase.account.b.n());     // Catch: JSONException -> L16
        r4.put("inviteType", r21.getInviteType());     // Catch: JSONException -> L16
        r4.put("version", VersionUtils.a.f());     // Catch: JSONException -> L16
        r4.put("coinGradeType", r21.getCoinGradeType());     // Catch: JSONException -> L16
        r4.put("gameVersion", r21.getGameVersion());     // Catch: JSONException -> L16
        r4.put("inviteTime", com.yy.hiyo.im.base.t.a());     // Catch: JSONException -> L16
        if (r21.isFromTeamInvite() == false) goto L10;
        r4.put("teamId", r21.getTeamId());     // Catch: JSONException -> L16
        r4.put("gameTemplate", r21.getGameTemplate());     // Catch: JSONException -> L16
    L12:
        if (r21.getFrom() == 0) goto L14;
        r4.put(RemoteMessageConst.FROM, r21.getFrom());     // Catch: JSONException -> L16
    L14:
        r4.put("mInviteGameSource", r21.getImGameInviteSource());     // Catch: JSONException -> L16
    L18:
        MsgInnerType r0 = MsgInnerType.kMsgInnerPK;
        int r5 = r0.getValue();
        if (r3 == 0) goto L29;
        if (r3 == 1) goto L27;
        if (r3 != 2) goto L23;
        r5 = MsgInnerType.kMsgInnerRejectPk.getValue();
        String r1 = MsgContentCreator.Instance.initMsgRejectContent(r21.getGameId(), r4);
    L28:
        String r6 = r1;
        String r7 = "";
    L35:
        String r8 = i();
        if (r21.getInviteType() != 2) goto L38;
        String r9 = MsgContentCreator.Instance.initImPushPayload(PushPayloadType.kPushPayloadIm.getValue(), r2, com.yy.appbase.account.b.n(), r21.getInviteType(), r21.getTeamId(), r21.getGameTemplate(), r21.getGameId(), x0.k(R.string.hago_app_name), r8 + r7);
    L39:
        Intrinsics.checkNotNullExpressionValue(r9, "{\n            MsgContent…e + pkPushText)\n        }");
        return com.yy.hiyo.im.base.m.o().r(r6).z(r2).w(x0.k(R.string.hago_app_name)).A(r21.getToUserId()).u(r8 + r7).q(r5).s(MsgType.kMsgTypeUser.getValue()).v(r9).o();
    L38:
        r9 = MsgContentCreator.Instance.initImPkPushPayload(PushPayloadType.kPushPayloadIm.getValue(), r2, com.yy.appbase.account.b.n(), x0.k(R.string.hago_app_name), r8 + r7);
        goto L39
    L23:
        if (r3 == 3) goto L25;
        r7 = "";
        r6 = r7;
        goto L35
    L25:
        r5 = MsgInnerType.kMsgInnerAcceptPk.getValue();
        r1 = MsgContentCreator.Instance.initMsgAcceptContent(r21.getGameId(), r4);
        goto L28
    L27:
        r5 = MsgInnerType.kMsgInnerCancelPk.getValue();
        r1 = MsgContentCreator.Instance.initMsgCancelContent(r21.getGameId(), r4);
        goto L28
    L29:
        r5 = r0.getValue();
        r4.put("toUserName", r21.getToUserName());     // Catch: JSONException -> L32
        r4.put("gameName", r21.getGameName());     // Catch: JSONException -> L32
        r4.put("fromUserName", r21.getFromUserName());     // Catch: JSONException -> L32
        r4.put("fromUserAvatar", r21.getFromUserAvatar());     // Catch: JSONException -> L32
        r4.put("fromUserSex", r21.getFromUserSex());     // Catch: JSONException -> L32
        r4.put("isGoldGame", r21.isGoldGame());     // Catch: JSONException -> L32
        r4.put("winCount", r21.getWinCount());     // Catch: JSONException -> L32
    L34:
        String r10 = MsgContentCreator.Instance.initMsgInviteContent(r21.getGameId(), r4, r22);
        r7 = x0.l(R.string.invite_game, new Object[]{r21.getGameName()});
        Intrinsics.checkNotNullExpressionValue(r7, "getString(com.yy.base.R.…ameMessageModel.gameName)");
        r(System.currentTimeMillis(), r21);
        r6 = r10;
    L32:
        e = move-exception;
        e.printStackTrace();
        goto L34
    L10:
        r4.put("pkId", r21.getPkId());     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        goto L18
    }

    @NotNull
    public final ImMessageDBBean C(@Nullable String r9, @Nullable String r10, double r11, long r13, long r15, int r17, @Nullable String r18, @Nullable String r19, boolean r20, @Nullable Integer r21, @Nullable String r22, int r23, @Nullable Map<String, String> r24) {
        if (r20 == false) goto L5;
        long r1 = 10;
    L6:
        String r3 = v.e(r1, com.yy.appbase.account.b.n());
        long r4 = System.currentTimeMillis();
        if (r24 == null) goto L10;
        String r0 = r24.get("purchase_state");
        if (r0 == null) goto L10;
    L11:
        com.yy.hiyo.im.base.data.f r5 = com.yy.hiyo.im.base.data.f.F().K0(r1).B0(r3).E(26);
        boolean r6 = true;
        com.yy.hiyo.im.base.data.f r2 = r5.l(1).i(1).E0(0).j(r4).I0(r1).K(r13).L(r17).J(r18).z0(r4).R(r23);
        d0 r7 = d0.a;
        String r8 = x0.k(R.string.short_tip_recharge_receipt);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.short_tip_recharge_receipt)");
        String r12 = String.format(r8, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(r12, "format(format, *args)");
        com.yy.hiyo.im.base.data.f r14 = r2.k(r12).T(r10).U(r9).V(r11).M(r15).h(r19).o0(1);
        if (TextUtils.isEmpty(r0) == true) goto L14;
        r14.l0(r0);
    L14:
        if (r21 == null) goto L16;
        int r16 = r21.intValue();
    L17:
        if (r16 <= 0) goto L19;
        r14.O(String.valueOf(r21));
    L19:
        if (r22 != null) goto L21;
    L23:
        r6 = false;
    L24:
        if (r6 == false) goto L26;
        r14.J0(String.valueOf(r22));
    L26:
        ImMessageDBBean r25 = r14.g();
        Intrinsics.checkNotNullExpressionValue(r25, "messageBuilder.builder()");
        return r25;
    L21:
        if (CommonExtensionsKt.k(r22) != true) goto L23;
    L16:
        r16 = 0;
    L10:
        r0 = "";
        goto L11
    L5:
        r1 = u.a();
        goto L6
    }

    @NotNull
    public final ImMessageDBBean D(@Nullable String r12, @Nullable String r13, int r14, @Nullable Map<String, String> r15) {
        String r0 = "";
        if (r15 == null) goto L6;
        String r1 = r15.get("purchase_state");
        if (r1 == null) goto L6;
    L7:
        String r2 = "isConvert";
        if (r15 == null) goto L10;
        boolean r4 = r15.containsKey("isConvert");
    L11:
        long r5 = u.a();
        String r7 = v.e(r5, com.yy.appbase.account.b.n());
        long r8 = System.currentTimeMillis();
        com.yy.hiyo.im.base.data.f r6 = com.yy.hiyo.im.base.data.f.F().K0(r5).B0(r7).E(26).l(1).i(1).E0(0).j(r8).I0(r5).z0(r8);
        d0 r9 = d0.a;
        String r10 = x0.k(R.string.short_tip_recharge_receipt);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.short_tip_recharge_receipt)");
        String r3 = String.format(r10, Arrays.copyOf(new Object[0], 0));
        Intrinsics.checkNotNullExpressionValue(r3, "format(format, *args)");
        com.yy.hiyo.im.base.data.f r16 = r6.k(r3).T(r13).U(r12).o0(1);
        if (r4 == true) goto L15;
        r2 = "";
    L15:
        com.yy.hiyo.im.base.data.f r17 = r16.m0(r2);
        if (r15 == null) goto L21;
        String r18 = r15.get("currencyAmount");
        if (r18 == null) goto L21;
        r0 = r18;
    L21:
        com.yy.hiyo.im.base.data.f r19 = r17.i0(r0);
        if (r14 == 0) goto L25;
        r19.L(r14);
    L25:
        if (TextUtils.isEmpty(r1) == true) goto L27;
        r19.l0(r1);
    L27:
        ImMessageDBBean r110 = r19.g();
        Intrinsics.checkNotNullExpressionValue(r110, "messageBuilder.builder()");
        return r110;
    L10:
        r4 = false;
    L6:
        r1 = "";
        goto L7
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> F(long r25, @Nullable String r27, @Nullable String r28, @Nullable String r29, @Nullable String r30, @Nullable String r31, @Nullable String r32, boolean r33, @Nullable String r34, int r35) {
        String r11 = v.e(r25, com.yy.appbase.account.b.n());
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        UserInfoKS r3 = ((g0) r2.U(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r3, "getServiceManager()!!.ge…nfo(AccountUtil.getUid())");
        MsgContentCreator r4 = MsgContentCreator.Instance;
        int r14 = PushPayloadType.kPushPayloadIm.getValue();
        long r16 = com.yy.appbase.account.b.n();
        if (r3.ver > 0) goto L5;
        String r5 = x0.k(R.string.hago_app_name);
    L6:
        com.yy.hiyo.im.base.m.b r6 = com.yy.hiyo.im.base.m.o().r(r4.initMsgShareBigContent(r27, r28, r34, r29, r30, r32, r33, r31, r35)).z(r11).A(r25).v(r4.initImPushPayload(r14, r11, r16, r5, r28, x0.k(R.string.short_tips_game_tag) + r30, "", -1, "")).q((long) MsgInnerType.kMsgInnerShareBigCard.getValue()).s((long) MsgType.kMsgTypeUser.getValue());
        long r7 = System.currentTimeMillis();
        return new Pair(r6.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r11).r(r28).s(r27).f0(r30).g0(r32).w(r33).h0(r34).q(r35).y(r29).k(r31).E(53).i(1).E0(2).I0(r25).j(r7).z0(r7).g());
    L5:
        r5 = r3.nick;
        goto L6
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> G(long r32, @Nullable String r34, @Nullable String r35, @Nullable String r36, @Nullable String r37, @Nullable String r38, @Nullable String r39, @Nullable String r40, int r41, boolean r42, @Nullable String r43, int r44, @Nullable String r45, boolean r46, @Nullable String r47, @Nullable String r48, @Nullable String r49, @Nullable String r50) {
        if (r46 == false) goto L5;
        boolean r14 = false;
    L6:
        if (r46 == false) goto L8;
        int r13 = 63;
    L9:
        String r12 = v.e(r32, com.yy.appbase.account.b.n());
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        UserInfoKS r3 = ((g0) r2.U(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r3, "getServiceManager()!!.ge…nfo(AccountUtil.getUid())");
        MsgContentCreator r4 = MsgContentCreator.Instance;
        int r20 = PushPayloadType.kPushPayloadIm.getValue();
        long r22 = com.yy.appbase.account.b.n();
        if (r3.ver > 0) goto L12;
        String r5 = x0.k(R.string.hago_app_name);
    L13:
        String r11 = r4.initImPushPayload(r20, r12, r22, r5, r47 + r39, r49, r44, r50);
        int r1 = r13;
        boolean r30 = r14;
        String r6 = r4.initMsgShareSmallContent(r34, r35, r40, r36, r37, r39, r38, r41, r14, r43, r45, r46, r48, r49, r44);
        String r7 = j();
        com.yy.hiyo.im.base.m.b r8 = com.yy.hiyo.im.base.m.o().r(r6).z(r12).A(r32).v(r11).q(MsgInnerType.kMsginnerShareSmallCard.getValue()).s(MsgType.kMsgTypeUser.getValue());
        if (r44 > 0) goto L16;
    L18:
        long r9 = System.currentTimeMillis();
        return new Pair(r8.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r12).k(r38).E(r1).i(1).E0(2).q(r41).w(r30).I0(r32).r(r35).s(r34).f0(r37).g0(r39).h0(r40).i0(r43).n0(r45).t(r48).y(r36).j(r9).z0(r9).g());
    L16:
        if (k0.b.a() == false) goto L18;
        d0 r10 = d0.a;
        String r15 = x0.k(R.string.tips_channel_invite_push);
        Intrinsics.checkNotNullExpressionValue(r15, "getString(R.string.tips_channel_invite_push)");
        String r16 = String.format(r15, Arrays.copyOf(new Object[]{r50}, 1));
        Intrinsics.checkNotNullExpressionValue(r16, "format(format, *args)");
        r8.u(r16).w(r7);
        goto L18
    L12:
        r5 = r3.nick;
        goto L13
    L8:
        r13 = 54;
        goto L9
    L5:
        r14 = r42;
        goto L6
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> I(long r5, @Nullable String r7, @Nullable String r8) {
        String r0 = v.e(r5, com.yy.appbase.account.b.n());
        long r1 = System.currentTimeMillis();
        return new Pair(null, com.yy.hiyo.im.base.data.f.F().K0(r5).k(r7).y0(false).B0(r0).E(15).l(7).i(1).E0(0).j(r1).z0(r1).I0(com.yy.appbase.account.b.n()).f0(r8).g());
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> J(@Nullable String r20, long r21, @Nullable String r23, @Nullable String r24, @Nullable h r25, boolean r26) {
        String r14 = j();
        String r15 = v.e(r21, com.yy.appbase.account.b.n());
        MsgContentCreator r9 = MsgContentCreator.Instance;
        String r8 = r9.initPayloadContent(com.yy.appbase.account.b.n(), r14, r20);
        com.yy.hiyo.im.base.m.b r0 = com.yy.hiyo.im.base.m.o().r(r9.initMsgTxtContent(r20, r8, r25, r26)).z(r15).A(r21).w(r14).u(r20).q(MsgInnerType.kMsgInnerTxt.getValue()).s(MsgType.kMsgTypeUser.getValue()).v(r9.initImPushPayload(PushPayloadType.kPushPayloadIm.getValue(), r15, com.yy.appbase.account.b.n(), r14, r20, "", -1, ""));
        long r4 = System.currentTimeMillis();
        ImMessageDBBean r1 = com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).k(r20).y0(true).B0(r15).E(0).l(1).i(1).E0(2).H0(r23).J0(r24).I0(r21).j(r4).z0(r4).g();
        if (r25 == null) goto L10;
        r1.setPostId(r25.f());
        r1.setPostType(r25.g());
        if (r25.h() != null) goto L7;
        Long r2 = 0L;
    L8:
        Intrinsics.e(r2);
        r1.setPostTime(r2.longValue());
        r1.setPostContent(r25.a());
        r1.setPostImage(r25.c());
        goto L10
    L7:
        r2 = r25.h();
    L10:
        return new Pair(r0.o(), r1);
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> L(long r37, @Nullable String r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable String r43, @Nullable String r44, boolean r45, @Nullable String r46, @Nullable String r47, @Nullable String r48, @Nullable String r49, @Nullable String r50, @Nullable String r51, @Nullable String r52, @Nullable String r53, @Nullable String r54, int r55) {
        String r10 = j();
        String r9 = v.e(r37, com.yy.appbase.account.b.n());
        MsgContentCreator r2 = MsgContentCreator.Instance;
        long r3 = com.yy.appbase.account.b.n();
        d0 r5 = d0.a;
        String r6 = x0.k(R.string.tips_channel_invite_push);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_channel_invite_push)");
        String r7 = String.format(r6, Arrays.copyOf(new Object[]{r42}, 1));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        String r18 = r2.initPayloadContent(r3, r10, r7);
        String r4 = r2.initVoiceRoomInvitePushPayload(PushPayloadType.kPushPayloadVoiceChatInvite.getValue(), r9, com.yy.appbase.account.b.n(), r41, r44, r47, r49, r53, r55);
        com.yy.hiyo.im.base.m.b r1 = com.yy.hiyo.im.base.m.o().r(r2.initVoiceRoomInviteImContent(r41, r42, r44, r43, r18, r45, r46, r47, r48, r51, r52, r53, r54, r55, r50, r49)).z(r9).w(r10).A(r37);
        String r8 = x0.k(R.string.tips_channel_invite_push);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_channel_invite_push)");
        String r11 = String.format(r8, Arrays.copyOf(new Object[]{r42}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        com.yy.hiyo.im.base.m.b r12 = r1.u(r11).q(MsgInnerType.kMsgInnerVoiceChatInvite.getValue()).s(MsgType.kMsgTypeUser.getValue()).v(r4);
        long r13 = System.currentTimeMillis();
        String r14 = r41;
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r9).E(23).i(1).E0(2).H0(r39).t0(r14).u0(r42).s0(r43).v0(r44).J0(r40).I0(r37).k(r48).w0(r49).u(r54).g0(r47).h0(r53).s(r50).j(r13).z0(r13);
        if (r14 != null) goto L6;
        r14 = "";
    L6:
        if (o.a(r14) == false) goto L9;
        r0.i0("isPaidLive=true");
    L9:
        return new Pair(r12.o(), r0.g());
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> M(@Nullable String r5, long r6, long r8, long r10, long r12, @Nullable h r14) {
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F();
        Intrinsics.checkNotNullExpressionValue(r0, "newInstance()");
        if (r5 != null) goto L5;
        String r3 = "";
    L6:
        r0.k(r5).j(r10).z0(r10).i(1).E0(2).y0(true).D(r8).B0(v.e(r12, com.yy.appbase.account.b.n())).l(14).E(41).K0(com.yy.appbase.account.b.n()).I0(r12).m(new VoiceChatInfo(r3, r6)).k0("" + r6);
        if (r14 == null) goto L15;
        r0.O(r14.f());
        r0.R(r14.g());
        if (r14.h() == null) goto L13;
        Long r7 = r14.h();
        if (r7 == null) goto L13;
        r0.Q(r7.longValue());
    L13:
        r0.N(r14.a());
        r0.P(r14.c());
    L15:
        return new Pair(null, r0.g());
    L5:
        r3 = r5;
        goto L6
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> a(long r7, @Nullable String r9, @Nullable String r10) {
        String r0 = v.e(r7, com.yy.appbase.account.b.n());
        long r1 = System.currentTimeMillis();
        return new Pair(null, com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(false).B0(r0).E(0).l(23).i(1).E0(7).H0(r9).J0(r10).K0(r7).j(r1).z0(r1).g());
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> b(long r7, @Nullable String r9, int r10, boolean r11) {
        String r0 = v.e(r7, com.yy.appbase.account.b.n());
        com.yy.hiyo.im.base.m.b r12 = com.yy.hiyo.im.base.m.o().z(r0).A(r7).r(MsgContentCreator.Instance.initSystemMsgTxtContent(r9, r11)).q(MsgInnerType.kMsgSystem.getValue()).s(MsgType.kMsgTypeUser.getValue());
        long r1 = System.currentTimeMillis();
        return new Pair(r12.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r0).i(1).E0(0).E(95).k(r9).l(r10).K0(r7).j(r1).z0(r1).g());
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> c(long r19, @Nullable String r21, @Nullable String r22, @Nullable String r23, @Nullable String r24, @Nullable String r25, @Nullable String r26, @Nullable String r27, @Nullable String r28, @Nullable String r29, @Nullable String r30, int r31) {
        String r2 = v.e(r19, com.yy.appbase.account.b.n());
        MsgContentCreator r3 = MsgContentCreator.Instance;
        String r17 = r3.initPayloadContent(com.yy.appbase.account.b.n(), x0.k(R.string.hago_app_name), x0.k(R.string.tips_channel_invite_toast));
        com.yy.hiyo.im.base.m r4 = com.yy.hiyo.im.base.m.o().r(r3.initRedPacketInvitePushPayload(r23, r24, r26, r25, r17, r27, r28, r29)).z(r2).w(x0.k(R.string.hago_app_name)).A(r19).u(x0.k(R.string.tips_channel_invite_toast)).q(MsgInnerType.kMsgInnerRoomRedPacket.getValue()).s(MsgType.kMsgTypeUser.getValue()).v(r3.initVoiceRoomInvitePushPayload(PushPayloadType.kPushPayloadVoiceChatInvite.getValue(), r2, com.yy.appbase.account.b.n(), r23, r26, r29, "", r30, r31)).o();
        long r5 = System.currentTimeMillis();
        ImMessageDBBean r0 = com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r2).E(30).f0(r27).g0(r29).h0(r30).s(r28).i(1).E0(2).H0(r21).t0(r23).u0(r24).s0(r25).v0(r26).J0(r22).I0(r19).j(r5).z0(r5).g();
        Intrinsics.checkNotNullExpressionValue(r0, "newInstance().uid(Accoun…dTime(sendTime).builder()");
        return new Pair(r4, r0);
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> d(@Nullable String r20, long r21, @Nullable String r23, @Nullable String r24, @Nullable String r25) {
        String r4 = i();
        String r5 = v.e(r21, com.yy.appbase.account.b.n());
        MsgContentCreator r6 = MsgContentCreator.Instance;
        String r15 = r6.initEmojiPayload(r20, r25, x0.k(R.string.hago_app_name), r4 + r20);
        com.yy.hiyo.im.base.m.b r3 = com.yy.hiyo.im.base.m.o().r(r6.initMsgPayloadContent(r15)).z(r5).w(x0.k(R.string.hago_app_name)).A(r21).u(r4 + r20).q(MsgInnerType.kMsgInnerEmojiLike.getValue()).s(MsgType.kMsgTypeUser.getValue()).v(r6.initImPushPayload(PushPayloadType.kPushPayloadIm.getValue(), r5, com.yy.appbase.account.b.n(), x0.k(R.string.hago_app_name), r4 + r20, "", -1, ""));
        long r7 = System.currentTimeMillis();
        com.yy.hiyo.im.base.data.f r0 = com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).k(r20).y0(true).B0(r5).E(9).l(1).i(1).E0(2).H0(r23).J0(r24).j(r7).z0(r7).I0(r21).f0(r25);
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L7;
        com.yy.hiyo.game.service.i r8 = (com.yy.hiyo.game.service.i) r2.U(com.yy.hiyo.game.service.i.class);
        if (r8 == null) goto L7;
        GameInfo r1 = r8.getGameInfoByIdWithType(r25, GameInfoSource.SINGLE);
    L8:
        if (r1 == null) goto L11;
        r0.g0(r1.getGname());
        r0.h0(r1.getSingleGameIMBanner());
    L11:
        return new Pair(r3.o(), r0.g());
    L7:
        r1 = null;
        goto L8
    }

    @NotNull
    public final com.yy.hiyo.im.base.m e(long r3) {
        com.yy.hiyo.im.base.m r4 = com.yy.hiyo.im.base.m.o().A(r3).z(v.e(r3, com.yy.appbase.account.b.n())).q(1004).s(MsgType.kMsgTypeUser.getValue()).o();
        Intrinsics.checkNotNullExpressionValue(r4, "builder.build()");
        return r4;
    }

    @NotNull
    public final ImMessageDBBean f(long r2, @Nullable String r4, long r5, int r7) {
        ImMessageDBBean r0 = new ImMessageDBBean();
        r0.setContent(r4);
        r0.setUid(r2);
        r0.setSendTime(r5);
        r0.setClientSendTime(r5);
        r0.setContentType(1);
        r0.setMsgType(r7);
        r0.setChatType(1);
        r0.setFromType(0);
        r0.setStatus(0);
        r0.setSessionId(v.e(com.yy.appbase.account.b.n(), r2));
        return r0;
    }

    @Nullable
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> g(long r9, @Nullable String r11) {
        long r0 = System.currentTimeMillis();
        com.yy.hiyo.im.base.m r10 = com.yy.hiyo.im.base.m.o().p(com.yy.appbase.account.b.n()).A(r9).s(MsgType.kMsgTypeUser.getValue()).q(MsgInnerType.kMsgInnerBigEmoji.getValue()).r(MsgContentCreator.Instance.initBigEmojiImMsgContent(r11)).o();
        JSONObject r12 = (JSONObject) p.d(r10.d()).first;
        com.yy.hiyo.im.base.data.f r13 = new com.yy.hiyo.im.base.data.f();
        com.yy.hiyo.im.base.data.f r14 = r13.k(r12.optJSONObject("bigemoji").optString("id")).j(r0).z0(r0);
        if (com.yy.appbase.account.b.n() != r10.b()) goto L5;
        boolean r2 = true;
    L6:
        com.yy.hiyo.im.base.data.f r15 = r14.y0(r2).D(r0);
        if (TextUtils.isEmpty(r10.j()) == false) goto L9;
        String r1 = v.e(r10.b(), r10.l());
    L10:
        r15.B0(r1).i(1).l(15).K0(r10.b()).I0(r10.l()).E(43);
        return new Pair(r10, r13.g());
    L9:
        r1 = r10.j();
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> h(long r8, int r10) {
        String r11 = String.valueOf(r10);
        String r0 = v.e(r8, com.yy.appbase.account.b.n());
        com.yy.hiyo.im.base.m.b r1 = com.yy.hiyo.im.base.m.o().r(MsgContentCreator.Instance.initExpressEmojiImMsgContent(r11)).z(r0).A(r8).q(MsgInnerType.kMsgInnerExpressEmoji.getValue()).s(MsgType.kMsgTypeUser.getValue());
        long r2 = System.currentTimeMillis();
        return new Pair(r1.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r0).k(r11).l(1).E(101).i(1).E0(2).I0(r8).j(r2).z0(r2).g());
    }

    public final boolean k(long r5) {
    L18:
        e = move-exception;
        e.printStackTrace();
        return false;
    L4:
        if (b != null) goto L9;
        Map<Long, Long> r0 = (Map) com.yy.base.utils.json.a.l(d1.p("key_extensions_today_session" + com.yy.appbase.account.b.n(), ""), new a().getType());     // Catch: Exception -> L18
        if (r0 != null) goto L8;
        r0 = new LinkedHashMap();     // Catch: Exception -> L18
    L8:
        b = r0;     // Catch: Exception -> L18
    L9:
        Map<Long, Long> r1 = b;     // Catch: Exception -> L18
        Intrinsics.e(r1);     // Catch: Exception -> L18
        Long r2 = r1.get(Long.valueOf(r5));     // Catch: Exception -> L18
        if (r2 == null) goto L12;
        long r3 = r2.longValue();     // Catch: Exception -> L18
    L14:
        if (com.yy.base.utils.m.s(Calendar.getInstance(), r3) == true) goto L24;
        Long r6 = Long.valueOf(r5);     // Catch: Exception -> L18
        Map<Long, Long> r7 = b;     // Catch: Exception -> L18
        Intrinsics.e(r7);     // Catch: Exception -> L18
        r7.put(r6, Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L18
        d1.y("key_extensions_today_session" + com.yy.appbase.account.b.n(), com.yy.base.utils.json.a.o(b));     // Catch: Exception -> L18
        return true;
    L24:
        return false;
    L12:
        r3 = 0;
        goto L14
    }

    @Nullable
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> l(@NotNull com.yy.hiyo.im.base.m r14) {
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.MessageBody.PARAM);
        long r0 = System.currentTimeMillis();
        JSONObject r2 = (JSONObject) p.d(r14.d()).first;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        Intrinsics.checkNotNullExpressionValue(r3, "newInstance()");
        JSONObject r4 = r2.optJSONObject("share");
        Intrinsics.checkNotNullExpressionValue(r4, "msgJson.optJSONObject(\"share\")");
        String r5 = r4.optString(RemoteMessageConst.Notification.CONTENT);
        String r6 = r4.optString(RemoteMessageConst.Notification.URL);
        String r7 = r4.optString("jump_url");
        String r8 = r4.optString("subtitle");
        String r9 = r4.optString("title");
        com.yy.hiyo.im.base.data.f r10 = r3.k(r5).j(r0).z0(r0).E0(2);
        if (com.yy.appbase.account.b.n() != r14.b()) goto L5;
        boolean r11 = true;
    L6:
        com.yy.hiyo.im.base.data.f r1 = r10.y0(r11).D(r0);
        if (TextUtils.isEmpty(r14.j()) == false) goto L9;
        String r12 = v.e(r14.b(), r14.l());
    L10:
        r1.B0(r12).l(7).K0(r14.b()).I0(r14.l()).s(r6).y(r7).f0(r9).g0(r8).E(54);
        return new Pair(r14, r3.g());
    L9:
        r12 = r14.j();
        goto L10
    L5:
        r11 = false;
        goto L6
    }

    @Nullable
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> m(@Nullable TeamUpGameInfoBean r6, long r7) {
        String r8 = MsgContentCreator.Instance.initTeamUpGameCard(r6);
        com.yy.hiyo.im.base.m r0 = com.yy.hiyo.im.base.m.o().p(com.yy.appbase.account.b.n()).A(r7).s(MsgType.kMsgTypeUser.getValue()).q(1005).r(r8).o();
        ImMessageDBBean r1 = new ImMessageDBBean();
        long r2 = System.currentTimeMillis();
        r1.setSendTime(r2);
        r1.setClientSendTime(r2);
        r1.setSendByMe(true);
        r1.setUid(com.yy.appbase.account.b.n());
        r1.setToUserId(r7);
        r1.setChatType(1);
        r1.setFromType(0);
        r1.setMsgType(72);
        r1.setStatus(0);
        r1.setSessionId(v.e(com.yy.appbase.account.b.n(), r7));
        r1.setExtra(r8);
        return new Pair(r0, r1);
    }

    @Nullable
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> n(@NotNull com.yy.hiyo.im.base.m r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.PARAM);
        long r0 = System.currentTimeMillis();
        JSONObject r2 = (JSONObject) p.d(r13.d()).first;
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F();
        Intrinsics.checkNotNullExpressionValue(r3, "newInstance()");
        JSONObject r4 = r2.optJSONObject("pictxt");
        Intrinsics.checkNotNullExpressionValue(r4, "msgJson.optJSONObject(\"pictxt\")");
        String r5 = r4.optString("txt");
        String r6 = r4.optString(RemoteMessageConst.Notification.URL);
        String r7 = r4.optString("jump_url");
        com.yy.hiyo.im.base.data.f r8 = r3.k(r5).j(r0).z0(r0).i(1).E0(2);
        if (com.yy.appbase.account.b.n() != r13.b()) goto L5;
        boolean r9 = true;
    L6:
        com.yy.hiyo.im.base.data.f r1 = r8.y0(r9).D(r0);
        if (TextUtils.isEmpty(r13.j()) == false) goto L9;
        String r10 = v.e(r13.b(), r13.l());
    L10:
        r1.B0(r10).l(7).K0(r13.b()).I0(r13.l()).s(r6).y(r7);
        if (r13.b() != 10) goto L13;
    L15:
        r3.E(1);
    L17:
        return new Pair(r13, r3.g());
    L13:
        if (r13.b() == 14) goto L15;
        r3.E(29);
        goto L17
    L9:
        r10 = r13.j();
        goto L10
    L5:
        r9 = false;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.im.base.m o(long r17, @Nullable String r19) {
        String r3 = i();
        String r4 = v.e(r17, com.yy.appbase.account.b.n());
        MsgContentCreator r5 = MsgContentCreator.Instance;
        String r15 = r5.initPayloadContent(com.yy.appbase.account.b.n(), x0.k(R.string.hago_app_name), r3 + r19);
        com.yy.hiyo.im.base.m r0 = com.yy.hiyo.im.base.m.o().r(r5.initMsgTxtContent(r19, r15, null, false)).z(r4).w(x0.k(R.string.hago_app_name)).A(r17).u(r3 + r19).q(MsgInnerType.kMsgInnerTxt.getValue()).s(MsgType.kMsgTypeUser.getValue()).v(r5.initImUserChatPushPayload(PushPayloadType.kPushPayloadIm.getValue(), r4, com.yy.appbase.account.b.n(), x0.k(R.string.hago_app_name), r3 + r19, null)).o();
        Intrinsics.checkNotNullExpressionValue(r0, "builder.build()");
        return r0;
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> p(long r29, @Nullable String r31, @Nullable String r32, @Nullable String r33, @Nullable String r34, @Nullable String r35, @Nullable String r36, @Nullable String r37, int r38, boolean r39, @Nullable String r40, @Nullable String r41, @Nullable String r42, @Nullable String r43, boolean r44, @Nullable String r45) {
        if (r44 == false) goto L5;
        boolean r14 = false;
    L6:
        String r12 = v.e(r29, com.yy.appbase.account.b.n());
        c0 r2 = ServiceManagerProxy.d();
        Intrinsics.e(r2);
        UserInfoKS r3 = ((g0) r2.U(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r3, "getServiceManager()!!.ge…nfo(AccountUtil.getUid())");
        MsgContentCreator r4 = MsgContentCreator.Instance;
        int r17 = PushPayloadType.kPushPayloadIm.getValue();
        long r19 = com.yy.appbase.account.b.n();
        if (r3.ver > 0) goto L9;
        String r5 = x0.k(R.string.hago_app_name);
    L10:
        com.yy.hiyo.im.base.m.b r6 = com.yy.hiyo.im.base.m.o().r(r4.initMsgBbsShareContent(r31, r32, r37, r33, r34, r36, r35, r38, r14, r40, r41, r44, r42, r43)).z(r12).A(r29).v(r4.initImPushPayload(r17, r12, r19, r5, r45 + r36, "", -1, "")).q((long) MsgInnerType.kMsgInnerBbsShare.getValue()).s((long) MsgType.kMsgTypeUser.getValue());
        long r7 = System.currentTimeMillis();
        return new Pair(r6.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r12).k(r35).E(65).i(1).E0(2).q(r38).w(r14).I0(r29).r(r32).s(r31).f0(r34).g0(r36).h0(r37).i0(r40).n0(r41).y(r33).n(r42).A0(r43).j(r7).z0(r7).g());
    L9:
        r5 = r3.nick;
        goto L10
    L5:
        r14 = r39;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.im.base.m q(long r5, @Nullable FeedbackBean r7) {
        String r0 = i();
        String r1 = v.e(r5, com.yy.appbase.account.b.n());
        MsgContentCreator r2 = MsgContentCreator.Instance;
        com.yy.hiyo.im.base.m r6 = com.yy.hiyo.im.base.m.o().r(r2.initFeedbackAllContent("", r2.initFeedbackContent(r7))).z(r1).w(x0.k(R.string.hago_app_name)).A(r5).u(r0).q(MsgInnerType.kMsgInnerFeedback.getValue()).s(MsgType.kMsgTypeUser.getValue()).v("").o();
        Intrinsics.checkNotNullExpressionValue(r6, "builder.build()");
        return r6;
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> s(long r8, @Nullable String r10, @Nullable String r11) {
        String r0 = v.e(r8, com.yy.appbase.account.b.n());
        com.yy.hiyo.im.base.m.b r1 = com.yy.hiyo.im.base.m.o().r(MsgContentCreator.Instance.initMsgGiftWallContent(r10, r11)).z(r0).A(r8).q(MsgInnerType.KMsgInnerGiftwall.getValue()).s(MsgType.kMsgTypeUser.getValue());
        long r2 = System.currentTimeMillis();
        return new Pair(r1.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).B0(r0).k(r11).E(75).i(1).E0(2).I0(r8).s(r10).j(r2).z0(r2).g());
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> t(long r6, long r8, @Nullable String r10, @Nullable String r11, @Nullable String r12, @Nullable String r13) {
        String r0 = "";
        com.yy.hiyo.im.base.m.b r9 = com.yy.hiyo.im.base.m.o().r(r11).z(r10).w(x0.k(R.string.hago_app_name)).A(r6).u(r13).q(r8).s(MsgType.kMsgTypeUser.getValue()).v(r12);
        long r14 = System.currentTimeMillis();
        JSONObject r15 = com.yy.base.utils.json.a.f(r11);     // Catch: Exception -> L11
        String r16 = r15.optString("txt", "");     // Catch: Exception -> L11
        Intrinsics.checkNotNullExpressionValue(r16, "contentJson.optString(\"txt\", \"\")");     // Catch: Exception -> L11
        String r17 = r15.optString("payload", "");     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r17, "contentJson.optString(\"payload\", \"\")");     // Catch: Exception -> L9
        r0 = com.yy.base.utils.json.a.f(r17).optString("gameId", "");     // Catch: Exception -> L7
    L15:
        return new Pair(r9.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).y0(true).r(r0).I0(r6).B0(r10).E(19).i(1).E0(2).j(r14).z0(r14).k(r16).h0(r17).g());
    L7:
        e = e;
    L13:
        com.yy.base.logger.m.c("ImDataFactory", "parse json error: %s", e, new Object[0]);
    L9:
        e = e;
        r17 = "";
    L11:
        e = e;
        r17 = "";
        r16 = r17;
        goto L13
    }

    @NotNull
    public final com.yy.hiyo.im.base.m u(long r18, boolean r20) {
        String r12 = i();
        String r13 = v.e(r18, com.yy.appbase.account.b.n());
        MsgContentCreator r14 = MsgContentCreator.Instance;
        String r15 = r14.initImOnlinePayloadContent(r20, com.yy.appbase.account.b.n());
        com.yy.hiyo.im.base.m r0 = com.yy.hiyo.im.base.m.o().r(r14.initMsgPayloadContent(r15)).A(r18).z(r13).w(x0.k(R.string.hago_app_name)).u(r12).q(1000).s(MsgType.kMsgTypeUser.getValue()).v(r14.initImPushPayload(PushPayloadType.kPushPayloadIm.getValue(), r13, com.yy.appbase.account.b.n(), x0.k(R.string.hago_app_name), r12, "", -1, "")).o();
        Intrinsics.checkNotNullExpressionValue(r0, "builder.build()");
        return r0;
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> v(@Nullable String r19, @Nullable String r20, boolean r21, @Nullable String r22, long r23, @Nullable String r25, @Nullable String r26, int r27, int r28, int r29, @Nullable String r30, int r31, boolean r32, @Nullable h r33, boolean r34) {
        String r15 = j();
        String r14 = v.e(r23, com.yy.appbase.account.b.n());
        if (r27 <= 0) goto L7;
        if (r28 <= 0) goto L7;
        StringBuilder r5 = new StringBuilder();
        r5.append(r27);
        r5.append(':');
        r5.append(r28);
        String r2 = r5.toString();
    L8:
        MsgContentCreator r3 = MsgContentCreator.Instance;
        String r13 = r3.initImagePayloadContent(x0.k(R.string.img_tag), com.yy.appbase.account.b.n(), r2, r15, x0.k(R.string.img_tag), r29, r30, r31, r32);
        String r6 = r3.initImUserChatPushPayload(PushPayloadType.kPushPayloadIm.getValue(), r14, com.yy.appbase.account.b.n(), r15, x0.k(R.string.img_tag), null);
        long r7 = System.currentTimeMillis();
        ImMessageDBBean r4 = com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).k(r20).y0(true).B0(r14).E(0).l(2).q(2).i(1).E0(2).H0(r25).J0(r26).G0(r22).f0(r2).g0(r19).n0(r30).o0(r29).I0(r23).z0(r7).j(r7).g();
        if (r33 == null) goto L16;
        r4.setPostId(r33.f());
        r4.setPostType(r33.g());
        if (r33.h() != null) goto L13;
        Long r8 = 0L;
    L14:
        Intrinsics.e(r8);
        r4.setPostTime(r8.longValue());
        r4.setPostContent(r33.a());
        r4.setPostImage(r33.c());
        goto L16
    L13:
        r8 = r33.h();
    L16:
        return new Pair(com.yy.hiyo.im.base.m.o().r(r3.initMsgImageContent(r20, r13, r31, r33, r34)).z(r14).w(r15).A(r23).u(x0.k(R.string.img_tag)).q(MsgInnerType.kMsgInnerPic.getValue()).s(MsgType.kMsgTypeUser.getValue()).v(r6).x("pushStr", r13).x("emojiType", Integer.valueOf(r31)).x("postData", r33).o(), r4);
    L7:
        r2 = null;
        goto L8
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> x(int r20, @Nullable String r21, long r22, @Nullable String r24, @Nullable String r25, boolean r26) {
        String r3 = i();
        String r4 = v.e(r22, com.yy.appbase.account.b.n());
        MsgContentCreator r5 = MsgContentCreator.Instance;
        String r15 = r5.initPayloadContent(com.yy.appbase.account.b.n(), x0.k(R.string.hago_app_name), r3 + r21);
        com.yy.hiyo.im.base.m.b r6 = com.yy.hiyo.im.base.m.o().r(r5.initMsgInteractiveEmojiContent(r20, r21, r15, r26)).z(r4).w(x0.k(R.string.hago_app_name)).A(r22).u(r3 + r21).q(MsgInnerType.kMsgInnerEm.getValue()).s(MsgType.kMsgTypeUser.getValue()).v(r5.initImPushPayload(PushPayloadType.kPushPayloadIm.getValue(), r4, com.yy.appbase.account.b.n(), x0.k(R.string.hago_app_name), r3 + r21, "", -1, ""));
        long r7 = System.currentTimeMillis();
        return new Pair(r6.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).k(r21).y0(true).B0(r4).E(14).l(1).i(1).E0(2).H0(r24).J0(r25).I0(r22).j(r7).z0(r7).f0(String.valueOf(r20)).g());
    }

    @NotNull
    public final Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> y(long r12, @Nullable String r14) {
        String r0 = v.e(r12, com.yy.appbase.account.b.n());
        g0 r1 = (g0) ServiceManagerProxy.getService(g0.class);
        String r2 = "";
        if (r1 == null) goto L5;
        r2 = r1.u3(com.yy.appbase.account.b.n()).nick;
        Intrinsics.checkNotNullExpressionValue(r2, "userInfoService.getUserI…ccountUtil.getUid()).nick");
        String r3 = r1.u3(r12).nick;
        Intrinsics.checkNotNullExpressionValue(r3, "userInfoService.getUserInfo(toUid).nick");
    L6:
        long r4 = System.currentTimeMillis();
        JSONObject r5 = com.yy.base.utils.json.a.e();
        JSONObject r6 = com.yy.base.utils.json.a.e();
        r6.putOpt("post_id", r14);     // Catch: Exception -> L9
        r6.putOpt("author", Long.valueOf(r12));     // Catch: Exception -> L9
        r6.putOpt("sender_nick", r2);     // Catch: Exception -> L9
        r6.putOpt("receiver_nick", r3);     // Catch: Exception -> L9
        r5.putOpt("post", r6);     // Catch: Exception -> L9
    L11:
        com.yy.hiyo.im.base.m.b r7 = com.yy.hiyo.im.base.m.o().z(r0).p(com.yy.appbase.account.b.n()).A(r12).r(r5.toString()).q(MsgInnerType.kMsgInnerBBSLike.getValue()).s(MsgType.kMsgTypeUser.getValue());
        return new Pair(r7.o(), com.yy.hiyo.im.base.data.f.F().K0(com.yy.appbase.account.b.n()).f0(r2).g0(r3).y0(true).B0(r0).E(69).l(1).i(1).E0(0).I0(r12).O(r14).j(r4).z0(r4).g());
    L9:
        e = move-exception;
        com.yy.base.logger.m.c("ImDataFactory", "sendLikePostMsg error: %s", e, new Object[0]);
        goto L11
    L5:
        r3 = "";
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.im.base.m z(long r2, long r4, @Nullable String r6, @NotNull String r7, @Nullable String r8, @Nullable String r9) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CONTENT);
        com.yy.hiyo.im.base.m r3 = com.yy.hiyo.im.base.m.o().r(r7).z(r6).w(x0.k(R.string.hago_app_name)).A(r2).u(r9).q(r4).s(MsgType.kMsgTypeUser.getValue()).v(r8).o();
        Intrinsics.checkNotNullExpressionValue(r3, "builder.build()");
        return r3;
    }
}
