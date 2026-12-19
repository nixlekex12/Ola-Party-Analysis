package com.yy.hiyo.channel.plugins.cp;

import biz.UserInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.i1;
import com.yy.hiyo.channel.plugins.cp.room.CpApplyManager;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.cp.base.bean.CpSeatData;
import com.yy.hiyo.cp.base.bean.cpmicprivilege.CpMicHeadSvga;
import com.yy.hiyo.cp.base.bean.cpmicprivilege.CpMicPrivilegeData;
import com.yy.hiyo.cp.base.bean.g;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.couples.AddCpNumMsg;
import net.ihago.money.api.couples.BeCouple;
import net.ihago.money.api.couples.CoupleInfo;
import net.ihago.money.api.couples.CoupleNotify;
import net.ihago.money.api.couples.CpBcUri;
import net.ihago.money.api.couples.CpInvite;
import net.ihago.money.api.couples.CpPrivilegeInfo;
import net.ihago.money.api.couples.CpStatusInfo;
import net.ihago.money.api.couples.CpUIDs;
import net.ihago.money.api.couples.DataCardReq;
import net.ihago.money.api.couples.DataCardRes;
import net.ihago.money.api.couples.ECpType;
import net.ihago.money.api.couples.EasyGiftCpInvite;
import net.ihago.money.api.couples.GetApplyCountReq;
import net.ihago.money.api.couples.GetCpGiftReq;
import net.ihago.money.api.couples.GetCpListReq;
import net.ihago.money.api.couples.GetGiftPanelReq;
import net.ihago.money.api.couples.GetGiftPanelRes;
import net.ihago.money.api.couples.GetSeatPrivilegeCouplesReq;
import net.ihago.money.api.couples.GetSeatPrivilegeCouplesRes;
import net.ihago.money.api.couples.GetUserCpCountReq;
import net.ihago.money.api.couples.GetUserCpInfoReq;
import net.ihago.money.api.couples.GetUserCpInfoRes;
import net.ihago.money.api.couples.GiftTrigger;
import net.ihago.money.api.couples.MicEffectMsg;
import net.ihago.money.api.micwave.CpEffect;
import net.ihago.money.api.micwave.CpPropMeta;
import net.ihago.money.api.micwave.EResourceType;
import net.ihago.money.api.micwave.GetCpMicEffectConfigReq;
import net.ihago.money.api.micwave.GetRoomCpMicEffectReq;
import net.ihago.money.api.micwave.MicwaveConf;
import net.ihago.money.api.micwave.ResourceUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CpService implements com.yy.hiyo.cp.base.a, t {

    @NotNull
    public static final a n = null;

    @NotNull
    private final m a;

    @NotNull
    private String b;
    private int c;

    @Nullable
    private e0 d;

    @NotNull
    private final CpModuleData f;

    @NotNull
    private final List<com.yy.hiyo.cp.base.a.b> g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final CpApplyManager k;

    @NotNull
    private final j l;

    @NotNull
    private final e m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.d<GetSeatPrivilegeCouplesRes> {
        final /* synthetic */ CpService d;

        b(CpService r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetSeatPrivilegeCouplesRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetSeatPrivilegeCouplesRes r7, long r8, @Nullable String r10) {
            Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
            super.l(r7, r8, r10);
            StringBuilder r11 = new StringBuilder();
            r11.append("getCpMicWaveUser onResponse code ");
            r11.append(r8);
            r11.append(" privilege_list: ");
            List<CpPrivilegeInfo> r0 = r7.privilege_list;
            if (r0 == null) goto L5;
            Integer r1 = Integer.valueOf(r0.size());
        L6:
            r11.append(r1);
            com.yy.base.logger.m.l("CpService", r11.toString(), new Object[0]);
            if (r.u(r8) == false) goto L14;
            List<CpPrivilegeInfo> r9 = r7.privilege_list;
            if (r9 == null) goto L16;
            CpService r12 = this.d;
            Iterator<T> r13 = r9.iterator();
        L12:
            if (r13.hasNext() == false) goto L17;
            CpPrivilegeInfo r2 = (CpPrivilegeInfo) r13.next();
            Intrinsics.checkNotNullExpressionValue(r2, "it");
            CpService.T(r12, r2, true, false, 4, null);
            goto L12
        L17:
            return;
        L16:
            return;
        L14:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetGiftPanelRes> {
        final /* synthetic */ CpService d;
        final /* synthetic */ com.yy.appbase.callback.b<CpSeatData> f;

        c(CpService r1, com.yy.appbase.callback.b<CpSeatData> r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGiftPanelRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGiftPanelRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            com.yy.base.logger.m.l("CpService", "getGiftPanelCpList onResponse code " + r5 + " text" + r4.text + " size " + r4.info.size(), new Object[0]);
            if (r.u(r5) == false) goto L7;
            CpSeatData r6 = CpService.e(this.d).getCpSeatData();
            List<UserInfo> r8 = r4.info;
            Intrinsics.checkNotNullExpressionValue(r8, "message.info");
            r6.setList(r8);
            CpSeatData r9 = CpService.e(this.d).getCpSeatData();
            String r10 = r4.jump_url;
            Intrinsics.checkNotNullExpressionValue(r10, "message.jump_url");
            r9.setJumpUrl(r10);
            CpSeatData r11 = CpService.e(this.d).getCpSeatData();
            String r12 = r4.text;
            Intrinsics.checkNotNullExpressionValue(r12, "message.text");
            r11.setTest(r12);
            com.yy.appbase.callback.b<CpSeatData> r13 = this.f;
            if (r13 == null) goto L11;
            r13.O1(CpService.e(this.d).getCpSeatData(), new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<CpSeatData> r14 = this.f;
            if (r14 == null) goto L13;
            r14.W8((int) r5, "", new Object[0]);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<DataCardRes> {
        final /* synthetic */ long d;
        final /* synthetic */ com.yy.appbase.callback.b<g> f;

        d(long r1, com.yy.appbase.callback.b<g> r3) {
            this.d = r1;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(DataCardRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull DataCardRes r22, long r23, @Nullable String r25) {
            Intrinsics.checkNotNullParameter(r22, CrashHianalyticsData.MESSAGE);
            super.l(r22, r23, r25);
            com.yy.base.logger.m.l("CpService", "getProfileCardCpLevel onResponse code " + r23 + " uid " + this.d + "  is_show " + r22.is_show, new Object[0]);
            if (r.u(r23) == false) goto L9;
            CoupleInfo r2 = r22.cp_info;
            if (r2 == null) goto L13;
            com.yy.appbase.callback.b<g> r3 = this.f;
            Long r6 = r2.cp_num;
            Intrinsics.checkNotNullExpressionValue(r6, "it.cp_num");
            long r7 = r6.longValue();
            Long r8 = r2.cp_level;
            Intrinsics.checkNotNullExpressionValue(r8, "it.cp_level");
            long r9 = r8.longValue();
            String r11 = r2.label_bg;
            Intrinsics.checkNotNullExpressionValue(r11, "it.label_bg");
            String r12 = r2.label_text;
            Intrinsics.checkNotNullExpressionValue(r12, "it.label_text");
            String r13 = r2.cp_bg;
            Intrinsics.checkNotNullExpressionValue(r13, "it.cp_bg");
            String r14 = r2.price_bg;
            Intrinsics.checkNotNullExpressionValue(r14, "it.price_bg");
            g.a r4 = new g.a(r7, r9, r11, r12, r13, r14);
            if (r3 == null) goto L14;
            Boolean r10 = r22.is_show;
            Intrinsics.checkNotNullExpressionValue(r10, "message.is_show");
            boolean r15 = r10.booleanValue();
            String r16 = r2.my_user.avatar;
            Intrinsics.checkNotNullExpressionValue(r16, "it.my_user.avatar");
            Long r17 = r2.my_user.uid;
            Intrinsics.checkNotNullExpressionValue(r17, "it.my_user.uid");
            long r18 = r17.longValue();
            String r19 = r2.cp_user.avatar;
            Intrinsics.checkNotNullExpressionValue(r19, "it.cp_user.avatar");
            Long r20 = r2.cp_user.uid;
            Intrinsics.checkNotNullExpressionValue(r20, "it.cp_user.uid");
            long r110 = r20.longValue();
            String r5 = r2.cp_user.nick;
            Intrinsics.checkNotNullExpressionValue(r5, "it.cp_user.nick");
            String r21 = r22.jump_url;
            Intrinsics.checkNotNullExpressionValue(r21, "message.jump_url");
            List<String> r24 = r22.other_cp_avatar;
            Intrinsics.checkNotNullExpressionValue(r24, "message.other_cp_avatar");
            Long r26 = r22.price_amount;
            Intrinsics.checkNotNullExpressionValue(r26, "message.price_amount");
            long r111 = r26.longValue();
            Boolean r1 = r22.has_cp;
            Intrinsics.checkNotNullExpressionValue(r1, "message.has_cp");
            r3.O1(new g(r15, r4, r16, r18, r19, r110, r5, r21, r24, r111, r1.booleanValue()), new Object[0]);
            return;
        L14:
            return;
        L13:
            return;
        L9:
            com.yy.appbase.callback.b<g> r27 = this.f;
            if (r27 == null) goto L16;
            r27.W8((int) r23, "", new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class e implements f<CoupleNotify> {
        final /* synthetic */ CpService a;

        e(CpService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull CoupleNotify r14) {
            Intrinsics.checkNotNullParameter(r14, "notify");
            com.yy.base.logger.m.l("CpService", "onNotify uri  " + r14.uri + ", " + com.yy.hiyo.proto.t.h(r14.header), new Object[0]);
            Integer r0 = r14.uri;
            int r3 = CpBcUri.kCpUriBeCouple.getValue();
            Long r5 = null;
            if (r0 != null) goto L6;
        L23:
            int r4 = CpBcUri.kCpUriTrigger.getValue();
            if (r0 != null) goto L27;
        L41:
            int r6 = CpBcUri.kCpUriCpInvite.getValue();
            if (r0 != null) goto L45;
        L59:
            int r7 = CpBcUri.kCpUriCpPrivilegeGuide.getValue();
            if (r0 != null) goto L63;
        L77:
            int r8 = CpBcUri.KCpUriMicEffectGuide.getValue();
            if (r0 != null) goto L81;
        L95:
            int r1 = CpBcUri.kCpUriCpPrivilegeActive.getValue();
            if (r0 != null) goto L99;
        L101:
            int r2 = CpBcUri.kCpUriCpPrivilegeMarkShow.getValue();
            if (r0 != null) goto L105;
        L108:
            int r9 = CpBcUri.kCpUriCpPrivilegeMarkDisappear.getValue();
            if (r0 != null) goto L112;
        L114:
            int r10 = CpBcUri.kCpUriCpCountChg.getValue();
            if (r0 != null) goto L118;
        L120:
            int r11 = CpBcUri.kCpUriCpNestAddCpNum.getValue();
            if (r0 != null) goto L124;
        L128:
            int r12 = CpBcUri.kCpUriCpDivorce.getValue();
            if (r0 != null) goto L132;
        L148:
            int r13 = CpBcUri.KCpUriEasyGiftCpInvite.getValue();
            if (r0 != null) goto L152;
        L154:
            int r15 = CpBcUri.KCpUriEasyGiftApplyCountChange.getValue();
            if (r0 != null) goto L158;
            return;
        L158:
            if (r0.intValue() != r15) goto L181;
            CpService r16 = this.a;
            Long r17 = r14.easy_gift_apply_count_change.wait_handle_apply_count;
            Intrinsics.checkNotNullExpressionValue(r17, "notify.easy_gift_apply_c…e.wait_handle_apply_count");
            CpService.p(r16, r17.longValue());
            return;
        L181:
            return;
        L152:
            if (r0.intValue() != r13) goto L154;
            CpApplyManager r18 = CpService.b(this.a);
            EasyGiftCpInvite r19 = r14.easy_gift_cp_invite;
            Intrinsics.checkNotNullExpressionValue(r19, "notify.easy_gift_cp_invite");
            r18.j(r19);
            return;
        L132:
            if (r0.intValue() != r12) goto L148;
            CpUIDs r110 = r14.cp_uids;
            if (r110 == null) goto L176;
            CpService r20 = this.a;
            com.yy.base.logger.m.l("CpService", "kCpUriCpDivorce uid " + r110.uid + " cp_uid " + r110.cp_uid, new Object[0]);
            Long r21 = r110.uid;
            com.yy.hiyo.cp.base.bean.a r22 = CpService.e(r20).getCpInfo();
            if (r22 == null) goto L138;
            Long r23 = Long.valueOf(r22.k());
        L140:
            if (Intrinsics.c(r21, r23) == false) goto L177;
            Long r111 = r110.cp_uid;
            com.yy.hiyo.cp.base.bean.a r24 = CpService.e(r20).getCpInfo();
            if (r24 == null) goto L144;
            Long r25 = Long.valueOf(r24.e());
        L146:
            if (Intrinsics.c(r111, r25) == false) goto L178;
            CpService.e(r20).setCpInfo(null);
            return;
        L178:
            return;
        L144:
            r25 = null;
            goto L146
        L177:
            return;
        L138:
            r23 = null;
            goto L140
        L176:
            return;
        L124:
            if (r0.intValue() != r11) goto L128;
            AddCpNumMsg r112 = r14.add_cp_msg;
            if (r112 == null) goto L175;
        L22:
            CpService.n(this.a, r112);
            return;
        L175:
            return;
        L118:
            if (r0.intValue() != r10) goto L120;
            CpService.e(this.a).setCpCount((int) r14.cp_count.longValue());
            com.yy.hiyo.cp.base.a.C1800a.d(this.a, false, null, 2, null);
            return;
        L112:
            if (r0.intValue() != r9) goto L114;
            CpService r26 = this.a;
            CpPrivilegeInfo r27 = r14.privilege_info;
            Intrinsics.checkNotNullExpressionValue(r27, "notify.privilege_info");
            boolean r28 = false;
        L107:
            CpService.T(r26, r27, r28, false, 4, null);
            return;
        L105:
            if (r0.intValue() != r2) goto L108;
            r26 = this.a;
            r27 = r14.privilege_info;
            Intrinsics.checkNotNullExpressionValue(r27, "notify.privilege_info");
            r28 = true;
            goto L107
        L99:
            if (r0.intValue() != r1) goto L101;
            CpService r29 = this.a;
            CpPrivilegeInfo r113 = r14.privilege_info;
            Intrinsics.checkNotNullExpressionValue(r113, "notify.privilege_info");
            CpService.q(r29, r113, true, true);
            return;
        L81:
            if (r0.intValue() != r8) goto L95;
            MicEffectMsg r114 = r14.mic_msg;
            if (r114 == null) goto L171;
            CpService r30 = this.a;
            com.yy.hiyo.cp.base.bean.cpmicprivilege.b r31 = new com.yy.hiyo.cp.base.bean.cpmicprivilege.b();
            r31.h(r114.my_info);
            r31.g(r114.other_info);
            Integer r32 = r114.gift.reward_id;
            Intrinsics.checkNotNullExpressionValue(r32, "it.gift.reward_id");
            r31.f(r32.intValue());
            Long r115 = r114.effect_ttl;
            Intrinsics.checkNotNullExpressionValue(r115, "it.effect_ttl");
            r31.e(r115.longValue());
            StringBuilder r116 = new StringBuilder();
            r116.append("onNotify KCpUriMicEffectGuide ");
            UserInfo r33 = r31.d();
            if (r33 == null) goto L87;
            Long r34 = r33.uid;
        L88:
            r116.append(r34);
            r116.append(", ");
            UserInfo r35 = r31.c();
            if (r35 == null) goto L91;
            r5 = r35.uid;
        L91:
            r116.append(r5);
            com.yy.base.logger.m.l("CpService", r116.toString(), new Object[0]);
            Iterator r117 = CpService.f(r30).iterator();
        L93:
            if (r117.hasNext() == false) goto L186;
            ((com.yy.hiyo.cp.base.a.b) r117.next()).mc(r31);
            goto L93
        L186:
            return;
        L87:
            r34 = null;
            goto L88
        L171:
            return;
        L63:
            if (r0.intValue() != r7) goto L77;
            CpPrivilegeInfo r118 = r14.privilege_info;
            if (r118 == null) goto L170;
            CpService r36 = this.a;
            com.yy.hiyo.cp.base.bean.e r37 = new com.yy.hiyo.cp.base.bean.e();
            r37.i(r118.cp_info);
            r37.h(r118.other_cp_info);
            Long r38 = r118.gift_id;
            Intrinsics.checkNotNullExpressionValue(r38, "it.gift_id");
            r37.g(r38.longValue());
            String r119 = r118.guide_text;
            Intrinsics.checkNotNullExpressionValue(r119, "it.guide_text");
            r37.j(r119);
            StringBuilder r120 = new StringBuilder();
            r120.append("onNotify kCpUriCpPrivilegeGuide ");
            UserInfo r39 = r37.d();
            if (r39 == null) goto L69;
            Long r40 = r39.uid;
        L70:
            r120.append(r40);
            r120.append(", ");
            UserInfo r41 = r37.c();
            if (r41 == null) goto L73;
            r5 = r41.uid;
        L73:
            r120.append(r5);
            com.yy.base.logger.m.l("CpService", r120.toString(), new Object[0]);
            Iterator r121 = CpService.f(r36).iterator();
        L75:
            if (r121.hasNext() == false) goto L185;
            ((com.yy.hiyo.cp.base.a.b) r121.next()).D7(r37);
            goto L75
        L185:
            return;
        L69:
            r40 = null;
            goto L70
        L170:
            return;
        L45:
            if (r0.intValue() != r6) goto L59;
            CpInvite r122 = r14.cp_invite;
            if (r122 == null) goto L169;
            CpService r42 = this.a;
            com.yy.hiyo.cp.base.bean.e r43 = new com.yy.hiyo.cp.base.bean.e();
            r43.i(r122.sender);
            r43.h(r122.receiver);
            Long r44 = r122.prop_id;
            Intrinsics.checkNotNullExpressionValue(r44, "it.prop_id");
            r43.g(r44.longValue());
            Long r123 = r122.ddl;
            Intrinsics.checkNotNullExpressionValue(r123, "it.ddl");
            r43.f(r123.longValue());
            StringBuilder r124 = new StringBuilder();
            r124.append("onNotify kCpUriCpInvite ");
            UserInfo r45 = r43.d();
            if (r45 == null) goto L51;
            Long r46 = r45.uid;
        L52:
            r124.append(r46);
            r124.append(", ");
            UserInfo r47 = r43.c();
            if (r47 == null) goto L55;
            r5 = r47.uid;
        L55:
            r124.append(r5);
            com.yy.base.logger.m.l("CpService", r124.toString(), new Object[0]);
            Iterator r125 = CpService.f(r42).iterator();
        L57:
            if (r125.hasNext() == false) goto L184;
            ((com.yy.hiyo.cp.base.a.b) r125.next()).r4(r43);
            goto L57
        L184:
            return;
        L51:
            r46 = null;
            goto L52
        L169:
            return;
        L27:
            if (r0.intValue() != r4) goto L41;
            GiftTrigger r126 = r14.gift_trigger;
            if (r126 == null) goto L168;
            CpService r48 = this.a;
            com.yy.hiyo.cp.base.bean.d r49 = new com.yy.hiyo.cp.base.bean.d();
            r49.f(r126.sender);
            r49.e(r126.receiver);
            Long r127 = r126.prop_id;
            Intrinsics.checkNotNullExpressionValue(r127, "it.prop_id");
            r49.d(r127.longValue());
            StringBuilder r128 = new StringBuilder();
            r128.append("onNotify kCpUriTrigger ");
            UserInfo r50 = r49.c();
            if (r50 == null) goto L33;
            Long r51 = r50.uid;
        L34:
            r128.append(r51);
            r128.append(", ");
            UserInfo r52 = r49.b();
            if (r52 == null) goto L37;
            r5 = r52.uid;
        L37:
            r128.append(r5);
            com.yy.base.logger.m.l("CpService", r128.toString(), new Object[0]);
            Iterator r129 = CpService.f(r48).iterator();
        L39:
            if (r129.hasNext() == false) goto L183;
            ((com.yy.hiyo.cp.base.a.b) r129.next()).B7(r49);
            goto L39
        L183:
            return;
        L33:
            r51 = null;
            goto L34
        L168:
            return;
        L6:
            if (r0.intValue() != r3) goto L23;
            BeCouple r53 = r14.be_couple;
            if (r53 == null) goto L20;
            CpService r54 = this.a;
            com.yy.hiyo.cp.base.bean.b r55 = new com.yy.hiyo.cp.base.bean.b();
            r55.j(r53.sender);
            r55.i(r53.receiver);
            ECpType r56 = r53.cp_type;
            Intrinsics.checkNotNullExpressionValue(r56, "it.cp_type");
            r55.f(r56);
            String r57 = r53.jump_url;
            Intrinsics.checkNotNullExpressionValue(r57, "it.jump_url");
            r55.g(r57);
            String r58 = r53.msg;
            Intrinsics.checkNotNullExpressionValue(r58, "it.msg");
            r55.h(r58);
            StringBuilder r59 = new StringBuilder();
            r59.append("onNotify kCpUriBeCouple ");
            UserInfo r60 = r55.e();
            if (r60 == null) goto L12;
            Long r61 = r60.uid;
        L13:
            r59.append(r61);
            r59.append(", ");
            UserInfo r62 = r55.d();
            if (r62 == null) goto L16;
            r5 = r62.uid;
        L16:
            r59.append(r5);
            com.yy.base.logger.m.b("CpService", r59.toString(), new Object[0]);
            Iterator r63 = CpService.f(r54).iterator();
        L18:
            if (r63.hasNext() == false) goto L20;
            ((com.yy.hiyo.cp.base.a.b) r63.next()).c5(r55);
            goto L18
        L12:
            r61 = null;
        L20:
            r112 = r14.add_cp_msg;
            if (r112 != null) goto L22;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.couples";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((CoupleNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        n = new a(null);
    }

    public CpService(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = "";
        this.c = -1;
        this.f = new CpModuleData();
        this.g = new ArrayList();
        this.h = k.b(CpService$cpMicPrivilegeData$2.INSTANCE);
        this.i = k.b(CpService$cpMicRpcService$2.INSTANCE);
        this.j = k.b(CpService$rpcService$2.INSTANCE);
        this.k = new CpApplyManager(r2);
        this.l = k.b(CpService$cpListPage$2.INSTANCE);
        this.m = new e(this);
        z.i().p(com.yy.framework.core.e.s, this);
        z.i().p(com.yy.framework.core.e.r, this);
    }

    private final void A() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        x().a(new GetApplyCountReq()).a().a(new CpService$reqApplyCount$1(this)).a(CpService$reqApplyCount$2.INSTANCE);
    }

    private final CpMicHeadSvga D(CpEffect r8) {
        CpMicHeadSvga r0 = new CpMicHeadSvga();
        e0 r1 = this.d;
        Object r3 = null;
        if (r1 == null) goto L7;
        i1 r2 = r1.A3();
        if (r2 == null) goto L7;
        Long r4 = r8.effect_id;
        Intrinsics.checkNotNullExpressionValue(r4, "effect_id");
        MicwaveConf r5 = r2.Xd(r4.longValue());
    L8:
        if (r5 == null) goto L28;
        List<ResourceUrl> r6 = r5.urls;
        if (r6 == null) goto L28;
        Iterator<T> r7 = r6.iterator();
    L13:
        if (r7.hasNext() == false) goto L23;
        Object r9 = r7.next();
        Integer r10 = ((ResourceUrl) r9).resource_type;
        int r11 = EResourceType.RESOURCE_SVGA.getValue();
        if (r10 != null) goto L18;
    L20:
        boolean r12 = false;
    L21:
        if (r12 == false) goto L13;
        r3 = r9;
        goto L23
    L18:
        if (r10.intValue() != r11) goto L20;
        r12 = true;
    L23:
        ResourceUrl r13 = (ResourceUrl) r3;
        if (r13 == null) goto L28;
        String r14 = r13.url;
        if (r14 == null) goto L28;
        r0.setEffectSvgaUrl(r14);
    L28:
        Long r15 = r8.uid;
        Intrinsics.checkNotNullExpressionValue(r15, "uid");
        r0.setUid(r15.longValue());
        Long r16 = r8.cp.uid;
        Intrinsics.checkNotNullExpressionValue(r16, "cp.uid");
        r0.setCpUid(r16.longValue());
        Long r17 = r8.effect_id;
        Intrinsics.checkNotNullExpressionValue(r17, "effect_id");
        r0.setEffectId(r17.longValue());
        String r18 = r8.cp.avatar;
        Intrinsics.checkNotNullExpressionValue(r18, "cp.avatar");
        r0.setCpHeadUrl(r18);
        Long r19 = r8.remain;
        Intrinsics.checkNotNullExpressionValue(r19, "remain");
        r0.setRemain(r19.longValue());
        Long r20 = r8.expire_ts;
        Intrinsics.checkNotNullExpressionValue(r20, "expire_ts");
        r0.setExprire(r20.longValue());
        return r0;
    L7:
        r5 = null;
        goto L8
    }

    private final List<CpMicHeadSvga> E(List<CpEffect> r3) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(D((CpEffect) r4.next()));
        goto L4
    L6:
        return r0;
    }

    private final List<com.yy.hiyo.cp.base.bean.cpmicprivilege.c> H(List<CpPropMeta> r6) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        CpPropMeta r1 = (CpPropMeta) r7.next();
        Integer r3 = r1.gift.reward_id;
        Intrinsics.checkNotNullExpressionValue(r3, "it.gift.reward_id");
        int r4 = r3.intValue();
        String r2 = r1.resource_url;
        Intrinsics.checkNotNullExpressionValue(r2, "it.resource_url");
        r0.add(new com.yy.hiyo.cp.base.bean.cpmicprivilege.c(r4, r2));
        goto L4
    L6:
        return r0;
    }

    private final void N(AddCpNumMsg r2) {
        this.f.setCpInfo(J(r2));
    }

    private final void O(long r4) {
        this.f.setCpApplyCount(r4);
        com.yy.base.logger.m.l("CpService", "updateCpApplyCount cpApplyCount " + r4, new Object[0]);
        ((com.yy.hiyo.relation.base.friend.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.friend.a.class)).Sz(com.yy.appbase.account.b.n()).h(r4);
    }

    private final void R(CpMicHeadSvga r9) {
        List<CpMicHeadSvga> r0 = t().getCpUidEffctList();
        CpMicHeadSvga r1 = null;
        Object r2 = null;
        if (r0 == null) goto L14;
        Iterator<T> r3 = r0.iterator();
    L6:
        if (r3.hasNext() == false) goto L13;
        Object r4 = r3.next();
        if (((CpMicHeadSvga) r4).getUid() != r9.getUid()) goto L10;
        boolean r5 = true;
    L11:
        if (r5 == false) goto L6;
        r2 = r4;
        goto L13
    L10:
        r5 = false;
    L13:
        r1 = (CpMicHeadSvga) r2;
    L14:
        if (r1 != null) goto L16;
    L19:
        r9.reset();
        return;
    L16:
        if (r1.isExpire() == true) goto L19;
        r9.copy(r1);
    }

    private final void S(CpPrivilegeInfo r4, boolean r5, boolean r6) {
        Long r0 = r4.cp_info.uid;
        Long r7 = r4.other_cp_info.uid;
        LinkedHashMap r1 = new LinkedHashMap();
        r1.putAll(this.f.getCpSeatData().getCpSeatIndex());
        if (r5 == true) goto L5;
        r1.remove(r0);
        r1.remove(r7);
    L11:
        this.f.getCpSeatData().setCpSeatIndex(r1);
        return;
    L5:
        if (r1.containsKey(r0) == true) goto L8;
        Boolean r8 = Boolean.valueOf(r6);
        Intrinsics.checkNotNullExpressionValue(r0, "uid");
        r1.put(r0, r8);
    L8:
        if (r1.containsKey(r7) == true) goto L11;
        Boolean r9 = Boolean.valueOf(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "otherUid");
        r1.put(r7, r9);
        goto L11
    }

    static /* synthetic */ void T(CpService r0, CpPrivilegeInfo r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        r0.S(r1, r2, r3);
    }

    public static final /* synthetic */ CpApplyManager b(CpService r0) {
        return r0.k;
    }

    public static final /* synthetic */ r.d c(CpService r0) {
        return r0.s();
    }

    private final void clear() {
        com.yy.base.logger.m.l("CpService", "clear " + this.b, new Object[0]);
        this.b = "";
        this.d = null;
        this.g.clear();
        t().reset();
        this.f.getCpSeatData().reset();
    }

    public static final /* synthetic */ CpMicPrivilegeData d(CpService r0) {
        return r0.t();
    }

    public static final /* synthetic */ CpModuleData e(CpService r0) {
        return r0.f;
    }

    public static final /* synthetic */ List f(CpService r0) {
        return r0.g;
    }

    public static final /* synthetic */ void h(CpService r0, r.d r1, Page r2) {
        r0.y(r1, r2);
    }

    public static final /* synthetic */ void i(CpService r0) {
        r0.A();
    }

    public static final /* synthetic */ List l(CpService r0, List r1) {
        return r0.H(r1);
    }

    public static final /* synthetic */ void n(CpService r0, AddCpNumMsg r1) {
        r0.N(r1);
    }

    public static final /* synthetic */ void p(CpService r0, long r1) {
        r0.O(r1);
    }

    public static final /* synthetic */ void q(CpService r0, CpPrivilegeInfo r1, boolean r2, boolean r3) {
        r0.S(r1, r2, r3);
    }

    private final r.d s() {
        return (r.d) this.l.getValue();
    }

    private final CpMicPrivilegeData t() {
        return (CpMicPrivilegeData) this.h.getValue();
    }

    private final net.ihago.money.api.micwave.a u() {
        return (net.ihago.money.api.micwave.a) this.i.getValue();
    }

    private final void v() {
        GetSeatPrivilegeCouplesReq r0 = new GetSeatPrivilegeCouplesReq.Builder().cid(this.b).build();
        r.o().I(this.b, r0, new b(this));
    }

    private final net.ihago.money.api.couples.a x() {
        return (net.ihago.money.api.couples.a) this.j.getValue();
    }

    private final void y(r.d r5, Page r6) {
        if (r6 != null) goto L4;
        long r0 = 0;
        r5.a = 0;
        r5.b = 0;
        r5.c = 20;
    L5:
        r5.d = r0;
        return;
    L4:
        Long r1 = r6.snap;
        Intrinsics.checkNotNullExpressionValue(r1, "serverPage.snap");
        r5.a = r1.longValue();
        Long r2 = r6.offset;
        Intrinsics.checkNotNullExpressionValue(r2, "serverPage.offset");
        r5.b = r2.longValue();
        Long r3 = r6.limit;
        Intrinsics.checkNotNullExpressionValue(r3, "serverPage.limit");
        r5.c = r3.longValue();
        Long r7 = r6.total;
        Intrinsics.checkNotNullExpressionValue(r7, "serverPage.total");
        r0 = r7.longValue();
        goto L5
    }

    static /* synthetic */ void z(CpService r0, r.d r1, Page r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L5;
        r2 = null;
    L5:
        r0.y(r1, r2);
    }

    public void C() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        r.o().B(this.m);
        x().d(new GetUserCpCountReq(Long.valueOf(com.yy.appbase.account.b.n()))).a().a(new CpService$reqCpCount$1(this)).a(CpService$reqCpCount$2.INSTANCE);
    }

    @Override // com.yy.hiyo.cp.base.a
    public void FB(long r3, long r5, @Nullable final com.yy.base.callback.a<GetUserCpInfoRes> r7) {
        x().e(new GetUserCpInfoReq(Long.valueOf(r3), Long.valueOf(r5))).a().a(new CpService$reqMeCpInfo$1(this, r7)).a(new CpService$reqMeCpInfo$2(r7));
    }

    @Override // com.yy.hiyo.cp.base.a
    public void G() {
        com.yy.weight.extensions.k.w(this, new CpService$initData$1(this));
    }

    @Override // com.yy.hiyo.cp.base.a
    @NotNull
    public CpModuleData Iq() {
        return this.f;
    }

    @NotNull
    public final com.yy.hiyo.cp.base.bean.a J(@NotNull AddCpNumMsg r30) {
        Intrinsics.checkNotNullParameter(r30, "<this>");
        Long r3 = r30.uid;
        Intrinsics.checkNotNullExpressionValue(r3, "uid");
        long r4 = r3.longValue();
        Long r5 = r30.cp_uid;
        Intrinsics.checkNotNullExpressionValue(r5, "cp_uid");
        long r6 = r5.longValue();
        Long r7 = r30.cp_num;
        Intrinsics.checkNotNullExpressionValue(r7, "cp_num");
        long r8 = r7.longValue();
        Long r9 = r30.add_cp_num;
        Intrinsics.checkNotNullExpressionValue(r9, "add_cp_num");
        long r10 = r9.longValue();
        Long r11 = r30.cp_level;
        Intrinsics.checkNotNullExpressionValue(r11, "cp_level");
        long r12 = r11.longValue();
        Long r13 = r30.level_start;
        Intrinsics.checkNotNullExpressionValue(r13, "level_start");
        long r14 = r13.longValue();
        Long r15 = r30.level_end;
        Intrinsics.checkNotNullExpressionValue(r15, "level_end");
        long r16 = r15.longValue();
        Long r1 = r30.accompany_interval;
        Intrinsics.checkNotNullExpressionValue(r1, "accompany_interval");
        long r17 = r1.longValue();
        Long r2 = r30.accompany_again_interval;
        Intrinsics.checkNotNullExpressionValue(r2, "accompany_again_interval");
        long r19 = r2.longValue();
        Long r18 = r30.next_add_cp_num;
        Intrinsics.checkNotNullExpressionValue(r18, "next_add_cp_num");
        long r21 = r18.longValue();
        Boolean r20 = r30.is_today_limit;
        Intrinsics.checkNotNullExpressionValue(r20, "is_today_limit");
        boolean r23 = r20.booleanValue();
        String r22 = r30.level_name;
        Intrinsics.checkNotNullExpressionValue(r22, "level_name");
        String r24 = r30.new_level_bg;
        Intrinsics.checkNotNullExpressionValue(r24, "new_level_bg");
        String r0 = r30.jump_url;
        Intrinsics.checkNotNullExpressionValue(r0, "jump_url");
        return new com.yy.hiyo.cp.base.bean.a(r4, r6, r8, r10, r12, r14, r16, r17, r19, r21, r23, r22, r24, r0);
    }

    @Override // com.yy.hiyo.cp.base.a
    public void Jq(@Nullable final com.yy.base.callback.a<CpMicPrivilegeData> r4) {
        u().b(new GetRoomCpMicEffectReq(this.b)).d(this.b).a().a(new CpService$getCpMicEffect$1(this, r4)).a(new CpService$getCpMicEffect$2(this, r4));
    }

    @NotNull
    public final com.yy.hiyo.cp.base.bean.f K(@NotNull CpStatusInfo r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        CoupleInfo r0 = r3.info;
        Intrinsics.checkNotNullExpressionValue(r0, "info");
        Integer r5 = r3.status;
        Intrinsics.checkNotNullExpressionValue(r5, "status");
        return new com.yy.hiyo.cp.base.bean.f(r0, r5.intValue());
    }

    @Override // com.yy.hiyo.cp.base.a
    @NotNull
    public CpSeatData K5(boolean r3, @Nullable com.yy.appbase.callback.b<CpSeatData> r4) {
        if (r3 == false) goto L5;
        GetGiftPanelReq r5 = new GetGiftPanelReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        r.o().H(r5, new c(this, r4));
    L5:
        return this.f.getCpSeatData();
    }

    @Override // com.yy.hiyo.cp.base.a
    @NotNull
    public CpMicHeadSvga KC(long r4, int r6) {
        CpMicHeadSvga r0 = t().getCpSeatEffectMap().get(Integer.valueOf(r6));
        if (r0 != null) goto L6;
        r0 = new CpMicHeadSvga();
    L6:
        if (t().getCpSeatEffectMap().containsKey(Integer.valueOf(r6)) == true) goto L9;
        Integer r7 = Integer.valueOf(r6);
        t().getCpSeatEffectMap().put(r7, r0);
    L9:
        if (r0.getUid() == r4) goto L11;
        r0.setUid(r4);
        R(r0);
    L11:
        return r0;
    }

    @Override // com.yy.hiyo.cp.base.a
    public void Tp() {
        if (this.f.getCpGiftList() == null) goto L6;
        com.yy.base.logger.m.l("CpService", "reqCpGiftIds return", new Object[0]);
        return;
    L6:
        x().b(new GetCpGiftReq()).a().a(new CpService$reqCpGiftIds$1(this));
    }

    @Override // com.yy.hiyo.cp.base.a
    public void XB(@NotNull e0 r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "channel");
        com.yy.base.logger.m.l("CpService", "initService " + this.b + " pluginMode " + r5, new Object[0]);
        clear();
        this.d = r4;
        String r6 = r4.e();
        Intrinsics.checkNotNullExpressionValue(r6, "channel.channelId");
        this.b = r6;
        this.c = r5;
        v();
    }

    @Override // com.yy.hiyo.cp.base.a
    public void aJ(@NotNull com.yy.hiyo.cp.base.a.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.g.contains(r2) == true) goto L6;
        this.g.add(r2);
        return;
    }

    @Override // com.yy.hiyo.cp.base.a
    public void cu(final boolean r6, @Nullable final com.yy.base.callback.a<n<com.yy.hiyo.cp.base.bean.f>> r7) {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (r6 == true) goto L7;
        z(this, s(), null, 1, null);
    L7:
        x().c(new GetCpListReq(r.z(s()), Long.valueOf(com.yy.appbase.account.b.n()))).a().a(new CpService$reqMeCpList$1(this, r6, r7));
    }

    @Override // com.yy.hiyo.cp.base.a
    @NotNull
    public CpMicPrivilegeData fB() {
        return t();
    }

    @Override // com.yy.hiyo.cp.base.a
    public boolean gg(long r2) {
        Map<Long, Long> r0 = this.f.getCpUidMap();
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.containsKey(Long.valueOf(r2));
    }

    @Override // com.yy.hiyo.cp.base.a
    public void h6(@NotNull List<CpEffect> r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        t().setCpUidEffctList(E(r2));
        Iterator<Map.Entry<Integer, CpMicHeadSvga>> r3 = t().getCpSeatEffectMap().entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        R(r3.next().getValue());
        goto L4
    }

    @Override // com.yy.hiyo.cp.base.a
    public void l5(@NotNull com.yy.hiyo.cp.base.a.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.g.contains(r2) == false) goto L6;
        this.g.remove(r2);
        return;
    }

    @Override // com.yy.hiyo.cp.base.a
    public void m2(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.base.logger.m.l("CpService", "destroyService " + r4, new Object[0]);
        if (Intrinsics.c(r4, this.b) == false) goto L6;
        clear();
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r5) {
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L18;
        if (r5 != null) goto L11;
    L13:
        r0 = false;
    L14:
        if (r0 == true) goto L18;
        this.f.clean();
        return;
    L11:
        if (r5.a != com.yy.framework.core.e.s) goto L13;
    L18:
        if (r5.a != com.yy.framework.core.e.s) goto L20;
        this.f.clean();
    L20:
        G();
        return;
    L5:
        if (r5.a != com.yy.framework.core.e.k) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.cp.base.a
    public void uz(long r3, int r5, @Nullable com.yy.appbase.callback.b<g> r6) {
        DataCardReq r7 = new DataCardReq.Builder().uid(Long.valueOf(r3)).play_type(Integer.valueOf(r5)).build();
        r.o().H(r7, new d(r3, r6));
    }

    @Override // com.yy.hiyo.cp.base.a
    public void zN(@Nullable final com.yy.base.callback.a<com.yy.hiyo.cp.base.bean.cpmicprivilege.a> r4) {
        if (t().getCpMicConfigData() == null) goto L8;
        com.yy.base.logger.m.l("CpService", "getCpMicEffectConfig return", new Object[0]);
        if (r4 == null) goto L10;
        r4.onResponse(t().getCpMicConfigData());
        return;
    L10:
        return;
    L8:
        u().a(new GetCpMicEffectConfigReq()).d(this.b).a().a(new CpService$getCpMicEffectConfig$1(this, r4)).a(new CpService$getCpMicEffectConfig$2(this, r4));
    }
}
