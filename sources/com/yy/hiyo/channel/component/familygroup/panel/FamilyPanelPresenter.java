package com.yy.hiyo.channel.component.familygroup.panel;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.a0;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.base.service.familypartyactivity.FamilyPartyModuleData;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.service.i0;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCallMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCommonClickMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyGetLuckyBagMsg;
import com.yy.hiyo.channel.component.base.util.PrivilegeHelper;
import com.yy.hiyo.channel.component.bottombar.InputDialog;
import com.yy.hiyo.channel.component.bottombar.c0;
import com.yy.hiyo.channel.component.dragbar.PublicScreenDragBarPresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyBannerActivityPresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyNoticeType;
import com.yy.hiyo.channel.component.familygroup.views.FamilyLuckyBagToastLayout;
import com.yy.hiyo.channel.component.familygroup.views.GetLuckyBagResultLayout;
import com.yy.hiyo.channel.component.familyparty.FamilyPartyPresenter;
import com.yy.hiyo.channel.module.family.FamilyCommonPresent;
import com.yy.hiyo.channel.plugins.general.task.TaskEntrancePresenter;
import com.yy.hiyo.channel.plugins.general.vault.VaultEntrancePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.im.srv.emoji.FavorItem;
import net.ihago.money.api.family.FamilyCallStart;
import net.ihago.money.api.family.Prize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyPanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a w = null;

    @Nullable
    private com.yy.hiyo.channel.cbase.publicscreen.callback.c h;

    @Nullable
    private FamilyPanelLayout i;

    @Nullable
    private InputDialog j;

    @Nullable
    private FamilyLuckyBagToastLayout k;

    @Nullable
    private GetLuckyBagResultLayout l;
    private long m;

    @Nullable
    private MyJoinChannelItem n;

    @NotNull
    private final com.yy.base.event.kvo.helper.a o;

    @Nullable
    private com.yy.hiyo.channel.base.service.j p;

    @Nullable
    private com.yy.appbase.ui.panel.b q;
    private boolean r;
    private boolean s;

    @NotNull
    private final h t;

    @NotNull
    private final f u;

    @NotNull
    private final com.yy.hiyo.channel.component.familygroup.b v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements y.c {
        final /* synthetic */ FamilyPanelPresenter a;

        b(FamilyPanelPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r1, @Nullable ChannelDetailInfo r2) {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            FamilyPanelPresenter.zf(this.a);
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.publicscreen.callback.b {
        final /* synthetic */ FamilyPanelPresenter a;

        c(FamilyPanelPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.b
        public void a(@NotNull BaseImMsg r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            if (this.a.getChannel().x().z0() == true) goto L6;
            FamilyPanelPresenter.qf(this.a);
            ((FamilyEntrancePresenter) this.a.getPresenter(FamilyEntrancePresenter.class)).Ef(r3);
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.b
        public void b() {
            ((FamilyEntrancePresenter) this.a.getPresenter(FamilyEntrancePresenter.class)).xf();
        }
    }

    public static final class d implements i0 {
        final /* synthetic */ FamilyPanelPresenter a;

        d(FamilyPanelPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.a
        public void a(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorMsg");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            FamilyPanelPresenter.pf(this.a);
            FamilyPanelPresenter.yf(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.i0
        public void c(@NotNull a0 r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            FamilyPanelPresenter.pf(this.a);
            FamilyPanelPresenter.yf(this.a);
        }
    }

    public static final class e implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.family.base.c r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(Boolean.FALSE);
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.a.invoke(Boolean.valueOf(r2.m()));
        }
    }

    public static final class f implements InputDialog.b {
        final /* synthetic */ FamilyPanelPresenter a;

        f(FamilyPanelPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void G(@NotNull FavorItem r2) {
            Intrinsics.checkNotNullParameter(r2, "entity");
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void N4(@Nullable GifSet r1) {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void Y1(@NotNull com.yy.hiyo.emotion.base.hotemoji.a r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void Y7(@Nullable FaceDbBean r1) {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void b2(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "text");
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void e2() {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void k() {
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void o(boolean r1, @NotNull com.yy.appbase.service.q r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void p0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            InputDialog r3 = FamilyPanelPresenter.uf(this.a);
            if (r3 == null) goto L5;
            r3.B1();
        L5:
            FamilyPanelPresenter.Gf(this.a, null);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void w(@NotNull com.yy.appbase.service.p r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
        }
    }

    public static final class g implements com.yy.hiyo.channel.component.familygroup.b {
        final /* synthetic */ FamilyPanelPresenter a;

        g(FamilyPanelPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public boolean W() {
            return this.a.getChannel().R2().yf().isVideoMode();
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void X() {
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            BasePresenter r0 = this.a.getPresenter(VaultEntrancePresenter.class);
            Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(VaultEntrancePresenter::class.java)");
            VaultEntrancePresenter.Tf((VaultEntrancePresenter) r0, false, 1, null);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        @Nullable
        public Boolean Y() {
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L18;
            com.yy.hiyo.channel.cbase.publicscreen.callback.c r2 = FamilyPanelPresenter.wf(this.a);
            if (r2 == null) goto L9;
            com.yy.hiyo.channel.base.service.j r3 = r2.getChannel();
            if (r3 == null) goto L9;
            String r4 = r3.e();
        L10:
            if (r4 != null) goto L12;
            r4 = "";
        L12:
            com.yy.hiyo.channel.base.service.j r1 = r0.tm(r4);
            if (r1 == null) goto L19;
            v0 r5 = r1.u3();
            if (r5 != null) goto L17;
            return null;
        L17:
            return Boolean.valueOf(r5.u2(com.yy.appbase.account.b.n(), null));
        L19:
            return null;
        L9:
            r4 = null;
            goto L10
        L18:
            return null;
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void Z(@NotNull FamilyNoticeType r2) {
            Intrinsics.checkNotNullParameter(r2, "noticeType");
            FamilyPanelPresenter.Df(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        @NotNull
        public Map<String, String> a0() {
            return FamilyPanelPresenter.rf(this.a);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void b0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            FamilyPanelPresenter.Bf(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void c0(boolean r2) {
            FamilyPanelPresenter.If(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void d0() {
            this.a.Mf();
            FamilyPanelPresenter.Ef(this.a);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void e0() {
            ((PublicScreenDragBarPresenter) this.a.getPresenter(PublicScreenDragBarPresenter.class)).rf();
            if ((System.currentTimeMillis() - FamilyPanelPresenter.sf(this.a)) <= 180000) goto L6;
            ((VaultEntrancePresenter) this.a.getPresenter(VaultEntrancePresenter.class)).Df();
            FamilyPanelPresenter.Ff(this.a, System.currentTimeMillis());
            return;
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void f0(@NotNull String r2, @Nullable Map<String, String> r3) {
            Intrinsics.checkNotNullParameter(r2, "funcId");
            FamilyPanelPresenter.Cf(this.a, r2, r3);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void g() {
            ((FamilyEntrancePresenter) this.a.getPresenter(FamilyEntrancePresenter.class)).tf();
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void g0(boolean r9, @NotNull FamilyNoticeType r10) {
            Intrinsics.checkNotNullParameter(r10, "noticeType");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            FamilyPanelPresenter.qf(this.a);
            MyJoinChannelItem r0 = FamilyPanelPresenter.tf(this.a);
            if (r0 == null) goto L30;
            FamilyPanelPresenter r1 = this.a;
            com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            MyJoinChannelItem r3 = FamilyPanelPresenter.tf(r1);
            Integer r4 = null;
            if (r3 == null) goto L10;
            String r5 = r3.cid;
        L11:
            com.yy.hiyo.channel.base.service.j r6 = r2.tm(r5);
            if (r6 == null) goto L17;
            d1 r7 = r6.t3();
            if (r7 == null) goto L17;
            r4 = Integer.valueOf(r7.H1(com.yy.appbase.account.b.n()));
        L17:
            if (r4 == null) goto L22;
            if (r4.intValue() != 10) goto L22;
        L27:
            if (s1.r(com.yy.appbase.account.a.a().getLong("key_last_req_family_disband_data", 0), System.currentTimeMillis()) == true) goto L30;
            com.yy.appbase.account.a.a().putLong("key_last_req_family_disband_data", System.currentTimeMillis());
            FamilyCommonPresent r11 = (FamilyCommonPresent) r1.getPresenter(FamilyCommonPresent.class);
            String r12 = r0.cid;
            Intrinsics.checkNotNullExpressionValue(r12, "it.cid");
            r11.jf(r12);
            return;
        L22:
            if (r4 == null) goto L30;
            if (r4.intValue() != 15) goto L30;
        L10:
            r5 = null;
        L30:
            ((VaultEntrancePresenter) this.a.getPresenter(VaultEntrancePresenter.class)).Af(r9, r10);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void h0() {
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            MyJoinChannelItem r1 = FamilyPanelPresenter.tf(this.a);
            String r2 = null;
            if (r1 == null) goto L5;
            String r3 = r1.cid;
        L6:
            com.yy.hiyo.channel.base.service.j r4 = r0.tm(r3);
            int r5 = 0;
            com.yy.base.logger.m.l("FamilyPanelPresenter", "share click", new Object[0]);
            FamilyPanelPresenter.Bf(this.a, "channl_family_common_share_click");
            com.yy.hiyo.channel.cbase.publicscreen.callback.c r6 = FamilyPanelPresenter.wf(this.a);
            if (r6 == null) goto L20;
            com.yy.hiyo.channel.cbase.publicscreen.callback.g r7 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
            com.yy.hiyo.channel.cbase.publicscreen.callback.c r8 = FamilyPanelPresenter.wf(this.a);
            if (r8 == null) goto L13;
            com.yy.hiyo.channel.base.service.j r9 = r8.getChannel();
            if (r9 == null) goto L13;
            r2 = r9.e();
        L13:
            String r10 = this.a.e();
            if (r4 == null) goto L18;
            d1 r11 = r4.t3();
            if (r11 == null) goto L18;
            r5 = r11.d4();
        L18:
            r6.w6(r7.d(r2, r10, r5));
            return;
        L20:
            return;
        L5:
            r3 = null;
            goto L6
        }
    }

    public static final class h implements c0 {
        final /* synthetic */ FamilyPanelPresenter a;

        h(FamilyPanelPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @Nullable
        public FansBadgeBean A8() {
            return c0.a.c(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean F8() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean I6() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean J7() {
            return c0.a.k(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public long K() {
            return c0.a.b(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public int La() {
            return 1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Le() {
            return c0.a.j(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Na() {
            return c0.a.a(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Oa() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public long Ob() {
            return 0;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Sd() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean V7() {
            return true;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean Zb() {
            return c0.a.f(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean ac() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @NotNull
        public List<FansBadgeBean> b5() {
            return c0.a.e(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean bc(@NotNull BigFaceTabInfoBean r1) {
            return c0.a.i(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void ca(@NotNull com.yy.hiyo.channel.component.bottombar.v2.bigface.b r1) {
            c0.a.m(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @NotNull
        public String e() {
            MyJoinChannelItem r0 = FamilyPanelPresenter.tf(this.a);
            if (r0 == null) goto L5;
            String r1 = r0.cid;
        L6:
            if (r1 != null) goto L9;
            return "";
        L9:
            return r1;
        L5:
            r1 = null;
            goto L6
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void f1(boolean r1) {
            c0.a.o(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public int ge() {
            MyJoinChannelItem r0 = FamilyPanelPresenter.tf(this.a);
            if (r0 == null) goto L7;
            ChannelUser r1 = r0.myRoleData;
            if (r1 == null) goto L7;
            return r1.roleType;
        L7:
            return -1;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean jb() {
            return c0.a.r(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @NotNull
        public LiveData<Pair<Boolean, List<BigFaceTabInfoBean>>> l2() {
            return c0.a.g(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void o8(int r1) {
            c0.a.n(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void oe(@Nullable String r10, boolean r11, @Nullable String r12, long r13, @Nullable BaseImMsg r15) {
            com.yy.hiyo.channel.cbase.publicscreen.callback.c r1 = FamilyPanelPresenter.wf(this.a);
            if (r1 != null) goto L6;
            com.yy.base.featurelog.d.b("FTChannelBottomBar", "clickSendMsg chatPresenter null", new Object[0]);
            return;
        L6:
            Map r0 = FamilyPanelPresenter.rf(this.a);
            FamilyPanelPresenter r2 = this.a;
            r0.put("msg_type", "1");
            r0.put("channel_room_gameid", r2.cf());
            FamilyPanelPresenter.Cf(this.a, "channl_family_common_message_send", r0);
            String r7 = PrivilegeHelper.a.e(com.yy.appbase.account.b.n());
            String r3 = e();
            if (r11 == true) goto L9;
            String r4 = "";
        L10:
            r1.Je(r3, r10, r4, r13, r7, r15);
            InputDialog r14 = FamilyPanelPresenter.uf(this.a);
            if (r14 == null) goto L14;
            r14.dismiss();
            return;
        L14:
            return;
        L9:
            r4 = r12;
            goto L10
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void p7(@NotNull String r1) {
            c0.a.q(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean qd() {
            return c0.a.h(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public int re() {
            return 500;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public int s1() {
            return c0.a.d(this);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public boolean u6() {
            return false;
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void x2(@Nullable FansBadgeBean r1) {
            c0.a.s(this, r1);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        public void y4(int r1, @NotNull String r2, @NotNull String r3, long r4) {
            c0.a.p(this, r1, r2, r3, r4);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.c0
        @NotNull
        public String z() {
            MyJoinChannelItem r0 = FamilyPanelPresenter.tf(this.a);
            if (r0 == null) goto L7;
            ChannelPluginData r1 = r0.mPluginData;
            if (r1 == null) goto L7;
            String r2 = r1.getId();
        L8:
            if (r2 != null) goto L11;
            return "";
        L11:
            return r2;
        L7:
            r2 = null;
            goto L8
        }
    }

    static {
        w = new a(null);
    }

    public FamilyPanelPresenter() {
        this.o = new com.yy.base.event.kvo.helper.a(this);
        this.t = new h(this);
        this.u = new f(this);
        this.v = new g(this);
    }

    public static final /* synthetic */ void Af(FamilyPanelPresenter r0, Function1 r1) {
        r0.Xf(r1);
    }

    public static final /* synthetic */ void Bf(FamilyPanelPresenter r0, String r1) {
        r0.Zf(r1);
    }

    public static final /* synthetic */ void Cf(FamilyPanelPresenter r0, String r1, Map r2) {
        r0.ag(r1, r2);
    }

    public static final /* synthetic */ void Df(FamilyPanelPresenter r0, FamilyNoticeType r1) {
        r0.bg(r1);
    }

    public static final /* synthetic */ void Ef(FamilyPanelPresenter r0) {
        r0.fg();
    }

    public static final /* synthetic */ void Ff(FamilyPanelPresenter r0, long r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void Gf(FamilyPanelPresenter r0, InputDialog r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void Hf(FamilyPanelPresenter r0, boolean r1) {
        r0.s = r1;
    }

    public static final /* synthetic */ void If(FamilyPanelPresenter r0, boolean r1) {
        r0.ig(r1);
    }

    public static final /* synthetic */ void Jf(FamilyPanelPresenter r0, com.yy.hiyo.channel.base.bean.family.c r1) {
        r0.jg(r1);
    }

    private final void Kf() {
        FamilyPanelLayout r0 = this.i;
        View r1 = null;
        if (r0 == null) goto L5;
        View r2 = r0.findViewById(R.id.vault_holder);
    L6:
        if (r2 != null) goto L8;
        return;
    L8:
        VaultEntrancePresenter r3 = (VaultEntrancePresenter) getPresenter(VaultEntrancePresenter.class);
        r3.Wf("2");
        MyJoinChannelItem r4 = this.n;
        if (r4 == null) goto L11;
        String r5 = r4.cid;
    L12:
        String r6 = "";
        if (r5 != null) goto L15;
        r5 = "";
    L16:
        r3.Vf(r5);
        r3.ta(r2);
        r3.Xf(new FamilyPanelPresenter$addVaultAndTaskEntrance$1$1(this));
        Intrinsics.checkNotNullExpressionValue(r3, "addVaultAndTaskEntrance$lambda$9");
        VaultEntrancePresenter.Bf(r3, false, null, 2, null);
        TaskEntrancePresenter r7 = (TaskEntrancePresenter) getPresenter(TaskEntrancePresenter.class);
        r7.Ff("2");
        MyJoinChannelItem r8 = this.n;
        if (r8 == null) goto L19;
        String r9 = r8.cid;
    L20:
        if (r9 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue(r9, "mFamilyChannelInfo?.cid ?: \"\"");
        r6 = r9;
    L23:
        r7.Ef(r6);
        FamilyPanelLayout r10 = this.i;
        if (r10 == null) goto L26;
        r1 = r10.findViewById(R.id.task_holder);
    L26:
        Intrinsics.e(r1);
        r7.ta(r1);
        r7.Df();
        r7.Hf();
        r7.If(new FamilyPanelPresenter$addVaultAndTaskEntrance$2$1(this));
        return;
    L19:
        r9 = null;
        goto L20
    L15:
        Intrinsics.checkNotNullExpressionValue(r5, "mFamilyChannelInfo?.cid ?: \"\"");
        goto L16
    L11:
        r5 = null;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    private final void Lf() {
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r0 = this.h;
        String r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r2 = r0.getChannel();
        if (r2 == null) goto L7;
        String r3 = r2.e();
    L9:
        if (p1.G(r3) == false) goto L28;
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r5 = this.h;
        if (r5 == null) goto L15;
        com.yy.hiyo.channel.base.service.j r6 = r5.getChannel();
        if (r6 == null) goto L15;
        String r7 = r6.e();
    L16:
        com.yy.hiyo.channel.base.service.j r8 = r4.tm(r7);
        if (r8 == null) goto L21;
        v0 r9 = r8.u3();
        if (r9 == null) goto L21;
        r9.Uf();
    L21:
        ImModule r10 = (ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class);
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r11 = this.h;
        if (r11 == null) goto L26;
        com.yy.hiyo.channel.base.service.j r12 = r11.getChannel();
        if (r12 == null) goto L26;
        r1 = r12.e();
    L26:
        r10.A(r1);
        return;
    L15:
        r7 = null;
        goto L16
    L28:
        return;
    L7:
        r3 = null;
        goto L9
    }

    private final Map<String, String> Nf() {
        LinkedHashMap r0 = new LinkedHashMap();
        r0.put("channel_room_id", e());
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r1 = this.h;
        Integer r2 = null;
        if (r1 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r3 = r1.getChannel();
        if (r3 == null) goto L7;
        String r4 = r3.e();
    L8:
        if (r4 != null) goto L10;
        r4 = "";
    L10:
        r0.put("small_room_id", r4);
        String r5 = "1";
        r0.put("small_room_gameid", "1");
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r6 = this.h;
        if (r6 == null) goto L18;
        com.yy.hiyo.channel.base.service.j r7 = r6.getChannel();
        if (r7 == null) goto L18;
        d1 r8 = r7.t3();
        if (r8 == null) goto L18;
        r2 = Integer.valueOf(r8.d4());
    L18:
        if (r2 == null) goto L24;
        if (r2.intValue() != 15) goto L24;
    L42:
        r0.put("user_role", r5);
        return r0;
    L24:
        if (r2 == null) goto L30;
        if (r2.intValue() != 10) goto L30;
        r5 = "2";
    L30:
        if (r2 == null) goto L36;
        if (r2.intValue() != 5) goto L36;
        r5 = "3";
    L36:
        if (r2 != null) goto L39;
    L41:
        r5 = "0";
        goto L42
    L39:
        if (r2.intValue() != 1) goto L41;
        r5 = "4";
    L7:
        r4 = null;
        goto L8
    }

    private final void Rf() {
        FamilyPanelLayout r0 = this.i;
        Intrinsics.e(r0);
        YYPlaceHolderView r1 = (YYPlaceHolderView) r0.findViewById(R.id.activityHolder);
        if (r1 == null) goto L6;
        ((FamilyBannerActivityPresenter) getPresenter(FamilyBannerActivityPresenter.class)).ta(r1);
        return;
    }

    private final void Sf() {
        MyJoinChannelItem r0 = this.n;
        Intrinsics.e(r0);
        EnterParam r3 = EnterParam.of(r0.cid).V();
        FamilyPanelLayout r1 = this.i;
        Intrinsics.e(r1);
        YYPlaceHolderView r2 = (YYPlaceHolderView) r1.findViewById(R.id.familyChatHolder);
        IPublicScreenModulePresenter r4 = (IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class);
        com.yy.hiyo.channel.base.service.j r5 = this.p;
        Intrinsics.e(r5);
        Intrinsics.checkNotNullExpressionValue(r3, "requestParams");
        Intrinsics.checkNotNullExpressionValue(r2, "familyChatHolder");
        this.h = r4.rf(r5, r3, r2, new c(this), true);
        ViewGroup.LayoutParams r6 = r2.getLayoutParams();
        if (r6 == null) goto L7;
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) r6;
        r7.topMargin = 0;
        r2.setLayoutParams(r7);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    private final void Tf() {
        FamilyPanelLayout r0 = this.i;
        Intrinsics.e(r0);
        e0 r1 = getChannel();
        MyJoinChannelItem r2 = this.n;
        Intrinsics.e(r2);
        String r3 = cf();
        BasePresenter r4 = getPresenter(IPublicScreenModulePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getPresenter(IPublicScre…ulePresenter::class.java)");
        r0.H3(r1, r2, r3, (IPublicScreenModulePresenter) r4);
        FamilyPanelLayout r5 = this.i;
        Intrinsics.e(r5);
        r5.setMFamilyGroupCallback(this.v);
        FamilyPanelLayout r6 = this.i;
        Intrinsics.e(r6);
        r6.setOnClickBack(new FamilyPanelPresenter$initContainer$1(this));
    }

    private final void Uf() {
        FamilyPartyPresenter r0 = (FamilyPartyPresenter) getPresenter(FamilyPartyPresenter.class);
        FamilyPanelLayout r1 = this.i;
        if (r1 == null) goto L8;
        View r2 = r1.findViewById(R.id.family_party_notice_holder);
        if (r2 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById<View>(R.id.…mily_party_notice_holder)");
        r0.ta(r2);
        return;
    L9:
        return;
    }

    private final void Vf() {
        FamilyPartyModuleData r0 = ((com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.service.familypartyactivity.d.class)).N6();
        this.o.d(r0);
    }

    private final void Wf() {
        com.yy.hiyo.channel.base.service.j r0 = this.p;
        Intrinsics.e(r0);
        g0 r1 = r0.E3();
        com.yy.hiyo.channel.base.service.j r2 = this.p;
        Intrinsics.e(r2);
        String r3 = r2.e();
        Intrinsics.checkNotNullExpressionValue(r3, "familyChannel!!.channelId");
        r1.gd(r3, new d(this));
    }

    private final void Xf(Function1<? super Boolean, Unit> r4) {
        MyJoinChannelItem r0 = this.n;
        String r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.cid;
    L6:
        if (r2 != null) goto L8;
    L11:
        boolean r3 = true;
    L12:
        if (r3 == false) goto L14;
        r4.invoke(Boolean.FALSE);
    L14:
        com.yy.hiyo.channel.plugins.family.base.n r5 = (com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class);
        MyJoinChannelItem r6 = this.n;
        if (r6 == null) goto L17;
        r1 = r6.cid;
    L17:
        if (r1 != null) goto L19;
        r1 = "";
    L19:
        r5.H0(r1, new e(r4));
        return;
    L8:
        if (r2.length() == 0) goto L11;
        r3 = false;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    private final void Zf(String r2) {
        ag(r2, null);
    }

    private final void ag(String r3, Map<String, String> r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", r3);
        if (r4 == null) goto L8;
        Iterator<Map.Entry<String, String>> r6 = r4.entrySet().iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        Map.Entry<String, String> r0 = r6.next();
        r5.p(r0.getKey(), r0.getValue());
    L8:
        com.yy.yylite.commonbase.hiido.i.O(r5);
    }

    private final void bg(final FamilyNoticeType r4) {
        if (r4 != FamilyNoticeType.FamilyCall) goto L5;
    L7:
        final com.yy.appbase.eventobserver.a<FamilyCallStart> r0 = ((f0) ServiceManagerProxy.getService(f0.class)).s3().f();
        if (r0 != null) goto L10;
        return;
    L10:
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r1 = this.h;
        if (r1 == null) goto L14;
        r1.I0(new q(r4, r0, this));
        return;
    L14:
        return;
    L5:
        if (r4 == FamilyNoticeType.FamilyImport) goto L7;
    }

    private static final boolean cg(FamilyNoticeType r8, com.yy.appbase.eventobserver.a r9, final FamilyPanelPresenter r10, BaseImMsg r11, final int r12) {
        Intrinsics.checkNotNullParameter(r8, "$noticeType");
        Intrinsics.checkNotNullParameter(r9, "$familyCallEvent");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r8 != FamilyNoticeType.FamilyCall) goto L15;
        if ((r11 instanceof FamilyCallMsg) == false) goto L15;
        long r4 = ((FamilyCallMsg) r11).getEndTime();
        Long r13 = ((FamilyCallStart) r9.b()).end_time;
        if (r13 == null) goto L15;
        if (r4 != r13.longValue()) goto L15;
        if (r12 < 0) goto L13;
        com.yy.base.taskexecutor.u.X(new s(r10, r12), 500);
    L13:
        return true;
    L15:
        if (r8 == FamilyNoticeType.FamilyImport) goto L17;
        return false;
    L17:
        if ((r11 instanceof FamilyCommonClickMsg) == true) goto L19;
        return false;
    L19:
        if (((FamilyCommonClickMsg) r11).isImportant() == false) goto L26;
        if (r12 < 0) goto L22;
        com.yy.base.taskexecutor.u.X(new t(r10, r12), 500);
    L22:
        return true;
    L26:
        return false;
    }

    private static final void dg(FamilyPanelPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r3 = r1.h;
        if (r3 == null) goto L6;
        r3.b1(r2);
        return;
    }

    private static final void eg(FamilyPanelPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r3 = r1.h;
        if (r3 == null) goto L6;
        r3.b1(r2);
        return;
    }

    private final void fg() {
        final com.yy.hiyo.channel.base.bean.family.b r0 = ((f0) ServiceManagerProxy.getService(f0.class)).l9().f();
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r1 = this.h;
        if (r1 == null) goto L9;
        r1.I0(new r(r0, this));
        return;
    }

    private static final boolean gg(com.yy.hiyo.channel.base.bean.family.b r1, final FamilyPanelPresenter r2, BaseImMsg r3, final int r4) {
        Intrinsics.checkNotNullParameter(r1, "$luckyBagData");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((r3 instanceof FamilyGetLuckyBagMsg) == true) goto L5;
        return false;
    L5:
        if (Intrinsics.c(((FamilyGetLuckyBagMsg) r3).getBagId(), r1.b()) == false) goto L13;
        if (r4 < 0) goto L12;
        com.yy.base.taskexecutor.u.X(new u(r2, r4), 500);
        return true;
    L12:
        return true;
    L13:
        return false;
    }

    private static final void hg(FamilyPanelPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r3 = r1.h;
        if (r3 == null) goto L6;
        r3.b1(r2);
        return;
    }

    private final void ig(boolean r18) {
        if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
        return;
    L5:
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        InputDialog r1 = new InputDialog(r2);
        this.j = r1;
        r1.L1(this.t);
        InputDialog r3 = this.j;
        if (r3 == null) goto L8;
        r3.K1(this.u);
    L8:
        InputDialog r4 = this.j;
        if (r4 == null) goto L12;
        InputDialog.U1(r4, r18, "", false, "", 0, null, false, 0, null, 448, null);
        return;
    }

    private final void initView() {
        if (this.r == true) goto L6;
        Tf();
        Sf();
        Rf();
        Wf();
        Vf();
        this.r = true;
        return;
    }

    public static /* synthetic */ void jf(FamilyPanelPresenter r0, int r1) {
        eg(r0, r1);
    }

    private final void jg(com.yy.hiyo.channel.base.bean.family.c r5) {
        if (ef() != null) goto L6;
        com.yy.base.logger.m.d("FamilyPanelPresenter", "window null", new Object[0]);
        return;
    L6:
        boolean r0 = true;
        if (r5 == null) goto L13;
        List<Prize> r2 = r5.b();
        if (r2 == null) goto L13;
        if ((!r2.isEmpty()) != true) goto L13;
    L14:
        if (r0 == true) goto L18;
        String r6 = x0.k(R.string.channel_gain_lucky_bag_failed_tips);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.chann…in_lucky_bag_failed_tips)");
        lg(this, r6, 0, 2, null);
        return;
    L18:
        if (this.l != null) goto L20;
        this.l = new GetLuckyBagResultLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(13, -1);
        ef().getExtLayer().addView(this.l, r1);
    L20:
        Prize r7 = r5.b().get(0);
        GetLuckyBagResultLayout r3 = this.l;
        if (r3 == null) goto L24;
        String r4 = r7.icon;
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.Notification.ICON);
        r3.z3(r4, r7.name + " x " + r7.count);
        return;
    L24:
        return;
    L13:
        r0 = false;
        goto L14
    }

    public static /* synthetic */ boolean kf(com.yy.hiyo.channel.base.bean.family.b r0, FamilyPanelPresenter r1, BaseImMsg r2, int r3) {
        return gg(r0, r1, r2, r3);
    }

    public static /* synthetic */ void lf(FamilyPanelPresenter r0, int r1) {
        dg(r0, r1);
    }

    public static /* synthetic */ void lg(FamilyPanelPresenter r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        r0.kg(r1, r2);
    }

    public static /* synthetic */ boolean mf(FamilyNoticeType r0, com.yy.appbase.eventobserver.a r1, FamilyPanelPresenter r2, BaseImMsg r3, int r4) {
        return cg(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void nf(FamilyPanelPresenter r0, int r1) {
        hg(r0, r1);
    }

    public static final /* synthetic */ void pf(FamilyPanelPresenter r0) {
        r0.Kf();
    }

    public static final /* synthetic */ void qf(FamilyPanelPresenter r0) {
        r0.Lf();
    }

    public static final /* synthetic */ Map rf(FamilyPanelPresenter r0) {
        return r0.Nf();
    }

    public static final /* synthetic */ long sf(FamilyPanelPresenter r2) {
        return r2.m;
    }

    public static final /* synthetic */ MyJoinChannelItem tf(FamilyPanelPresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ InputDialog uf(FamilyPanelPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ FamilyPanelLayout vf(FamilyPanelPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.publicscreen.callback.c wf(FamilyPanelPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ com.yy.appbase.ui.panel.b xf(FamilyPanelPresenter r0) {
        return r0.q;
    }

    public static final /* synthetic */ void yf(FamilyPanelPresenter r0) {
        r0.Uf();
    }

    public static final /* synthetic */ void zf(FamilyPanelPresenter r0) {
        r0.initView();
    }

    public final void Mf() {
        if (this.s == false) goto L5;
        return;
    L5:
        this.s = true;
        f0 r0 = (f0) ServiceManagerProxy.getService(f0.class);
        if (r0 == null) goto L9;
        r0.Sq(new FamilyPanelPresenter$doGainLuckyBag$1(this));
        return;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.familygroup.b Of() {
        return this.v;
    }

    @Nullable
    public final IPanelView Pf(@NotNull com.yy.appbase.ui.panel.b r2) {
        Intrinsics.checkNotNullParameter(r2, "controller");
        this.q = r2;
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Qf() {
        if (this.r == false) goto L5;
        return;
    L5:
        MyJoinChannelItem r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Hy();
        this.n = r1;
        if (r1 != null) goto L9;
        return;
    L9:
        if (this.i != null) goto L11;
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        AttributeSet r4 = null;
        this.i = new FamilyPanelLayout(r2, r4, 2, 0 == true ? 1 : 0);
    L11:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        MyJoinChannelItem r3 = this.n;
        Intrinsics.e(r3);
        com.yy.hiyo.channel.base.service.j r5 = r0.tm(r3.cid);
        this.p = r5;
        if (r5 == null) goto L17;
        y r6 = r5.x();
        if (r6 == null) goto L18;
        r6.zb(new b(this));
        return;
    L18:
        return;
    }

    public final boolean Yf() {
        FamilyPanelLayout r0 = this.i;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.getShowing());
    L7:
        return com.yy.appbase.extension.a.a(r1);
    L5:
        r1 = null;
        goto L7
    }

    public final void kg(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        if (ef() != null) goto L7;
        com.yy.base.logger.m.d("FamilyPanelPresenter", "window null", new Object[0]);
        return;
    L7:
        if (this.k != null) goto L9;
        this.k = new FamilyLuckyBagToastLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(13, -1);
        ef().getExtLayer().addView(this.k, r0);
    L9:
        FamilyLuckyBagToastLayout r1 = this.k;
        if (r1 == null) goto L13;
        r1.u(r4, r5);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r0 = this.h;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        FamilyPanelLayout r1 = this.i;
        if (r1 == null) goto L8;
        r1.onDestroy();
    L8:
        FamilyLuckyBagToastLayout r2 = this.k;
        if (r2 == null) goto L11;
        r2.onDestroy();
    L11:
        this.o.a();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onPageStop() {
        if (getChannel().x().z0() == true) goto L6;
        Lf();
        return;
    }
}
