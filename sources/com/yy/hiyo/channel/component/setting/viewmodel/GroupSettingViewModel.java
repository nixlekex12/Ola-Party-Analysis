package com.yy.hiyo.channel.component.setting.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.appbase.unifyconfig.config.ja;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.n0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.service.b0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.service.k1;
import com.yy.hiyo.channel.base.service.o;
import com.yy.hiyo.channel.base.service.p;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.x;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.GetFamilyConditionRes;
import net.ihago.channel.srv.mgr.GetFamilyModifyLimitRes;
import net.ihago.ymicro.srv.fmgrowup.GetFamilyGrowUpInfoReq;
import net.ihago.ymicro.srv.fmgrowup.GetFamilyGrowUpInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GroupSettingViewModel {

    @NotNull
    public static final a d = null;

    @NotNull
    private final String a;

    @Nullable
    private com.yy.hiyo.channel.base.service.j b;

    @Nullable
    private com.yy.hiyo.channel.base.l c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {

        public static final class a {
            public static void a(@NotNull b r0, long r1, @Nullable String r3) {
            }
        }

        void b(long r1, @Nullable String r3);

        void d(@Nullable String r1, long r2, boolean r4);
    }

    public static final class c implements y.c {
        c() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "fetchChannelDetailInfoFromService channelId: " + r2 + " errorCode:" + r3 + " errorTips: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
        }
    }

    public static final class d implements y.c {
        d() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "channelId: " + r2 + " errorCode: " + r3 + " errorTips: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<GetFamilyGrowUpInfoRes> {
        final /* synthetic */ Function2<Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetFamilyGrowUpInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "getChannelLevel error code = " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetFamilyGrowUpInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetFamilyGrowUpInfoRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, "res");
            Function2<Long, String, Unit> r3 = this.g;
            Long r5 = r1.growup_info.level;
            Intrinsics.checkNotNullExpressionValue(r5, "res.growup_info.level");
            String r6 = r1.growup_info.medal_icon;
            Intrinsics.checkNotNullExpressionValue(r6, "res.growup_info.medal_icon");
            r3.invoke(r5, r6);
        }
    }

    public static final class f implements com.yy.appbase.callback.b<z> {
        final /* synthetic */ Function1<z, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super z, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable z r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            Function1<z, Unit> r4 = this.a;
            if (r4 == null) goto L6;
            r4.invoke(r2);
            return;
        }
    }

    public static final class g implements com.yy.appbase.common.e<GetFamilyModifyLimitRes> {
        final /* synthetic */ int a;

        g(int r1) {
            this.a = r1;
        }

        public void a(@Nullable GetFamilyModifyLimitRes r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            int r0 = this.a;
            if (r0 != 0) goto L7;
            Context r1 = com.yy.base.g.b;
            String r6 = r5.name_toast;
        L11:
            ToastUtils.p(r1, r6, 0, 17);
            return;
        L7:
            if (r0 != 1) goto L13;
            r1 = com.yy.base.g.b;
            r6 = r5.avatar_toast;
            goto L11
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(GetFamilyModifyLimitRes r1) {
            a(r1);
        }
    }

    public static final class h implements y.c {
        h() {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "channelId: " + r2 + " errorCode: " + r3 + " errorTips: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
        }
    }

    public static final class i implements d1.p {
        final /* synthetic */ b a;
        final /* synthetic */ boolean b;
        final /* synthetic */ Context c;
        final /* synthetic */ long d;
        final /* synthetic */ int e;

        i(b r1, boolean r2, Context r3, long r4, int r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r6;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "set role, channelId: " + r2 + " code: " + r3 + ", tips: " + r4 + " roleType: " + this.e, new Object[0]);
            ToastUtils.q(this.c, x0.k(R.string.tips_channel_join_net_error), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void c(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void d(@Nullable String r2, long r3, boolean r5) {
            this.a.d(r2, r3, r5);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void e(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void f() {
            if (this.b == false) goto L5;
            Context r0 = this.c;
            int r1 = R.string.tips_channel_master_limit;
        L6:
            ToastUtils.l(r0, r1);
            return;
        L5:
            r0 = this.c;
            r1 = R.string.tips_channel_members_limit;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void g(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "cId");
            this.a.d(r5, this.d, false);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void h(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            ToastUtils.q(this.c, x0.k(R.string.tips_channel_no_permission), 0);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void i() {
            ToastUtils.l(this.c, R.string.tips_channel_join_count_limit);
        }
    }

    public static final class j implements d1.q {
        final /* synthetic */ List<Long> a;
        final /* synthetic */ b b;
        final /* synthetic */ Context c;
        final /* synthetic */ int d;
        final /* synthetic */ String e;

        j(List<Long> r1, b r2, Context r3, int r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void a(@Nullable String r3, int r4, @Nullable String r5, @Nullable Exception r6) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "set roles failed, channelId: " + r3 + " code: " + r4 + ", tips: " + r5 + " roleType: " + this.d, new Object[0]);
            this.b.b((long) r4, r5);
            if (r4 != ECode.NO_PERMIT.getValue()) goto L7;
            Context r7 = this.c;
            String r8 = x0.k(R.string.tips_channel_no_permission);
        L5:
            ToastUtils.q(r7, r8, 0);
            return;
        L7:
            if (TextUtils.isEmpty(this.e) == true) goto L9;
            r7 = this.c;
            r8 = this.e;
            goto L5
        L9:
            ToastUtils.l(this.c, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void b(@Nullable String r7, @Nullable HashMap<Long, d1.r> r8) {
            if (r8 == null) goto L31;
            List<Long> r0 = this.a;
            b r1 = this.b;
            Context r2 = this.c;
            if (r8.size() <= 0) goto L32;
            boolean r4 = true;
            if ((!r0.isEmpty()) == false) goto L33;
            boolean r3 = false;
            d1.r r5 = r8.get(r0.get(0));
            if (r5 != null) goto L10;
        L12:
            r4 = false;
        L13:
            if (r4 == false) goto L18;
            long r6 = r0.get(0).longValue();
            d1.r r9 = r8.get(r0.get(0));
            if (r9 == null) goto L17;
            r3 = r9.c;
        L17:
            r1.d(r7, r6, r3);
            return;
        L18:
            d1.r r10 = r8.get(r0.get(0));
            if (r10 == null) goto L21;
            long r11 = r10.d;
        L22:
            r1.b(r11, null);
            if (r11 != ECode.ALREADY_HAS_FAMILY.getValue()) goto L27;
            Context r12 = com.yy.base.g.b;
            int r13 = R.string.tips_already_in_other_famill_short;
        L25:
            ToastUtils.l(r12, r13);
            return;
        L27:
            if (r11 != ECode.FAMILY_JOIN_APPLY_NOT_CONDITION.getValue()) goto L29;
            r12 = com.yy.base.g.b;
            r13 = R.string.family_lv_not_enough_short;
            goto L25
        L29:
            ToastUtils.l(r2, R.string.tips_channel_join_net_error);
            return;
        L21:
            r11 = 0;
            goto L22
        L10:
            if (r5.b != true) goto L12;
        L33:
            return;
        L32:
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void c(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void e(@Nullable String r1) {
        }
    }

    public static final class k implements com.yy.appbase.service.oos.b {
        final /* synthetic */ boolean a;
        final /* synthetic */ GroupSettingViewModel b;
        final /* synthetic */ y.h c;

        k(boolean r1, GroupSettingViewModel r2, y.h r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r3, int r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "updateChannelAvatar failed, code: " + r4, new Object[0]);
            y.h r6 = this.c;
            com.yy.hiyo.channel.base.service.j r0 = this.b.A();
            if (r0 == null) goto L5;
            String r1 = r0.e();
        L6:
            r6.a(r1, r4, "failed", r5);
            return;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r3) {
            StringBuilder r0 = new StringBuilder();
            if (r3 == null) goto L5;
            String r4 = r3.mUrl;
        L6:
            r0.append(r4);
            r0.append("");
            String r5 = r0.toString();
            if (this.a == false) goto L13;
            com.yy.hiyo.channel.base.service.j r1 = this.b.A();
            if (r1 == null) goto L19;
            y r2 = r1.x();
            if (r2 == null) goto L20;
            r2.D5(r5, this.c);
            return;
        L20:
            return;
        L19:
            return;
        L13:
            com.yy.hiyo.channel.base.service.j r6 = this.b.A();
            if (r6 == null) goto L22;
            y r7 = r6.x();
            if (r7 == null) goto L23;
            r7.od(r5, this.c);
            return;
        L23:
            return;
        L22:
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    public static final class l implements y.l {
        final /* synthetic */ Context a;

        l(Context r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "updateRoleJoinMode failed, channelId: " + r2 + " errorCode: " + r3 + " tips: " + r4, new Object[0]);
            ToastUtils.l(this.a, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ToastUtils.l(this.a, R.string.tips_channel_no_permission);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            com.yy.base.logger.m.l("GroupSettingViewModel", "updateRoleJoinMode failed, onContainSensitiveWord", new Object[0]);
            ToastUtils.l(this.a, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            b0.b(this, r1);
        }
    }

    public static final class m implements y.l {
        final /* synthetic */ Context a;

        m(Context r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "updateRoleJoinMode failed, channelId: " + r2 + " errorCode: " + r3 + " tips: " + r4, new Object[0]);
            ToastUtils.l(this.a, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ToastUtils.l(this.a, R.string.tips_channel_no_permission);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            com.yy.base.logger.m.l("GroupSettingViewModel", "updateRoleJoinMode failed, onContainSensitiveWord", new Object[0]);
            ToastUtils.l(this.a, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            b0.b(this, r1);
        }
    }

    public static final class n implements y.l {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> a;
        final /* synthetic */ Context b;

        n(com.yy.appbase.callback.b<Boolean> r1, Context r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
            com.yy.base.logger.m.l("GroupSettingViewModel", "updateTheme failed, channelId: " + r2 + " errorCode: " + r3 + " tips: " + r4, new Object[0]);
            ToastUtils.l(this.b, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            this.a.O1(Boolean.TRUE, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            ToastUtils.l(this.b, R.string.tips_channel_no_permission);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            ToastUtils.l(this.b, R.string.tips_channel_join_net_error);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            b0.b(this, r1);
        }
    }

    static {
        d = new a(null);
    }

    public GroupSettingViewModel(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "curGroupId");
        this.a = r4;
        c0 r0 = ServiceManagerProxy.d();
        com.yy.hiyo.channel.base.service.j r1 = null;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
    L6:
        this.c = r2;
        if (r2 == null) goto L9;
        r1 = r2.tm(r4);
    L9:
        this.b = r1;
        return;
    L5:
        r2 = null;
        goto L6
    }

    public static /* synthetic */ void U(GroupSettingViewModel r10, Context r11, long r12, int r14, String r15, boolean r16, b r17, String r18, int r19, Object r20) {
        if ((r19 & 64) == 0) goto L5;
        String r9 = "0";
    L6:
        r10.T(r11, r12, r14, r15, r16, r17, r9);
        return;
    L5:
        r9 = r18;
        goto L6
    }

    public static /* synthetic */ void W(GroupSettingViewModel r7, Context r8, List r9, int r10, String r11, b r12, String r13, int r14, Object r15) {
        if ((r14 & 32) == 0) goto L5;
        r13 = "0";
    L5:
        r7.V(r8, r9, r10, r11, r12, r13);
    }

    public static /* synthetic */ void a(String r0, Function1 r1) {
        n(r0, r1);
    }

    private final void m(final String r2, final Function1<? super String, Unit> r3) {
        u.q(new com.yy.hiyo.channel.component.setting.viewmodel.m(r2, r3));
    }

    private static final void n(String r4, Function1 r5) {
        Intrinsics.checkNotNullParameter(r4, "$path");
        Intrinsics.checkNotNullParameter(r5, "$callBack");
        String r0 = w1.L(r4);
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L19;
        r0 = ".jpg";
    L19:
        String r2 = w1.N(new File(r4), 1000);     // Catch: IOException -> L13
        Intrinsics.checkNotNullExpressionValue(r2, "getFileMD5String(File(path), 1000)");     // Catch: IOException -> L13
    L15:
        if (TextUtils.isEmpty(r2) == false) goto L17;
        r2 = com.yy.appbase.account.b.n() + '_' + n0.g(r4) + '_' + System.currentTimeMillis();
    L17:
        r5.invoke("groupChatBg/" + r2 + r0);
        return;
    L13:
        r2 = "";
        goto L15
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Nullable
    public final com.yy.hiyo.channel.base.service.j A() {
        return this.b;
    }

    public final int B() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L7;
        d1 r1 = r0.t3();
        if (r1 == null) goto L7;
        return r1.d4();
    L7:
        return 1;
    }

    public final void C(@NotNull d1.f r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.wd(r2);
        return;
    L9:
        return;
    }

    public final void D(@NotNull Function1<? super String, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RISK_TIPS_CONFIG);
        if ((r0 instanceof ja) == false) goto L5;
        String r1 = ((ja) r0).a().toString();
    L6:
        r3.invoke(r1);
        return;
    L5:
        r1 = "";
        goto L6
    }

    public final void E(long r2, @NotNull d1.f r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.pa(r2, r4);
        return;
    L9:
        return;
    }

    public final void F(@NotNull List<Long> r2, @NotNull d1.g r3) {
        Intrinsics.checkNotNullParameter(r2, "uidList");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.f9(r2, r3);
        return;
    L9:
        return;
    }

    public final boolean G() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L11;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L11;
        if (r2.mode != 1) goto L11;
        return true;
    L11:
        return false;
    }

    @Nullable
    public final Boolean H() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L11;
        y r1 = r0.x();
        if (r1 == null) goto L11;
        ChannelDetailInfo r2 = r1.a1();
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        return Boolean.valueOf(r3.isGroupParty());
    L11:
        return null;
    }

    public final boolean I() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L11;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L11;
        if (r2.mode != 15) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == true) goto L27;
        com.yy.hiyo.channel.base.service.j r4 = this.b;
        if (r4 == null) goto L22;
        com.yy.hiyo.channel.base.service.plugin.a r5 = r4.R2();
        if (r5 == null) goto L22;
        ChannelPluginData r6 = r5.yf();
        if (r6 == null) goto L22;
        if (r6.mode != 14) goto L22;
        boolean r7 = true;
    L23:
        if (r7 == true) goto L28;
        return false;
    L28:
        return true;
    L22:
        r7 = false;
        goto L23
    L27:
        return true;
    L11:
        r3 = false;
        goto L12
    }

    public final boolean J() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L9;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        if (r1.N() != true) goto L9;
        return true;
    L9:
        return false;
    }

    public final boolean K() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L7;
        d1 r1 = r0.t3();
        if (r1 == null) goto L7;
        return r1.J();
    L7:
        return false;
    }

    public final boolean L() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L9;
        ChannelPluginData r2 = r1.yf();
        if (r2 == null) goto L9;
        int r3 = r2.mode;
    L11:
        return ChannelDefine.l(r3);
    L9:
        r3 = -1;
        goto L11
    }

    public final boolean M(@Nullable Long r6) {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L12;
        d1 r1 = r0.t3();
        if (r1 == null) goto L12;
        if (r6 == null) goto L8;
        long r3 = r6.longValue();
    L10:
        if (r1.G8(r3) != true) goto L12;
        return true;
    L8:
        r3 = 0;
    L12:
        return false;
    }

    public final boolean N() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L7;
        y r1 = r0.x();
        if (r1 == null) goto L7;
        return r1.Nd();
    L7:
        return false;
    }

    public final void O(@Nullable final Function1<? super Boolean, Unit> r2) {
        w(new GroupSettingViewModel$needShowFamilyVault$1(this, r2));
    }

    public final void P(@Nullable com.yy.hiyo.channel.base.callback.h r2) {
        com.yy.hiyo.channel.base.l r0 = this.c;
        if (r0 == null) goto L6;
        r0.Fl(r2);
        return;
    }

    public final void Q(@NotNull String r2, @NotNull String r3, @NotNull k1 r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "nick");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        o r1 = r0.r3();
        if (r1 == null) goto L9;
        r1.B2(r2, r3, r4);
        return;
    L9:
        return;
    }

    public final void R(@NotNull String r2, boolean r3, @NotNull p r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        o r1 = r0.r3();
        if (r1 == null) goto L9;
        r1.Q3(r2, r3, r4);
        return;
    L9:
        return;
    }

    public final void S(boolean r2, @NotNull y.l r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.k2(r2, r3);
        return;
    L9:
        return;
    }

    public final void T(@NotNull Context r12, long r13, int r15, @NotNull String r16, boolean r17, @NotNull b r18, @NotNull String r19) {
        Intrinsics.checkNotNullParameter(r12, "mContext");
        Intrinsics.checkNotNullParameter(r16, "mErrorTips");
        Intrinsics.checkNotNullParameter(r18, "callback");
        Intrinsics.checkNotNullParameter(r19, "joinFrom");
        com.yy.hiyo.channel.base.service.j r1 = this.b;
        if (r1 == null) goto L8;
        d1 r9 = r1.t3();
        if (r9 == null) goto L9;
        r9.C2(r13, r15, r19, new i(r18, r17, r12, r13, r15));
        return;
    L9:
        return;
    }

    public final void V(@NotNull Context r10, @NotNull List<Long> r11, int r12, @NotNull String r13, @NotNull b r14, @NotNull String r15) {
        Intrinsics.checkNotNullParameter(r10, "mContext");
        Intrinsics.checkNotNullParameter(r11, "uidList");
        Intrinsics.checkNotNullParameter(r13, "mErrorTips");
        Intrinsics.checkNotNullParameter(r14, "callback");
        Intrinsics.checkNotNullParameter(r15, "joinFrom");
        HashMap<Long, Integer> r0 = new HashMap();
        Iterator<Long> r1 = r11.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.put(Long.valueOf(r1.next().longValue()), Integer.valueOf(r12));
        goto L4
    L6:
        com.yy.hiyo.channel.base.service.j r2 = this.b;
        if (r2 == null) goto L13;
        d1 r3 = r2.t3();
        if (r3 == null) goto L14;
        r3.w2(r0, r15, new j(r11, r14, r10, r12, r13));
        return;
    L14:
        return;
    }

    public final void X(@Nullable String r9, boolean r10, double r11, double r13, @Nullable com.yy.appbase.callback.b<Boolean> r15) {
        com.yy.hiyo.channel.base.l r0 = this.c;
        if (r0 == null) goto L6;
        r0.Jh(r9, r10, r11, r13, r15);
        return;
    }

    public final void Y(@NotNull String r2, boolean r3, @NotNull com.yy.hiyo.channel.base.service.b r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        o r1 = r0.r3();
        if (r1 == null) goto L9;
        r1.nf(r2, r3, r4);
        return;
    L9:
        return;
    }

    public final void Z(boolean r2, @NotNull v0.g r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        v0 r1 = r0.u3();
        if (r1 == null) goto L9;
        r1.Fd(r2, r3);
        return;
    L9:
        return;
    }

    public final void a0(int r2, int r3, boolean r4, @Nullable y.i r5) {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.b8(r2, r3, r4, r5);
        return;
    L9:
        return;
    }

    public final void b(@NotNull y.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.c5(r2);
        return;
    L9:
        return;
    }

    public final void b0(@NotNull String r2, @NotNull y.h r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "callback");
        c0(r2, false, r3);
    }

    public final void c(@Nullable com.yy.hiyo.channel.base.callback.h r2) {
        com.yy.hiyo.channel.base.l r0 = this.c;
        if (r0 == null) goto L6;
        r0.Cb(r2);
        return;
    }

    public final void c0(@NotNull String r7, boolean r8, @NotNull y.h r9) {
        Intrinsics.checkNotNullParameter(r7, "path");
        Intrinsics.checkNotNullParameter(r9, "callback");
        String r0 = w1.L(r7);
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r0 = ".jpg";
    L11:
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).bf("cavatar/" + com.yy.appbase.account.b.n() + '_' + (System.currentTimeMillis() / ((long) 1000)) + r0, r7, new k(r8, this, r9));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public final void d(@NotNull d1.m r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.Na(r2);
        return;
    L9:
        return;
    }

    public final void d0(int r2, int r3, @NotNull y.l r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.V5(r2, r3, r4);
        return;
    L9:
        return;
    }

    public final void e(@NotNull d1.k r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L12;
        d1 r1 = r0.t3();
        if (r1 == null) goto L13;
        x r2 = x.a;
        com.yy.hiyo.channel.base.service.j r3 = this.b;
        if (r3 == null) goto L9;
        EnterParam r5 = r3.v();
    L10:
        r1.kg(r2.a(r5), r4);
        return;
    L9:
        r5 = null;
        goto L10
    L13:
        return;
    }

    public final void e0(@NotNull final String r2, @NotNull final y.j r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "callback");
        m(r2, new GroupSettingViewModel$updateGroupChatBg$1(r2, this, r3));
    }

    public final void f(long r8, long r10, @NotNull d1.b r12) {
        Intrinsics.checkNotNullParameter(r12, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.S2(r8, r10, r12);
        return;
    L9:
        return;
    }

    public final void f0(int r2, @NotNull y.l r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.h8(r2, r3);
        return;
    L9:
        return;
    }

    public final void g(@NotNull FamilyGateInfo r4, @NotNull y.k r5) {
        Intrinsics.checkNotNullParameter(r4, "gateInfo");
        Intrinsics.checkNotNullParameter(r5, "callBack");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        if (r0 == null) goto L6;
        g0 r1 = r0.E3();
    L7:
        if (r1 == null) goto L8;
    L9:
        com.yy.hiyo.channel.base.service.j r2 = this.b;
        if (r2 == null) goto L15;
        g0 r3 = r2.E3();
        if (r3 == null) goto L16;
        r3.f(r4, r5);
        return;
    L16:
        return;
    L15:
        return;
    L6:
        r1 = null;
    L8:
        com.yy.base.logger.m.d("GroupSettingViewModel", "changeFamilyGate service is null", new Object[0]);
        goto L9
    }

    public final void g0(@NotNull String r2, @NotNull y.l r3) {
        Intrinsics.checkNotNullParameter(r2, "intro");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.k4(r2, r3);
        return;
    L9:
        return;
    }

    public final void h(@NotNull y.j r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.ed(r2);
        return;
    L9:
        return;
    }

    public final void h0(@NotNull String r2, @NotNull y.m r3) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.L0(r2, r3);
        return;
    L9:
        return;
    }

    public final void i() {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L6;
        r0.S2(this.a);
        return;
    }

    public final void i0(boolean r2, @Nullable y.n r3) {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.t7(r2, r3);
        return;
    L9:
        return;
    }

    public final void j(@NotNull com.yy.hiyo.channel.base.service.j.b r3) {
        Intrinsics.checkNotNullParameter(r3, "calback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L6;
        r0.h3(this.a, r3);
        return;
    }

    public final void j0(@NotNull String r2, boolean r3, @NotNull y.l r4) {
        Intrinsics.checkNotNullParameter(r2, "notice");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.Y3(r2, r3, r4);
        return;
    L9:
        return;
    }

    public final void k(@Nullable y.c r2) {
        if (r2 != null) goto L4;
        r2 = new c();
    L4:
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L10;
        y r1 = r0.x();
        if (r1 == null) goto L11;
        r1.fb(r2);
        return;
    L11:
        return;
    }

    public final void k0(@NotNull Context r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.lf(r4, new l(r3));
        return;
    L9:
        return;
    }

    public final void l(@Nullable y.c r2, boolean r3) {
        if (r2 != null) goto L4;
        r2 = new d();
    L4:
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L10;
        y r1 = r0.x();
        if (r1 == null) goto L11;
        r1.C0(r2, r3);
        return;
    L11:
        return;
    }

    public final void l0(boolean r2, @NotNull y.l r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.k8(r2, r3);
        return;
    L9:
        return;
    }

    public final void m0(@NotNull Context r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.Xc(r4, new m(r3));
        return;
    L9:
        return;
    }

    public final void n0(@NotNull String r2, @NotNull y.h r3) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r3, "callback");
        c0(r2, true, r3);
    }

    public final void o(@NotNull v0.f r4) {
        Intrinsics.checkNotNullParameter(r4, "callbakc");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        v0 r1 = r0.u3();
        if (r1 == null) goto L9;
        r1.u2(com.yy.appbase.account.b.n(), r4);
        return;
    L9:
        return;
    }

    public final void o0(boolean r2, @Nullable com.yy.appbase.callback.b<Boolean> r3) {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.o8(r2, r3);
        return;
    L9:
        return;
    }

    public final void p(@NotNull y.d r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.Vf(r2);
        return;
    L9:
        return;
    }

    public final void p0(int r2, @NotNull y.l r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.h1(r2, r3);
        return;
    L9:
        return;
    }

    public final void q(int r2, @NotNull com.yy.appbase.callback.b<GroupChatClassificationData> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.l r0 = this.c;
        if (r0 == null) goto L6;
        r0.vw(r2, r3);
        return;
    }

    public final void q0(@NotNull Context r4, @NotNull String r5, @NotNull com.yy.appbase.callback.b<Boolean> r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "tagId");
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.df(r.g(new String[]{r5}), new n(r6, r4));
        return;
    L9:
        return;
    }

    public final void r(@NotNull String r8, @NotNull String r9, long r10, @NotNull com.yy.hiyo.channel.base.l.d r12) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r9, "key");
        Intrinsics.checkNotNullParameter(r12, "callBack");
        com.yy.hiyo.channel.base.l r1 = this.c;
        if (r1 == null) goto L6;
        r1.XL(r8, r9, r10, r12);
        return;
    }

    public final void r0(int r2, @NotNull y.l r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.V0(r2, r3);
        return;
    L9:
        return;
    }

    public final void s(@NotNull String r2, @NotNull com.yy.hiyo.channel.base.bean.n r3, @NotNull y.c r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "infoSelector");
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.hiyo.channel.base.l r0 = this.c;
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r5 = r0.tm(r2);
        if (r5 == null) goto L11;
        y r6 = r5.x();
        if (r6 == null) goto L12;
        r6.Bg(r3, r4);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void s0(int r2, @NotNull String r3, int r4, @NotNull y.l r5) {
        Intrinsics.checkNotNullParameter(r3, "password");
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.E0(r2, r3, r4, r5);
        return;
    L9:
        return;
    }

    public final void t(@NotNull Function2<? super Long, ? super String, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetFamilyGrowUpInfoReq r0 = new GetFamilyGrowUpInfoReq.Builder().cid(this.a).build();
        com.yy.hiyo.proto.r.o().H(r0, new e(r4));
    }

    @NotNull
    public final String u() {
        return this.a;
    }

    public final void v(@NotNull String r2, long r3, @Nullable com.yy.appbase.common.e<GetFamilyConditionRes> r5) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        g0 r1 = r0.E3();
        if (r1 == null) goto L9;
        r1.B9(r2, r3, r5);
        return;
    L9:
        return;
    }

    public final void w(@Nullable Function1<? super z, Unit> r5) {
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        g0 r1 = r0.E3();
        if (r1 == null) goto L9;
        r1.t6(com.yy.appbase.account.b.n(), new f(r5));
        return;
    L9:
        return;
    }

    public final void x(@NotNull String r3, @ModifyType int r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L8;
        g0 r1 = r0.E3();
        if (r1 == null) goto L9;
        r1.Gc(r3, new g(r4));
        return;
    L9:
        return;
    }

    public final void y(@NotNull com.yy.hiyo.channel.base.l.e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.hiyo.channel.base.l r0 = this.c;
        if (r0 == null) goto L6;
        r0.SJ(r2);
        return;
    }

    @Nullable
    public final ChannelDetailInfo z(@Nullable y.c r2) {
        if (r2 != null) goto L4;
        r2 = new h();
    L4:
        com.yy.hiyo.channel.base.service.j r0 = this.b;
        if (r0 == null) goto L9;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        return r1.U5(r2);
    L9:
        return null;
    }
}
