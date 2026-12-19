package com.yy.hiyo.channel.service.family;

import android.text.TextUtils;
import androidx.lifecycle.t;
import biz.IMMsgSection;
import biz.IMSecType;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.FamilyData;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.a0;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.y;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.service.h0;
import com.yy.hiyo.channel.base.service.i0;
import com.yy.hiyo.channel.base.service.l0;
import com.yy.hiyo.channel.base.service.v1;
import com.yy.hiyo.proto.r;
import common.ERet;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import moneycom.yy.hiyo.proto.User;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.GetFamilyConditionReq;
import net.ihago.channel.srv.mgr.GetFamilyConditionRes;
import net.ihago.channel.srv.mgr.GetFamilyConfigReq;
import net.ihago.channel.srv.mgr.GetFamilyConfigRes;
import net.ihago.channel.srv.mgr.GetFamilyModifyLimitReq;
import net.ihago.channel.srv.mgr.GetFamilyModifyLimitRes;
import net.ihago.channel.srv.mgr.GetFamilyRoomListReq;
import net.ihago.channel.srv.mgr.GetFamilyRoomListRes;
import net.ihago.channel.srv.mgr.GetJoinApplyStatusReq;
import net.ihago.channel.srv.mgr.GetJoinApplyStatusRes;
import net.ihago.channel.srv.mgr.PartyInfoChannel;
import net.ihago.channel.srv.mgr.SendFamilyCallMsgReq;
import net.ihago.channel.srv.mgr.SendFamilyCallMsgRes;
import net.ihago.money.api.family.CallJoinAlreadyRoomReq;
import net.ihago.money.api.family.CallJoinAlreadyRoomRes;
import net.ihago.money.api.family.FamilyFunctionType;
import net.ihago.money.api.family.FamilyLvConf;
import net.ihago.money.api.family.FamilyLvInfo;
import net.ihago.money.api.family.GetFamilyBaseInfoReq;
import net.ihago.money.api.family.GetFamilyBaseInfoRes;
import net.ihago.money.api.family.GetFamilyProfile4AppReq;
import net.ihago.money.api.family.GetFamilyProfile4AppRes;
import net.ihago.money.api.family.GetFamilyProfileRes;
import net.ihago.money.api.family.IsAlmostDisbandReq;
import net.ihago.money.api.family.IsAlmostDisbandRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilyService extends com.yy.hiyo.channel.service.a implements g0 {

    @NotNull
    public static final a i = null;

    @NotNull
    private static final Map<Integer, t<FamilyLvConf>> j = null;

    @Nullable
    private static y k;

    @NotNull
    private CopyOnWriteArrayList<WeakReference<v1>> d;

    @NotNull
    private final Map<Long, t<Object>> f;

    @Nullable
    private z g;

    @NotNull
    private final kotlin.j h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@Nullable y r1) {
            FamilyService.Nh(r1);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<CallJoinAlreadyRoomRes> {
        final /* synthetic */ com.yy.appbase.common.e<Boolean> g;

        b(com.yy.appbase.common.e<Boolean> r1) {
            this.g = r1;
            super("callJoinInFamily");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CallJoinAlreadyRoomRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.base.logger.m.d("FamilyService", "callJoinInFamily error: " + r3, new Object[0]);
            com.yy.appbase.common.e<Boolean> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResult(Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CallJoinAlreadyRoomRes) r1, r2, r4);
        }

        public void x(@NotNull CallJoinAlreadyRoomRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("FamilyService", "callJoinInFamily response: " + r3, new Object[0]);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.y.k {
        final /* synthetic */ com.yy.hiyo.channel.base.service.y.k a;

        c(com.yy.hiyo.channel.base.service.y.k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.k
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "updateRoleJoinMode failed, channelId: " + r2 + " errorCode: " + r3 + " tips: " + r4, new Object[0]);
            ToastUtils.l(com.yy.base.g.b, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.k
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r2) {
            this.a.b(r2);
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<GetFamilyConfigRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;

        d(com.yy.appbase.callback.b<Boolean> r1) {
            this.g = r1;
        }

        private static final void A(boolean r2, String r3, int r4, com.yy.appbase.callback.b r5) {
            String r6 = "fetchFamilyCommonConfig retryWhenError canRetry:" + r2 + ", reason:" + r3 + ", code:" + r4;
            com.yy.base.logger.m.d("FamilyService", r6, new Object[0]);
            if (r5 == null) goto L6;
            r5.W8(-2, r6, new Object[0]);
            return;
        }

        private static final void B(boolean r3, com.yy.appbase.callback.b r4) {
            String r5 = "fetchFamilyCommonConfig retryWhenTimeout canRetry:" + r3;
            com.yy.base.logger.m.d("FamilyService", r5, new Object[0]);
            if (r4 == null) goto L6;
            r4.W8(-1, r5, new Object[0]);
            return;
        }

        public static /* synthetic */ void x(boolean r0, String r1, int r2, com.yy.appbase.callback.b r3) {
            A(r0, r1, r2, r3);
        }

        public static /* synthetic */ void y(boolean r0, com.yy.appbase.callback.b r1) {
            B(r0, r1);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean f(final boolean r3, @Nullable final String r4, final int r5) {
            final com.yy.appbase.callback.b<Boolean> r0 = this.g;
            u.W(new com.yy.hiyo.channel.service.family.c(r3, r4, r5, r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean g(final boolean r3) {
            final com.yy.appbase.callback.b<Boolean> r0 = this.g;
            u.W(new com.yy.hiyo.channel.service.family.b(r3, r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            z((GetFamilyConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            z((GetFamilyConfigRes) r1, r2, r4);
        }

        public void z(@NotNull GetFamilyConfigRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("FamilyService", "fetchFamilyCommonConfig " + r4.show_entry + ", " + r4.leave_family_froze + ", code:" + r5 + ", msg:" + r7, new Object[0]);
            a r6 = FamilyService.i;
            Boolean r0 = r4.show_entry;
            Intrinsics.checkNotNullExpressionValue(r0, "message.show_entry");
            boolean r1 = r0.booleanValue();
            Integer r2 = r4.leave_family_froze;
            Intrinsics.checkNotNullExpressionValue(r2, "message.leave_family_froze");
            r6.a(new y(r1, r2.intValue()));
            com.yy.appbase.callback.b<Boolean> r8 = this.g;
            if (r8 == null) goto L6;
            r8.O1(Boolean.valueOf(Intrinsics.c(r4.show_entry, Boolean.TRUE)), new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class e implements h0 {
        final /* synthetic */ h0 a;
        final /* synthetic */ FamilyService b;

        e(h0 r1, FamilyService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.a
        public void a(int r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "errorMsg");
            h0 r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.h0
        public void b(@NotNull List<FamilyLvConf> r6) {
            Intrinsics.checkNotNullParameter(r6, "configList");
            FamilyService r0 = this.b;
            Iterator<T> r1 = r6.iterator();
        L4:
            if (r1.hasNext() == false) goto L8;
            FamilyLvConf r2 = (FamilyLvConf) r1.next();
            Integer r3 = r2.lv;
            Intrinsics.checkNotNullExpressionValue(r3, "it.lv");
            t<FamilyLvConf> r4 = r0.wf(r3.intValue());
            if (Intrinsics.c(r4.f(), r2) == true) goto L4;
            r4.q(r2);
            goto L4
        L8:
            h0 r5 = this.a;
            if (r5 == null) goto L17;
            r5.b(r6);
            return;
        }
    }

    @SourceDebugExtension
    public static final class f extends com.yy.hiyo.proto.callback.k<GetFamilyRoomListRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<List<f1>> h;

        f(String r1, com.yy.appbase.callback.b<List<f1>> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFamilyRoomListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.appbase.callback.b<List<f1>> r0 = this.h;
            if (r0 == null) goto L6;
            r0.W8(-2, "fetchFamilyMemberLivingChannels cid:" + this.g + ", code:" + r6 + ", reasson:" + r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFamilyRoomListRes) r1, r2, r4);
        }

        public void x(@NotNull GetFamilyRoomListRes r21, long r22, @Nullable String r24) {
            Intrinsics.checkNotNullParameter(r21, CrashHianalyticsData.MESSAGE);
            super.w(r21, r22, r24);
            StringBuilder r2 = new StringBuilder();
            r2.append("fetchFamilyMemberLivingChannels cid:");
            r2.append(this.g);
            r2.append(", message:");
            List<PartyInfoChannel> r3 = r21.channels;
            if (r3 == null) goto L5;
            Integer r4 = Integer.valueOf(r3.size());
        L6:
            r2.append(r4);
            r2.append(", code:");
            r2.append(r22);
            r2.append(", msg:");
            r2.append(r24);
            String r5 = r2.toString();
            com.yy.base.logger.m.l("FamilyService", r5, new Object[0]);
            if (r.u(r22) == false) goto L25;
            ArrayList r6 = new ArrayList();
            List<PartyInfoChannel> r1 = r21.channels;
            if (r1 == null) goto L22;
            Iterator<T> r7 = r1.iterator();
        L12:
            if (r7.hasNext() == false) goto L22;
            PartyInfoChannel r8 = (PartyInfoChannel) r7.next();
            ChannelInfo r9 = com.yy.hiyo.channel.base.a.m(r8.cinfo);
            Intrinsics.checkNotNullExpressionValue(r9, "obtianChannelInfo(it.cinfo)");
            ChannelPluginData r10 = com.yy.hiyo.channel.base.a.f(r8.plugin_info, "", "");
            Intrinsics.checkNotNullExpressionValue(r10, "obtainPluginData(it.plugin_info, \"\", \"\")");
            Integer r11 = r8.onlines;
            if (r11 == null) goto L16;
            long r12 = r11.intValue();
        L17:
            List r13 = r8.show_uids;
            if (r13 == null) goto L20;
            Intrinsics.checkNotNullExpressionValue(r13, "it.show_uids");
        L21:
            r6.add(new f1(r9, r10, r12, r13, false, null, 0, null, null, 0, 1008, null));
            goto L12
        L20:
            r13 = new ArrayList();
            goto L21
        L16:
            r12 = 0;
        L22:
            com.yy.appbase.callback.b<List<f1>> r14 = this.h;
            if (r14 == null) goto L32;
            r14.O1(r6, new Object[0]);
            return;
        L32:
            return;
        L25:
            com.yy.appbase.callback.b<List<f1>> r15 = this.h;
            if (r15 == null) goto L34;
            r15.W8(-1, r5, new Object[0]);
            return;
        L34:
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<GetFamilyProfile4AppRes> {
        final /* synthetic */ FamilyService g;
        final /* synthetic */ i0 h;

        g(FamilyService r1, i0 r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFamilyProfile4AppRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            if (r2 != null) goto L5;
            r2 = "UnKnown";
        L5:
            i0 r0 = this.h;
            if (r0 == null) goto L9;
            r0.a(r3, r2);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFamilyProfile4AppRes) r1, r2, r4);
        }

        public void x(@NotNull GetFamilyProfile4AppRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            Map<Integer, Boolean> r4 = r2.family_functions;
            Intrinsics.checkNotNullExpressionValue(r4, "message.family_functions");
            if ((!r4.isEmpty()) == false) goto L5;
            FamilyService r6 = this.g;
            Map<Integer, Boolean> r7 = r2.family_functions;
            Intrinsics.checkNotNullExpressionValue(r7, "message.family_functions");
            FamilyService.Wh(r6, r7);
        L5:
            FamilyLvInfo r8 = r2.lv_info;
            Intrinsics.checkNotNullExpressionValue(r8, "message.lv_info");
            List<User> r9 = r2.top_members;
            Intrinsics.checkNotNullExpressionValue(r9, "message.top_members");
            Boolean r10 = r2.will_disband;
            Intrinsics.checkNotNullExpressionValue(r10, "message.will_disband");
            a0 r11 = new a0(r8, r9, r10.booleanValue());
            i0 r12 = this.h;
            if (r12 == null) goto L9;
            r12.c(r11);
            return;
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<GetFamilyBaseInfoRes> {
        final /* synthetic */ FamilyService g;
        final /* synthetic */ long h;
        final /* synthetic */ com.yy.appbase.callback.b<z> i;

        h(FamilyService r1, long r2, com.yy.appbase.callback.b<z> r4) {
            this.g = r1;
            this.h = r2;
            this.i = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFamilyBaseInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            com.yy.appbase.callback.b<z> r0 = this.i;
            if (r0 == null) goto L8;
            if (r3 != null) goto L6;
            r3 = "";
        L6:
            r0.W8(r4, r3, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFamilyBaseInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetFamilyBaseInfoRes r15, long r16, @Nullable String r18) {
            Intrinsics.checkNotNullParameter(r15, CrashHianalyticsData.MESSAGE);
            super.w(r15, r16, r18);
            if (r.u(r16) == false) goto L10;
            Integer r4 = r15.lv;
            Intrinsics.checkNotNullExpressionValue(r4, "message.lv");
            int r6 = r4.intValue();
            String r7 = r15.fid;
            Intrinsics.checkNotNullExpressionValue(r7, "message.fid");
            String r8 = r15.name;
            Intrinsics.checkNotNullExpressionValue(r8, "message.name");
            String r9 = r15.avatar;
            Intrinsics.checkNotNullExpressionValue(r9, "message.avatar");
            Long r5 = r15.score;
            Intrinsics.checkNotNullExpressionValue(r5, "message.score");
            long r10 = r5.longValue();
            FamilyService r11 = this.g;
            Integer r12 = r15.lv;
            Intrinsics.checkNotNullExpressionValue(r12, "message.lv");
            t<FamilyLvConf> r13 = r11.wf(r12.intValue());
            Integer r14 = r15.member_count;
            Intrinsics.checkNotNullExpressionValue(r14, "message.member_count");
            int r17 = r14.intValue();
            Integer r1 = r15.member_limit;
            Intrinsics.checkNotNullExpressionValue(r1, "message.member_limit");
            z r2 = new z(r6, r7, r8, r9, r10, r13, r17, r1.intValue());
            if (this.h != com.yy.appbase.account.b.n()) goto L7;
            FamilyService.Th(this.g, r2);
        L7:
            com.yy.appbase.callback.b<z> r3 = this.i;
            if (r3 == null) goto L18;
            r3.O1(r2, new Object[0]);
            return;
        L18:
            return;
        L10:
            com.yy.appbase.callback.b<z> r19 = this.i;
            if (r19 == null) goto L20;
            int r20 = (int) r16;
            if (r18 != null) goto L15;
            String r21 = "";
        L16:
            r19.W8(r20, r21, new Object[0]);
            return;
        L15:
            r21 = r18;
            goto L16
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.k<GetFamilyConditionRes> {
        final /* synthetic */ com.yy.appbase.common.e<GetFamilyConditionRes> g;

        i(com.yy.appbase.common.e<GetFamilyConditionRes> r1) {
            this.g = r1;
            super("getFamilyCondition");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFamilyConditionRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.base.logger.m.d("FamilyService", "getFamilyCondition error: " + r3, new Object[0]);
            com.yy.appbase.common.e<GetFamilyConditionRes> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResult(null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFamilyConditionRes) r1, r2, r4);
        }

        public void x(@NotNull GetFamilyConditionRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("FamilyService", "getFamilyCondition response: " + r3, new Object[0]);
            com.yy.appbase.common.e<GetFamilyConditionRes> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResult(r2);
            return;
        }
    }

    public static final class j extends com.yy.hiyo.proto.callback.k<GetFamilyModifyLimitRes> {
        final /* synthetic */ com.yy.appbase.common.e<GetFamilyModifyLimitRes> g;

        j(com.yy.appbase.common.e<GetFamilyModifyLimitRes> r1) {
            this.g = r1;
            super("GetFamilyModifyLimit");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFamilyModifyLimitRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.base.logger.m.d("FamilyService", "GetFamilyModifyLimit error: " + r3, new Object[0]);
            com.yy.appbase.common.e<GetFamilyModifyLimitRes> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResult(null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFamilyModifyLimitRes) r1, r2, r4);
        }

        public void x(@NotNull GetFamilyModifyLimitRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("FamilyService", "GetFamilyModifyLimit response: " + r3 + ", name=" + r2.name_toast + ", avatar=" + r2.avatar_toast, new Object[0]);
            com.yy.appbase.common.e<GetFamilyModifyLimitRes> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResult(r2);
            return;
        }
    }

    public static final class k extends com.yy.hiyo.proto.callback.k<GetJoinApplyStatusRes> {
        final /* synthetic */ l0 g;

        k(l0 r1) {
            this.g = r1;
        }

        private static final void A(boolean r2, String r3, int r4, l0 r5) {
            Intrinsics.checkNotNullParameter(r5, "$callback");
            String r6 = "getJoinApplyStatus retryWhenError canRetry:" + r2 + ", reason:" + r3 + ", code:" + r4;
            com.yy.base.logger.m.d("FamilyService", r6, new Object[0]);
            r5.b(-2, r6);
        }

        private static final void B(boolean r2, l0 r3) {
            Intrinsics.checkNotNullParameter(r3, "$callback");
            String r4 = "getJoinApplyStatus retryWhenTimeout canRetry:" + r2;
            com.yy.base.logger.m.d("FamilyService", r4, new Object[0]);
            r3.b(-1, r4);
        }

        public static /* synthetic */ void x(boolean r0, l0 r1) {
            B(r0, r1);
        }

        public static /* synthetic */ void y(boolean r0, String r1, int r2, l0 r3) {
            A(r0, r1, r2, r3);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean f(final boolean r3, @Nullable final String r4, final int r5) {
            final l0 r0 = this.g;
            u.W(new com.yy.hiyo.channel.service.family.d(r3, r4, r5, r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean g(final boolean r3) {
            final l0 r0 = this.g;
            u.W(new com.yy.hiyo.channel.service.family.e(r3, r0));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            z((GetJoinApplyStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            z((GetJoinApplyStatusRes) r1, r2, r4);
        }

        public void z(@NotNull GetJoinApplyStatusRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L6;
            l0 r5 = this.g;
            List<String> r7 = r3.apply_cids;
            Intrinsics.checkNotNullExpressionValue(r7, "message.apply_cids");
            r5.a(r7);
            return;
        L6:
            if (r4 != ECode.ALREADY_HAS_FAMILY.getValue()) goto L8;
            ChannelInfo r8 = com.yy.hiyo.channel.base.a.m(r3.cinfo);
            l0 r9 = this.g;
            Intrinsics.checkNotNullExpressionValue(r8, "channelInfo");
            r9.c(r8);
            return;
        L8:
            this.g.b(r4, "");
        }
    }

    public static final class l extends com.yy.hiyo.proto.callback.k<IsAlmostDisbandRes> {
        final /* synthetic */ com.yy.appbase.common.e<IsAlmostDisbandRes> g;

        l(com.yy.appbase.common.e<IsAlmostDisbandRes> r1) {
            this.g = r1;
            super("GetFamilyModifyLimit");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((IsAlmostDisbandRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.base.logger.m.d("FamilyService", "getIsAlmostDisband error: " + r3, new Object[0]);
            com.yy.appbase.common.e<IsAlmostDisbandRes> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResult(null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((IsAlmostDisbandRes) r1, r2, r4);
        }

        public void x(@NotNull IsAlmostDisbandRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            com.yy.base.logger.m.l("FamilyService", "getIsAlmostDisband response: " + r3 + ", name=" + r2.url, new Object[0]);
            com.yy.appbase.common.e<IsAlmostDisbandRes> r4 = this.g;
            if (r4 == null) goto L6;
            r4.onResult(r2);
            return;
        }
    }

    public static final class m extends com.yy.hiyo.proto.callback.k<SendFamilyCallMsgRes> {
        final /* synthetic */ com.yy.appbase.common.e<Long> g;

        m(com.yy.appbase.common.e<Long> r1) {
            this.g = r1;
            super("sendFamilyCall");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SendFamilyCallMsgRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.g.onResult(-10000L);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SendFamilyCallMsgRes) r1, r2, r4);
        }

        public void x(@NotNull SendFamilyCallMsgRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            int r4 = (int) r3;
            if (r4 != ERet.kRetSuccess.getValue()) goto L7;
            com.yy.appbase.common.e<Long> r6 = this.g;
            long r7 = 0;
        L5:
            r6.onResult(Long.valueOf(r7));
            return;
        L7:
            if (r4 != ECode.FAMILY_CALL_TOATL_LIMIT.getValue()) goto L10;
            r6 = this.g;
            r7 = 1939;
            goto L5
        L10:
            if (r4 != ECode.FAMILY_CALL_INTERVAL_LIMIT.getValue()) goto L13;
            r6 = this.g;
            r7 = 1940;
            goto L5
        L13:
            if (r4 != ECode.SENSITIVE.getValue()) goto L16;
            r6 = this.g;
            r7 = 1200;
            goto L5
        }
    }

    static {
        i = new a(null);
        j = new LinkedHashMap();
    }

    public FamilyService(@NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r3);
        this.d = new CopyOnWriteArrayList();
        this.f = new LinkedHashMap();
        this.h = kotlin.k.b(FamilyService$mData$2.INSTANCE);
        h5(null);
        Ab(null);
        t6(com.yy.appbase.account.b.n(), null);
    }

    public static final /* synthetic */ void Nh(y r0) {
        k = r0;
    }

    public static final /* synthetic */ void Th(FamilyService r0, z r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void Wh(FamilyService r0, Map r1) {
        r0.bi(r1);
    }

    private final FamilyData Zh() {
        return (FamilyData) this.h.getValue();
    }

    private final void bi(Map<Integer, Boolean> r6) {
        Iterator<Map.Entry<Integer, Boolean>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L17;
        Map.Entry<Integer, Boolean> r0 = r7.next();
        if (r0.getKey().intValue() == FamilyFunctionType.FUNCTION_TYPE_NONE.getValue()) goto L7;
        if (r0.getKey().intValue() == FamilyFunctionType.FUNCTION_TYPE_SCORE.getValue()) goto L10;
        if (r0.getKey().intValue() == FamilyFunctionType.FUNCTION_TYPE_COFFER.getValue()) goto L13;
        if (r0.getKey().intValue() != FamilyFunctionType.FUNCTION_TYPE_CALL.getValue()) goto L4;
        com.yy.base.logger.m.l("FamilyService", "updateFamilyData call:" + r0.getValue().booleanValue(), new Object[0]);
        Zh().setFuncCall(r0.getValue().booleanValue());
        goto L4
    L13:
        com.yy.base.logger.m.l("FamilyService", "updateFamilyData coffer:" + r0.getValue().booleanValue(), new Object[0]);
        Zh().setFuncCoffer(r0.getValue().booleanValue());
        goto L4
    L10:
        com.yy.base.logger.m.l("FamilyService", "updateFamilyData score:" + r0.getValue().booleanValue(), new Object[0]);
        Zh().setFuncScore(r0.getValue().booleanValue());
        goto L4
    L7:
        com.yy.base.logger.m.l("FamilyService", "updateFamilyData none:" + r0.getValue().booleanValue(), new Object[0]);
        Zh().setFuncNone(r0.getValue().booleanValue());
        goto L4
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void Ab(@Nullable com.yy.appbase.callback.b<Boolean> r4) {
        GetFamilyConfigReq r0 = new GetFamilyConfigReq.Builder().build();
        r.o().M(r0, new d(r4));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void B9(@NotNull String r2, long r3, @Nullable com.yy.appbase.common.e<GetFamilyConditionRes> r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        GetFamilyConditionReq r4 = new GetFamilyConditionReq.Builder().cid(r2).uid(Long.valueOf(r3)).build();
        r.o().M(r4, new i(r5));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void Ea(@Nullable v1 r4) {
        if (r4 == null) goto L13;
        Iterator<T> r0 = this.d.iterator();
    L5:
        if (r0.hasNext() == false) goto L14;
        WeakReference r1 = (WeakReference) r0.next();
        if (Intrinsics.c(r1.get(), r4) == false) goto L5;
        this.d.remove(r1);
        return;
    L14:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void F5(@NotNull String r4, @Nullable com.yy.appbase.callback.b<List<f1>> r5) {
        Intrinsics.checkNotNullParameter(r4, "fcid");
        com.yy.base.logger.m.l("FamilyService", "fetchFamilyMemberLivingChannels fcid:" + r4, new Object[0]);
        r.o().M(new GetFamilyRoomListReq.Builder().cid(r4).build(), new f(r4, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void Gc(@NotNull String r3, @Nullable com.yy.appbase.common.e<GetFamilyModifyLimitRes> r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        GetFamilyModifyLimitReq r5 = new GetFamilyModifyLimitReq.Builder().cid(r3).build();
        r.o().M(r5, new j(r4));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    @Nullable
    public y Qd() {
        return k;
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void W6(@NotNull String r2, @NotNull String r3, @Nullable com.yy.appbase.common.e<Boolean> r4) {
        Intrinsics.checkNotNullParameter(r2, "fid");
        Intrinsics.checkNotNullParameter(r3, "cid");
        CallJoinAlreadyRoomReq r5 = new CallJoinAlreadyRoomReq.Builder().fid(r2).rid(r3).build();
        r.o().M(r5, new b(r4));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void f(@NotNull FamilyGateInfo r3, @NotNull com.yy.hiyo.channel.base.service.y.k r4) {
        Intrinsics.checkNotNullParameter(r3, "gateInfo");
        Intrinsics.checkNotNullParameter(r4, "iUpdateFamilyGateCallBack");
        com.yy.hiyo.channel.base.service.y r0 = this.a.x();
        if (r0 == null) goto L6;
        r0.f(r3, new c(r4));
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void gd(@NotNull String r3, @Nullable i0 r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        GetFamilyProfile4AppReq r5 = new GetFamilyProfile4AppReq.Builder().fid(r3).build();
        r.o().M(r5, new g(this, r4));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void h5(@Nullable h0 r3) {
        com.yy.hiyo.channel.service.family.a.a.c(new e(r3, this));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void j9(@NotNull String r5, @Nullable com.yy.appbase.common.e<IsAlmostDisbandRes> r6) {
        Intrinsics.checkNotNullParameter(r5, "fid");
        IsAlmostDisbandReq r7 = new IsAlmostDisbandReq.Builder().fid(r5).build();
        com.yy.appbase.account.a.a().getLong("key_last_req_family_disband_data", System.currentTimeMillis());
        r.o().M(r7, new l(r6));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void ja(@NotNull com.yy.hiyo.channel.base.bean.family.a r5, @NotNull com.yy.appbase.common.e<Long> r6) {
        Intrinsics.checkNotNullParameter(r5, "familyCallInfo");
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (TextUtils.isEmpty(r5.a()) == true) goto L5;
        String r0 = r5.a();
    L6:
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.putOpt("roomId", r5.e());
        r1.putOpt("owner_avatar", r5.c());
        r1.putOpt("owner_nick", r5.d());
        r1.putOpt("desc", r0);
        r1.putOpt("start_time", Long.valueOf(s1.k()));
        r1.putOpt("fid", r5.b());
        IMMsgSection r2 = new IMMsgSection.Builder().content(r1.toString()).type(Integer.valueOf(IMSecType.IST_FAMILY_CALL_MSG.getValue())).build();
        SendFamilyCallMsgReq r7 = new SendFamilyCallMsgReq.Builder().to_fid(r5.b()).cseq(String.valueOf(System.currentTimeMillis())).section(r2).nick(r5.g()).avatar(r5.f()).build();
        r.o().M(r7, new m(r6));
        return;
    L5:
        r0 = x0.k(R.string.tips_family_call_panel_enter_room);
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    @NotNull
    public FamilyData k0() {
        return Zh();
    }

    @Override // com.yy.hiyo.channel.service.a
    public void qh(@Nullable String r3, @Nullable NotifyDataDefine.FamilyShowNotify r4) {
        super.qh(r3, r4);
        if (p1.G(r3) == false) goto L11;
        if (r4 == null) goto L17;
        Iterator<T> r0 = this.d.iterator();
    L7:
        if (r0.hasNext() == false) goto L18;
        v1 r1 = (v1) ((WeakReference) r0.next()).get();
        if (r1 == null) goto L7;
        Intrinsics.e(r3);
        r1.a(r3, r4);
        goto L7
    L18:
        return;
    L17:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void s8(@NotNull l0 r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetJoinApplyStatusReq r0 = new GetJoinApplyStatusReq.Builder().build();
        r.o().M(r0, new k(r4));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void t6(long r4, @Nullable com.yy.appbase.callback.b<z> r6) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.logger.m.l("FamilyService", "getFamilyByUid 被调用", new Object[0]);
    L5:
        GetFamilyBaseInfoReq r0 = new GetFamilyBaseInfoReq.Builder().uid(Long.valueOf(r4)).build();
        r.o().M(r0, new h(this, r4, r6));
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    public void u0(@NotNull GetFamilyProfileRes r3) {
        Intrinsics.checkNotNullParameter(r3, "res");
        Map<Integer, Boolean> r0 = r3.family_functions;
        Intrinsics.checkNotNullExpressionValue(r0, "res.family_functions");
        if ((!r0.isEmpty()) == false) goto L6;
        Map<Integer, Boolean> r4 = r3.family_functions;
        Intrinsics.checkNotNullExpressionValue(r4, "res.family_functions");
        bi(r4);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    @NotNull
    public t<FamilyLvConf> wf(int r3) {
        Map<Integer, t<FamilyLvConf>> r0 = j;
        t<FamilyLvConf> r1 = r0.get(Integer.valueOf(r3));
        if (r1 != null) goto L6;
        t<FamilyLvConf> r2 = new t();
        r0.put(Integer.valueOf(r3), r2);
        return r2;
    L6:
        return r1;
    }

    @Override // com.yy.hiyo.channel.base.service.g0
    @Nullable
    public z y6() {
        return this.g;
    }
}
