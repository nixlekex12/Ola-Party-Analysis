package com.yy.hiyo.channel.component.categorysettingguide;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.common.e;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.appbase.unifyconfig.config.c1;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.proto.callback.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.robot.GetRobotInsListReq;
import net.ihago.channel.srv.robot.GetRobotInsListRes;
import net.ihago.channel.srv.robot.RobotIns;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class CategorySettingGuidePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements t {
    private final int h;
    private final int i;
    private final int j;
    private final long k;

    @Nullable
    private h l;

    @Nullable
    private r m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;

    public static final class a {
        private int a;
        private int b;
        private int c;

        public a() {
            this(0, 0, 0, 7, null);
        }

        public a(int r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public /* synthetic */ a(int r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = 0;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = 0;
        L9:
            if ((r5 & 4) == 0) goto L11;
            r4 = 0;
        L11:
            this(r2, r3, r4);
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }
    }

    @SourceDebugExtension
    public static final class b extends k<GetRobotInsListRes> {
        final /* synthetic */ CategorySettingGuidePresenter g;

        b(CategorySettingGuidePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRobotInsListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("cpt", "get robot onError,[reason" + r3 + ", code:" + r4 + "] ", new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRobotInsListRes) r1, r2, r4);
        }

        public void x(@NotNull GetRobotInsListRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            if (this.g.hf() == true) goto L5;
            return;
        L5:
            StringBuilder r5 = new StringBuilder();
            r5.append("get robot info ");
            List<RobotIns> r7 = r3.robotInses;
            if (r7 == null) goto L8;
            Integer r8 = Integer.valueOf(r7.size());
        L9:
            r5.append(r8);
            m.b("cpt", r5.toString(), new Object[0]);
            List<RobotIns> r9 = r3.robotInses;
            Intrinsics.checkNotNullExpressionValue(r9, "message.robotInses");
            if ((!r9.isEmpty()) == false) goto L21;
            List<RobotIns> r10 = r3.robotInses;
            Intrinsics.checkNotNullExpressionValue(r10, "message.robotInses");
            CategorySettingGuidePresenter r11 = this.g;
            Iterator<T> r12 = r10.iterator();
        L13:
            if (r12.hasNext() == false) goto L31;
            RobotIns r13 = (RobotIns) r12.next();
            if (Intrinsics.c("manager_robot", r13.ttype) == false) goto L13;
            r r0 = new r();
            r0.a = r13.tid;
            r0.c = r13.name;
            r0.d = r13.desc;
            r0.f = true;
            r0.e = r13.avatar;
            r0.i = r13.ext;
            r0.j = r13.cid;
            r0.b = r13.ttype;
            r0.g = r13.insId;
            r11.Cf(r0);
            if (CategorySettingGuidePresenter.nf(r11) == true) goto L13;
            if (r11.qf() == true) goto L13;
            r11.wf();
            r11.yf();
            goto L13
        L31:
            return;
        L21:
            return;
        L8:
            r8 = null;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class c implements e<List<? extends com.yy.appbase.invite.a>> {
        final /* synthetic */ CategorySettingGuidePresenter a;

        c(CategorySettingGuidePresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable List<? extends com.yy.appbase.invite.a> r10) {
            if (this.a.hf() == true) goto L5;
            return;
        L5:
            int r2 = 0;
            if (d1.g("key_is_show_channel_invite_msg" + this.a.e(), false) == false) goto L8;
            return;
        L8:
            if (this.a.rf() == true) goto L35;
            ArrayList r0 = new ArrayList();
            if (r10 == null) goto L25;
            Iterator<T> r11 = r10.iterator();
        L14:
            if (r11.hasNext() == false) goto L25;
            Object r3 = r11.next();
            int r4 = r2 + 1;
            if (r2 >= 0) goto L18;
            kotlin.collections.r.v();
        L18:
            com.yy.appbase.invite.a r5 = (com.yy.appbase.invite.a) r3;
            if (r2 >= 2) goto L25;
            if (r5.a.j() != 1) goto L24;
            r0.add(r5);
        L24:
            r2 = r4;
        L25:
            BaseImMsg r12 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().s(this.a.e(), r0, this.a.sf());
            CategorySettingGuidePresenter r1 = this.a;
            r1.Bf(true);
            j r6 = ((IPublicScreenModulePresenter) r1.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r6 == null) goto L28;
            r6.w6(r12);
        L28:
            d1.u("key_is_show_channel_invite_msg" + r1.e(), true);
            return;
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(List<? extends com.yy.appbase.invite.a> r1) {
            a(r1);
        }
    }

    public static final class d implements y.i {
        final /* synthetic */ CategoryStatusKvoData a;
        final /* synthetic */ CategorySettingGuidePresenter b;

        d(CategoryStatusKvoData r1, CategorySettingGuidePresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.i
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            this.a.setSelect(false);
            ToastUtils.l(g.b, R.string.tips_channel_join_net_error);
            CategorySettingGuidePresenter.mf(this.b);
            this.b.wf();
            this.b.yf();
        }

        @Override // com.yy.hiyo.channel.base.service.y.i
        public void b(@Nullable String r1, int r2, int r3) {
            this.a.setSelect(true);
            ToastUtils.l(g.b, R.string.tips_channel_category_modify_success);
            CategorySettingGuidePresenter.mf(this.b);
            this.b.wf();
            this.b.yf();
        }

        @Override // com.yy.hiyo.channel.base.service.y.i
        public void f(@Nullable String r3) {
            this.a.setSelect(false);
            ToastUtils.q(g.b, r3, 1);
            CategorySettingGuidePresenter.mf(this.b);
            this.b.wf();
            this.b.yf();
        }
    }

    public CategorySettingGuidePresenter() {
        this.h = 3;
        this.i = 3;
        this.j = 3;
        this.k = 3000;
    }

    private final void Df() {
        m0 r0 = new m0("", true, false, null);
        h r1 = this.l;
        if (r1 == null) goto L6;
        r1.x(r0);
        return;
    }

    public static /* synthetic */ void jf(CategorySettingGuidePresenter r0) {
        xf(r0);
    }

    public static /* synthetic */ void kf(CategorySettingGuidePresenter r0) {
        vf(r0);
    }

    public static /* synthetic */ void lf(CategorySettingGuidePresenter r0) {
        zf(r0);
    }

    public static final /* synthetic */ void mf(CategorySettingGuidePresenter r0) {
        r0.pf();
    }

    public static final /* synthetic */ boolean nf(CategorySettingGuidePresenter r0) {
        return r0.uf();
    }

    private final void pf() {
        h r0 = this.l;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private final void tf() {
        if (this.o == false) goto L5;
        return;
    L5:
        GetRobotInsListReq r0 = new GetRobotInsListReq.Builder().cid(e()).build();
        com.yy.hiyo.proto.r.o().M(r0, new b(this));
    }

    private final boolean uf() {
        boolean r1 = false;
        if (this.o == false) goto L6;
        return false;
    L6:
        if (getChannel().t().baseInfo.firstType == 0) goto L8;
    L11:
        boolean r0 = true;
    L12:
        if (r0 == false) goto L14;
        return false;
    L14:
        long r3 = System.currentTimeMillis();
        long r6 = r3 - d1.n("key_is_show_category_setting_guide_time" + e(), r3);
        if (r6 == 0) goto L20;
        if (r6 >= CommonExtensionsKt.z(Integer.valueOf(this.i))) goto L20;
        return false;
    L20:
        if (d1.l("key_is_show_category_setting_guide_second" + e(), 1) <= this.j) goto L22;
        return false;
    L22:
        List<GroupChatClassificationData> r2 = null;
        com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_CATEGORY_SETTING_GUIDE);
        if ((r7 instanceof c1) == false) goto L25;
        r2 = ((c1) r7).a();
    L25:
        if (r2 != null) goto L27;
    L28:
        r1 = true;
    L29:
        if (r1 == false) goto L31;
        wf();
        yf();
    L35:
        return true;
    L31:
        BaseImMsg r4 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().J(e(), r2, this.m);
        this.o = true;
        j r5 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r5 == null) goto L34;
        r5.w6(r4);
    L34:
        d1.x("key_is_show_category_setting_guide_time" + e(), r3);
        d1.w("key_is_show_category_setting_guide_second" + e(), d1.l("key_is_show_category_setting_guide_second" + e(), 1) + 1);
        u.X(new com.yy.hiyo.channel.component.categorysettingguide.c(this), this.k);
        goto L35
    L27:
        if (r2.isEmpty() == false) goto L29;
    L8:
        if (getChannel().t().baseInfo.secondType != 0) goto L11;
        r0 = false;
        goto L12
    }

    private static final void vf(CategorySettingGuidePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.hf() == false) goto L6;
        r1.wf();
        r1.yf();
        return;
    }

    private static final void xf(CategorySettingGuidePresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.hf() == true) goto L5;
        return;
    L5:
        int r1 = 0;
        if (d1.g("key_is_show_channel_invite_msg" + r3.e(), false) == false) goto L8;
        return;
    L8:
        com.yy.hiyo.channel.component.invite.friend.data.j r0 = new com.yy.hiyo.channel.component.invite.friend.data.j(r3.getChannel());
        e0 r2 = r3.getChannel();
        if (r2 == null) goto L15;
        com.yy.hiyo.channel.base.service.plugin.a r4 = r2.R2();
        if (r4 == null) goto L15;
        ChannelPluginData r5 = r4.yf();
        if (r5 == null) goto L15;
        r1 = r5.mode;
    L15:
        r0.d(r1, new c(r3));
    }

    private static final void zf(CategorySettingGuidePresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.hf() == true) goto L6;
        return;
    L6:
        if (r4.q == false) goto L9;
        return;
    L9:
        if (d1.g("key_is_show_channel_robot_msg" + r4.e(), false) == false) goto L11;
        return;
    L11:
        BaseImMsg r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().f(r4.m);
        r4.q = true;
        j r3 = ((IPublicScreenModulePresenter) r4.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r3 == null) goto L14;
        r3.w6(r0);
    L14:
        d1.u("key_is_show_channel_robot_msg" + r4.e(), true);
    }

    public final void Af(@NotNull CategoryStatusKvoData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        GroupChatClassificationData r0 = r6.getCategoryData();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getId() != r0.getFirstId()) goto L7;
        boolean r1 = true;
    L8:
        Df();
        e0 r2 = getChannel();
        if (r2 == null) goto L21;
        y r3 = r2.x();
        if (r3 == null) goto L22;
        if (r1 == false) goto L14;
        int r4 = r0.getId();
    L15:
        if (r1 == false) goto L17;
        int r5 = 0;
    L18:
        r3.b8(r4, r5, false, new d(r6, this));
        return;
    L17:
        r5 = r0.getId();
        goto L18
    L14:
        r4 = r0.getFirstId();
        goto L15
    L22:
        return;
    L21:
        return;
    L7:
        r1 = false;
        goto L8
    }

    public final void Bf(boolean r1) {
        this.p = r1;
    }

    public final void Cf(@Nullable r r1) {
        this.m = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        super.Fc(r4, r5);
        if (com.yy.appbase.account.b.n() == Ze().baseInfo.ownerUid) goto L5;
        return;
    L5:
        z.i().p(com.yy.appbase.notify.a.a0, this);
        this.l = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        tf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r5) {
        super.la(r5);
        if (com.yy.appbase.account.b.n() == Ze().baseInfo.ownerUid) goto L5;
        return;
    L5:
        z.i().t(com.yy.appbase.notify.a.a0, this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r2) {
        if (r2 == null) goto L4;
        Object r0 = r2.b;
    L6:
        if ((r0 instanceof r) == false) goto L14;
        Object r3 = r2.b;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.ChannelRobotInfo");
        if (Intrinsics.c(((r) r3).j, e()) == true) goto L10;
        return;
    L10:
        if (this.n == false) goto L12;
        return;
    L12:
        this.n = true;
        tf();
        return;
    L14:
        return;
    L4:
        r0 = null;
        goto L6
    }

    public final boolean qf() {
        return this.o;
    }

    public final boolean rf() {
        return this.p;
    }

    @Nullable
    public final r sf() {
        return this.m;
    }

    public final void wf() {
        if (Ze().baseInfo.roleCount <= this.h) goto L6;
        return;
    L6:
        if (this.p == false) goto L8;
        return;
    L8:
        u.W(new com.yy.hiyo.channel.component.categorysettingguide.a(this));
    }

    public final void yf() {
        if (Ze().baseInfo.roleCount <= this.h) goto L5;
        long r0 = 0;
    L6:
        u.X(new com.yy.hiyo.channel.component.categorysettingguide.b(this), r0);
        return;
    L5:
        r0 = 1000;
        goto L6
    }
}
