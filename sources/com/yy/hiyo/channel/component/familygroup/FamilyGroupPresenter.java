package com.yy.hiyo.channel.component.familygroup;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.p;
import com.yy.appbase.service.q;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w;
import com.yy.base.utils.x0;
import com.yy.hiyo.bigface.base.data.bean.BigFaceTabInfoBean;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.a0;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.z;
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
import com.yy.hiyo.channel.component.familygroup.views.ChannelFamilyFloatLayout;
import com.yy.hiyo.channel.component.familygroup.views.FamilyLuckyBagToastLayout;
import com.yy.hiyo.channel.component.familygroup.views.GetLuckyBagResultLayout;
import com.yy.hiyo.channel.component.familyparty.FamilyPartyPresenter;
import com.yy.hiyo.channel.module.family.FamilyCommonPresent;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.general.task.TaskEntrancePresenter;
import com.yy.hiyo.channel.plugins.general.vault.VaultEntrancePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.im.srv.emoji.FavorItem;
import net.ihago.money.api.family.FamilyCallStart;
import net.ihago.money.api.family.Prize;
import net.ihago.money.api.familyparty.Act;
import net.ihago.money.api.familyparty.ActStatus;
import net.ihago.money.api.familyparty.FamilyInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyGroupPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a u = null;

    @Nullable
    private com.yy.hiyo.channel.cbase.publicscreen.callback.c h;

    @Nullable
    private YYPlaceHolderView i;

    @Nullable
    private ChannelFamilyFloatLayout j;

    @Nullable
    private InputDialog k;

    @Nullable
    private FamilyLuckyBagToastLayout l;

    @Nullable
    private GetLuckyBagResultLayout m;
    private long n;

    @Nullable
    private MyJoinChannelItem o;

    @NotNull
    private final kotlin.j p;
    private boolean q;

    @NotNull
    private final j r;

    @NotNull
    private final h s;

    @NotNull
    private final i t;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements y.c {
        final /* synthetic */ FamilyGroupPresenter a;
        final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
        final /* synthetic */ EnterParam c;

        b(FamilyGroupPresenter r1, com.yy.hiyo.channel.base.service.j r2, EnterParam r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("FamilyGroupPresenter", "on destroy when resp back!!!!", new Object[0]);
            return;
        L6:
            FamilyGroupPresenter.Bf(this.a, this.b, this.c);
        }
    }

    public static final class c implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ FamilyGroupPresenter a;

        c(FamilyGroupPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1.booleanValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("FamilyGroupPresenter", "entry", new Object[0]);
        }

        public void a(boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("FamilyGroupPresenter", "fetchCommonConfig back when has destroy!!!", new Object[0]);
            return;
        L6:
            if (r2 == false) goto L9;
            FamilyGroupPresenter.uf(this.a);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.callback.b<MyJoinChannelItem> {
        final /* synthetic */ FamilyGroupPresenter a;

        d(FamilyGroupPresenter r1) {
            this.a = r1;
        }

        private final void a(MyJoinChannelItem r7) {
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            ArrayList<MyJoinChannelItem> r1 = null;
            if (r0 == null) goto L5;
            r1 = r0.s7(null, false);
        L5:
            if (r1 == null) goto L13;
            FamilyGroupPresenter r2 = this.a;
            Iterator<T> r3 = r1.iterator();
        L8:
            if (r3.hasNext() == false) goto L19;
            MyJoinChannelItem r4 = (MyJoinChannelItem) r3.next();
            if (Intrinsics.c(r4.cid, r7.cid) == false) goto L8;
            EnterParam r5 = EnterParam.of(r4.cid).V();
            Intrinsics.checkNotNullExpressionValue(r5, "requestParams");
            FamilyGroupPresenter.sf(r2, r5, r4.unreadMsgNum, r7);
            goto L8
        L19:
            return;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(MyJoinChannelItem r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("FamilyGroupPresenter", "errCode:" + r2 + ", msg:" + r3, new Object[0]);
        }

        public void b(@Nullable MyJoinChannelItem r5, @NotNull Object... r6) {
            Intrinsics.checkNotNullParameter(r6, "ext");
            boolean r1 = false;
            if (this.a.isDestroyed() == false) goto L6;
            com.yy.base.logger.m.d("FamilyGroupPresenter", "has destroy!!!", new Object[0]);
            return;
        L6:
            if (r5 == null) goto L8;
            String r7 = r5.cid;
        L9:
            if (r7 != null) goto L11;
            r7 = "";
        L11:
            com.yy.base.logger.m.l("FamilyGroupPresenter", "getMyJoinedFamilyChannel cid:" + r7, new Object[0]);
            if (r5 == null) goto L21;
            String r0 = r5.cid;
            if (r0 == null) goto L21;
            if (r0.length() <= 0) goto L18;
            boolean r2 = true;
        L19:
            if (r2 != true) goto L21;
            r1 = true;
            goto L21
        L18:
            r2 = false;
        L21:
            if (r1 == false) goto L24;
            FamilyGroupPresenter.Jf(this.a, r5);
            FamilyGroupPresenter.Ef(this.a, "channl_my_family_entry_show");
            a(r5);
            return;
        L24:
            return;
        L8:
            r7 = null;
            goto L9
        }
    }

    public static final class e implements com.yy.hiyo.channel.cbase.publicscreen.callback.b {
        final /* synthetic */ FamilyGroupPresenter a;

        e(FamilyGroupPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.b
        public void a(@NotNull BaseImMsg r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            FamilyGroupPresenter.tf(this.a);
            ChannelFamilyFloatLayout r0 = FamilyGroupPresenter.xf(this.a);
            if (r0 == null) goto L6;
            r0.g2(r2);
            return;
        }

        @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.b
        public void b() {
            ChannelFamilyFloatLayout r0 = FamilyGroupPresenter.xf(this.a);
            if (r0 == null) goto L6;
            r0.setNoticeMsg(FamilyNoticeType.FamilyImport);
            return;
        }
    }

    public static final class f implements i0 {
        final /* synthetic */ FamilyGroupPresenter a;

        f(FamilyGroupPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.a
        public void a(int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "errorMsg");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            FamilyGroupPresenter.rf(this.a);
            FamilyGroupPresenter.Cf(this.a);
        }

        @Override // com.yy.hiyo.channel.base.service.i0
        public void c(@NotNull a0 r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            FamilyGroupPresenter.rf(this.a);
            FamilyGroupPresenter.Cf(this.a);
        }
    }

    public static final class g implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function1<? super Boolean, Unit> r1) {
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

    public static final class h implements InputDialog.b {
        final /* synthetic */ FamilyGroupPresenter a;

        h(FamilyGroupPresenter r1) {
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
        public void o(boolean r1, @NotNull q r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void p0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            InputDialog r3 = FamilyGroupPresenter.zf(this.a);
            if (r3 == null) goto L5;
            r3.B1();
        L5:
            FamilyGroupPresenter.Kf(this.a, null);
        }

        @Override // com.yy.hiyo.channel.component.bottombar.InputDialog.b
        public void w(@NotNull p r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
        }
    }

    public static final class i implements com.yy.hiyo.channel.component.familygroup.b {
        final /* synthetic */ FamilyGroupPresenter a;

        i(FamilyGroupPresenter r1) {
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
            com.yy.hiyo.channel.cbase.publicscreen.callback.c r2 = FamilyGroupPresenter.Af(this.a);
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
            FamilyGroupPresenter.Gf(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        @NotNull
        public Map<String, String> a0() {
            return FamilyGroupPresenter.vf(this.a);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void b0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
            FamilyGroupPresenter.Ef(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void c0(boolean r2) {
            FamilyGroupPresenter.Mf(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void d0() {
            this.a.Sf();
            FamilyGroupPresenter.Hf(this.a);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void e0() {
            ((PublicScreenDragBarPresenter) this.a.getPresenter(PublicScreenDragBarPresenter.class)).rf();
            if ((System.currentTimeMillis() - FamilyGroupPresenter.wf(this.a)) <= 180000) goto L6;
            ((VaultEntrancePresenter) this.a.getPresenter(VaultEntrancePresenter.class)).Df();
            FamilyGroupPresenter.If(this.a, System.currentTimeMillis());
            return;
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void f0(@NotNull String r2, @Nullable Map<String, String> r3) {
            Intrinsics.checkNotNullParameter(r2, "funcId");
            FamilyGroupPresenter.Ff(this.a, r2, r3);
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void g() {
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        @Override // com.yy.hiyo.channel.component.familygroup.b
        public void g0(boolean r9, @NotNull FamilyNoticeType r10) {
            Intrinsics.checkNotNullParameter(r10, "noticeType");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            FamilyGroupPresenter.tf(this.a);
            MyJoinChannelItem r0 = FamilyGroupPresenter.yf(this.a);
            if (r0 == null) goto L30;
            FamilyGroupPresenter r1 = this.a;
            com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            MyJoinChannelItem r3 = FamilyGroupPresenter.yf(r1);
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
            MyJoinChannelItem r1 = FamilyGroupPresenter.yf(this.a);
            String r2 = null;
            if (r1 == null) goto L5;
            String r3 = r1.cid;
        L6:
            com.yy.hiyo.channel.base.service.j r4 = r0.tm(r3);
            int r5 = 0;
            com.yy.base.logger.m.l("FamilyGroupPresenter", "share click", new Object[0]);
            FamilyGroupPresenter.Ef(this.a, "channl_family_common_share_click");
            com.yy.hiyo.channel.cbase.publicscreen.callback.c r6 = FamilyGroupPresenter.Af(this.a);
            if (r6 == null) goto L20;
            com.yy.hiyo.channel.cbase.publicscreen.callback.g r7 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
            com.yy.hiyo.channel.cbase.publicscreen.callback.c r8 = FamilyGroupPresenter.Af(this.a);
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

    public static final class j implements c0 {
        final /* synthetic */ FamilyGroupPresenter a;

        j(FamilyGroupPresenter r1) {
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
            MyJoinChannelItem r0 = FamilyGroupPresenter.yf(this.a);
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
            MyJoinChannelItem r0 = FamilyGroupPresenter.yf(this.a);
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
            com.yy.hiyo.channel.cbase.publicscreen.callback.c r1 = FamilyGroupPresenter.Af(this.a);
            if (r1 != null) goto L6;
            com.yy.base.featurelog.d.b("FTChannelBottomBar", "clickSendMsg chatPresenter null", new Object[0]);
            return;
        L6:
            Map r0 = FamilyGroupPresenter.vf(this.a);
            FamilyGroupPresenter r2 = this.a;
            r0.put("msg_type", "1");
            r0.put("channel_room_gameid", r2.cf());
            FamilyGroupPresenter.Ff(this.a, "channl_family_common_message_send", r0);
            String r7 = PrivilegeHelper.a.e(com.yy.appbase.account.b.n());
            String r3 = e();
            if (r11 == true) goto L9;
            String r4 = "";
        L10:
            r1.Je(r3, r10, r4, r13, r7, r15);
            InputDialog r14 = FamilyGroupPresenter.zf(this.a);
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
            MyJoinChannelItem r0 = FamilyGroupPresenter.yf(this.a);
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
        u = new a(null);
    }

    public FamilyGroupPresenter() {
        this.p = kotlin.k.b(new FamilyGroupPresenter$mKvoBinder$2(this));
        this.r = new j(this);
        this.s = new h(this);
        this.t = new i(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.cbase.publicscreen.callback.c Af(FamilyGroupPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Bf(FamilyGroupPresenter r0, com.yy.hiyo.channel.base.service.j r1, EnterParam r2) {
        r0.Yf(r1, r2);
    }

    public static final /* synthetic */ void Cf(FamilyGroupPresenter r0) {
        r0.Zf();
    }

    public static final /* synthetic */ void Df(FamilyGroupPresenter r0, Function1 r1) {
        r0.dg(r1);
    }

    public static final /* synthetic */ void Ef(FamilyGroupPresenter r0, String r1) {
        r0.eg(r1);
    }

    public static final /* synthetic */ void Ff(FamilyGroupPresenter r0, String r1, Map r2) {
        r0.fg(r1, r2);
    }

    public static final /* synthetic */ void Gf(FamilyGroupPresenter r0, FamilyNoticeType r1) {
        r0.gg(r1);
    }

    public static final /* synthetic */ void Hf(FamilyGroupPresenter r0) {
        r0.kg();
    }

    public static final /* synthetic */ void If(FamilyGroupPresenter r0, long r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void Jf(FamilyGroupPresenter r0, MyJoinChannelItem r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void Kf(FamilyGroupPresenter r0, InputDialog r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void Lf(FamilyGroupPresenter r0, boolean r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ void Mf(FamilyGroupPresenter r0, boolean r1) {
        r0.ng(r1);
    }

    public static final /* synthetic */ void Nf(FamilyGroupPresenter r0, com.yy.hiyo.channel.base.bean.family.c r1) {
        r0.og(r1);
    }

    private final void Of() {
        ChannelFamilyFloatLayout r0 = this.j;
        View r1 = null;
        if (r0 == null) goto L5;
        View r2 = r0.findViewById(R.id.vault_holder);
    L6:
        if (r2 != null) goto L8;
        return;
    L8:
        VaultEntrancePresenter r3 = (VaultEntrancePresenter) getPresenter(VaultEntrancePresenter.class);
        r3.Wf("2");
        MyJoinChannelItem r4 = this.o;
        if (r4 == null) goto L11;
        String r5 = r4.cid;
    L12:
        String r6 = "";
        if (r5 != null) goto L15;
        r5 = "";
    L16:
        r3.Vf(r5);
        r3.ta(r2);
        r3.Xf(new FamilyGroupPresenter$addVaultAndTaskEntrance$1$1(this));
        Intrinsics.checkNotNullExpressionValue(r3, "addVaultAndTaskEntrance$lambda$11");
        VaultEntrancePresenter.Bf(r3, false, null, 2, null);
        TaskEntrancePresenter r7 = (TaskEntrancePresenter) getPresenter(TaskEntrancePresenter.class);
        r7.Ff("2");
        MyJoinChannelItem r8 = this.o;
        if (r8 == null) goto L19;
        String r9 = r8.cid;
    L20:
        if (r9 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue(r9, "mFamilyChannelInfo?.cid ?: \"\"");
        r6 = r9;
    L23:
        r7.Ef(r6);
        ChannelFamilyFloatLayout r10 = this.j;
        if (r10 == null) goto L26;
        r1 = r10.findViewById(R.id.task_holder);
    L26:
        Intrinsics.e(r1);
        r7.ta(r1);
        r7.Df();
        r7.Hf();
        r7.If(new FamilyGroupPresenter$addVaultAndTaskEntrance$2$1(this));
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

    private final void Pf(EnterParam r10, long r11, MyJoinChannelItem r13) {
        ChannelFamilyFloatLayout r0 = new ChannelFamilyFloatLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        this.j = r0;
        YYPlaceHolderView r1 = this.i;
        if (r1 == null) goto L5;
        Intrinsics.e(r0);
        r1.c(r0);
    L5:
        this.i = null;
        ChannelFamilyFloatLayout r2 = this.j;
        if (r2 == null) goto L8;
        e0 r3 = getChannel();
        String r5 = cf();
        BasePresenter r4 = getPresenter(IPublicScreenModulePresenter.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getPresenter\n        (IP…ulePresenter::class.java)");
        r2.N0(r3, r10, r13, r5, r11, (IPublicScreenModulePresenter) r4);
    L8:
        View r12 = bf().m(R.id.familyDismissHolder);
        if (r12 != null) goto L11;
    L15:
        ChannelFamilyFloatLayout r14 = this.j;
        if (r14 == null) goto L19;
        r14.setMFamilyGroupCallback(this.t);
    L19:
        com.yy.hiyo.channel.base.service.j r15 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r13.cid);
        if (r15 != null) goto L22;
        return;
    L22:
        r15.x().zb(new b(this, r15, r10));
        return;
    L11:
        if ((r12 instanceof YYPlaceHolderView) == false) goto L15;
        ChannelFamilyFloatLayout r16 = this.j;
        if (r16 == null) goto L15;
        r16.L0((YYPlaceHolderView) r12);
        goto L15
    }

    private final void Qf() {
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

    private final void Uf() {
        getChannel().E3().Ab(new c(this));
    }

    private final void Vf() {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).DJ(new d(this));
    }

    private final Map<String, String> Wf() {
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

    private final com.yy.base.event.kvo.helper.a Xf() {
        return (com.yy.base.event.kvo.helper.a) this.p.getValue();
    }

    private final void Yf(com.yy.hiyo.channel.base.service.j r9, EnterParam r10) {
        ChannelFamilyFloatLayout r0 = this.j;
        YYPlaceHolderView r1 = null;
        if (r0 == null) goto L5;
        YYPlaceHolderView r5 = (YYPlaceHolderView) r0.findViewById(R.id.familyChatHolder);
    L6:
        if (r5 != null) goto L8;
        return;
    L8:
        this.h = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).rf(r9, r10, r5, new e(this), false);
        ChannelFamilyFloatLayout r11 = this.j;
        if (r11 == null) goto L11;
        r1 = (YYPlaceHolderView) r11.findViewById(R.id.activityHolder);
    L11:
        if (r1 != null) goto L13;
        return;
    L13:
        ((FamilyBannerActivityPresenter) getPresenter(FamilyBannerActivityPresenter.class)).ta(r1);
        g0 r12 = r9.E3();
        String r13 = r9.e();
        Intrinsics.checkNotNullExpressionValue(r13, "enterChannel.channelId");
        r12.gd(r13, new f(this));
        ag();
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void Zf() {
        FamilyPartyPresenter r0 = (FamilyPartyPresenter) getPresenter(FamilyPartyPresenter.class);
        ChannelFamilyFloatLayout r1 = this.j;
        if (r1 == null) goto L8;
        View r2 = r1.findViewById(R.id.family_party_notice_holder);
        if (r2 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById<View>(R.id.…mily_party_notice_holder)");
        r0.ta(r2);
        return;
    L9:
        return;
    }

    private final void ag() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L5;
        r0.d(f0.class, new com.yy.hiyo.channel.component.familygroup.c(this));
    L5:
        FamilyPartyModuleData r1 = ((com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.service.familypartyactivity.d.class)).N6();
        Xf().d(r1);
    }

    private static final void bg(final FamilyGroupPresenter r4, f0 r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 == null) goto L7;
        t<com.yy.hiyo.channel.base.bean.family.b> r0 = r5.l9();
        if (r0 == null) goto L7;
        r0.j(r4.mo770getLifeCycleOwner(), new com.yy.hiyo.channel.component.familygroup.e(r4));
    L7:
        if (r5 == null) goto L9;
        r5.sM();
    L9:
        if (r5 == null) goto L14;
        LiveData<com.yy.appbase.eventobserver.a<String>> r1 = r5.Cl();
        if (r1 == null) goto L14;
        r1.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new FamilyGroupPresenter$initObserve$1$2(r4)));
    L14:
        if (r4.getChannel().v().entry == 130) goto L19;
        if (r5 == null) goto L19;
        LiveData<com.yy.appbase.eventobserver.a<FamilyCallStart>> r2 = r5.s3();
        if (r2 == null) goto L19;
        r2.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new FamilyGroupPresenter$initObserve$1$3(r4)));
    L19:
        if (r5 == null) goto L23;
        LiveData<com.yy.appbase.eventobserver.a<Boolean>> r3 = r5.yF();
        if (r3 == null) goto L23;
        r3.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new FamilyGroupPresenter$initObserve$1$4(r4)));
    L23:
        if (r5 == null) goto L28;
        LiveData<com.yy.appbase.eventobserver.a<Boolean>> r6 = r5.Of();
        if (r6 == null) goto L29;
        r6.j(r4.mo770getLifeCycleOwner(), new com.yy.appbase.eventobserver.b(new FamilyGroupPresenter$initObserve$1$5(r4)));
        return;
    L29:
        return;
    }

    private static final void cg(FamilyGroupPresenter r3, com.yy.hiyo.channel.base.bean.family.b r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r4 == null) goto L5;
        String r0 = r4.toString();
    L6:
        com.yy.base.logger.m.b("FamilyGroupPresenter", r0, new Object[0]);
        ChannelFamilyFloatLayout r5 = r3.j;
        if (r5 == null) goto L10;
        r5.setCurrentLuckyBagActivity(r4);
        return;
    L10:
        return;
    L5:
        r0 = null;
        goto L6
    }

    private final void dg(Function1<? super Boolean, Unit> r4) {
        MyJoinChannelItem r0 = this.o;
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
        n r5 = (n) ServiceManagerProxy.getService(n.class);
        MyJoinChannelItem r6 = this.o;
        if (r6 == null) goto L17;
        r1 = r6.cid;
    L17:
        if (r1 != null) goto L19;
        r1 = "";
    L19:
        r5.H0(r1, new g(r4));
        return;
    L8:
        if (r2.length() == 0) goto L11;
        r3 = false;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    private final void eg(String r2) {
        fg(r2, null);
    }

    private final void fg(String r3, Map<String, String> r4) {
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

    private final void gg(final FamilyNoticeType r4) {
        if (r4 != FamilyNoticeType.FamilyCall) goto L5;
    L7:
        final com.yy.appbase.eventobserver.a<FamilyCallStart> r0 = ((f0) ServiceManagerProxy.getService(f0.class)).s3().f();
        if (r0 != null) goto L10;
        return;
    L10:
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r1 = this.h;
        if (r1 == null) goto L14;
        r1.I0(new com.yy.hiyo.channel.component.familygroup.f(r4, r0, this));
        return;
    L14:
        return;
    L5:
        if (r4 == FamilyNoticeType.FamilyImport) goto L7;
    }

    private static final boolean hg(FamilyNoticeType r8, com.yy.appbase.eventobserver.a r9, final FamilyGroupPresenter r10, BaseImMsg r11, final int r12) {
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
        u.X(new com.yy.hiyo.channel.component.familygroup.g(r10, r12), 500);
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
        u.X(new com.yy.hiyo.channel.component.familygroup.h(r10, r12), 500);
    L22:
        return true;
    L26:
        return false;
    }

    private static final void ig(FamilyGroupPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r3 = r1.h;
        if (r3 == null) goto L6;
        r3.b1(r2);
        return;
    }

    public static /* synthetic */ boolean jf(FamilyNoticeType r0, com.yy.appbase.eventobserver.a r1, FamilyGroupPresenter r2, BaseImMsg r3, int r4) {
        return hg(r0, r1, r2, r3, r4);
    }

    private static final void jg(FamilyGroupPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r3 = r1.h;
        if (r3 == null) goto L6;
        r3.b1(r2);
        return;
    }

    public static /* synthetic */ void kf(FamilyGroupPresenter r0, int r1) {
        mg(r0, r1);
    }

    private final void kg() {
        final com.yy.hiyo.channel.base.bean.family.b r0 = ((f0) ServiceManagerProxy.getService(f0.class)).l9().f();
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r1 = this.h;
        if (r1 == null) goto L9;
        r1.I0(new com.yy.hiyo.channel.component.familygroup.d(r0, this));
        return;
    }

    public static /* synthetic */ void lf(FamilyGroupPresenter r0, f0 r1) {
        bg(r0, r1);
    }

    private static final boolean lg(com.yy.hiyo.channel.base.bean.family.b r1, final FamilyGroupPresenter r2, BaseImMsg r3, final int r4) {
        Intrinsics.checkNotNullParameter(r1, "$luckyBagData");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if ((r3 instanceof FamilyGetLuckyBagMsg) == true) goto L5;
        return false;
    L5:
        if (Intrinsics.c(((FamilyGetLuckyBagMsg) r3).getBagId(), r1.b()) == false) goto L13;
        if (r4 < 0) goto L12;
        u.X(new com.yy.hiyo.channel.component.familygroup.i(r2, r4), 500);
        return true;
    L12:
        return true;
    L13:
        return false;
    }

    public static /* synthetic */ void mf(FamilyGroupPresenter r0, int r1) {
        jg(r0, r1);
    }

    private static final void mg(FamilyGroupPresenter r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r3 = r1.h;
        if (r3 == null) goto L6;
        r3.b1(r2);
        return;
    }

    public static /* synthetic */ void nf(FamilyGroupPresenter r0, com.yy.hiyo.channel.base.bean.family.b r1) {
        cg(r0, r1);
    }

    private final void ng(boolean r18) {
        if (com.yy.hiyo.login.base.utils.a.a(11) == false) goto L5;
        return;
    L5:
        FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        InputDialog r1 = new InputDialog(r2);
        this.k = r1;
        r1.L1(this.r);
        InputDialog r3 = this.k;
        if (r3 == null) goto L8;
        r3.K1(this.s);
    L8:
        InputDialog r4 = this.k;
        if (r4 == null) goto L12;
        InputDialog.U1(r4, r18, "", false, "", 0, null, false, 0, null, 448, null);
        return;
    }

    private final void og(com.yy.hiyo.channel.base.bean.family.c r5) {
        if (ef() != null) goto L6;
        com.yy.base.logger.m.d("FamilyGroupPresenter", "window null", new Object[0]);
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
        qg(this, r6, 0, 2, null);
        return;
    L18:
        if (this.m != null) goto L20;
        this.m = new GetLuckyBagResultLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        r1.addRule(13, -1);
        ef().getExtLayer().addView(this.m, r1);
    L20:
        Prize r7 = r5.b().get(0);
        GetLuckyBagResultLayout r3 = this.m;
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

    public static /* synthetic */ boolean pf(com.yy.hiyo.channel.base.bean.family.b r0, FamilyGroupPresenter r1, BaseImMsg r2, int r3) {
        return lg(r0, r1, r2, r3);
    }

    public static /* synthetic */ void qf(FamilyGroupPresenter r0, int r1) {
        ig(r0, r1);
    }

    public static /* synthetic */ void qg(FamilyGroupPresenter r0, String r1, int r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        r0.pg(r1, r2);
    }

    public static final /* synthetic */ void rf(FamilyGroupPresenter r0) {
        r0.Of();
    }

    public static final /* synthetic */ void sf(FamilyGroupPresenter r0, EnterParam r1, long r2, MyJoinChannelItem r4) {
        r0.Pf(r1, r2, r4);
    }

    public static final /* synthetic */ void tf(FamilyGroupPresenter r0) {
        r0.Qf();
    }

    public static final /* synthetic */ void uf(FamilyGroupPresenter r0) {
        r0.Vf();
    }

    public static final /* synthetic */ Map vf(FamilyGroupPresenter r0) {
        return r0.Wf();
    }

    public static final /* synthetic */ long wf(FamilyGroupPresenter r2) {
        return r2.n;
    }

    public static final /* synthetic */ ChannelFamilyFloatLayout xf(FamilyGroupPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ MyJoinChannelItem yf(FamilyGroupPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ InputDialog zf(FamilyGroupPresenter r0) {
        return r0.k;
    }

    public final void Rf() {
        ChannelFamilyFloatLayout r0 = this.j;
        if (r0 == null) goto L6;
        r0.z0(false);
        return;
    }

    public final void Sf() {
        if (this.q == false) goto L5;
        return;
    L5:
        this.q = true;
        f0 r0 = (f0) ServiceManagerProxy.getService(f0.class);
        if (r0 == null) goto L9;
        r0.Sq(new FamilyGroupPresenter$doGainLuckyBag$1(this));
        return;
    }

    public final void Tf() {
        ChannelFamilyFloatLayout r0 = this.j;
        if (r0 == null) goto L6;
        r0.E0(false);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.cbase.publicscreen.callback.c r0 = this.h;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        ChannelFamilyFloatLayout r1 = this.j;
        if (r1 == null) goto L8;
        r1.U1();
    L8:
        FamilyLuckyBagToastLayout r2 = this.l;
        if (r2 == null) goto L11;
        r2.onDestroy();
    L11:
        Xf().a();
    }

    @KvoMethodAnnotation(name = "state", sourceClass = FamilyPartyModuleData.class)
    public final void onFamilyPartyStateChange(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "eventIntent");
        Integer r0 = (Integer) r6.o();
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.checkNotNullExpressionValue(r7, "eventIntent.source<FamilyPartyModuleData>()");
        FamilyPartyModuleData r8 = (FamilyPartyModuleData) r7;
        Act r1 = r8.getActivity();
        String r2 = null;
        if (r1 == null) goto L7;
        FamilyInfo r3 = r1.family;
        if (r3 == null) goto L7;
        String r4 = r3.fid;
    L8:
        z r5 = getChannel().E3().y6();
        if (r5 == null) goto L11;
        String r9 = r5.d();
    L12:
        boolean r10 = Intrinsics.c(r4, r9);
        int r11 = ActStatus.Beginning.getValue();
        if (r0 != null) goto L16;
        return;
    L16:
        if (r11 != r0.intValue()) goto L36;
        if (r10 == false) goto L37;
        String r12 = "";
        String r13 = com.yy.appbase.account.a.a().getString("key_family_party_show_id", "");
        Act r14 = r8.getActivity();
        if (r14 == null) goto L21;
        String r15 = r14.act_id;
    L22:
        if (r15 != null) goto L25;
        r15 = "";
    L25:
        if (Intrinsics.c(r13, r15) == true) goto L38;
        w r16 = com.yy.appbase.account.a.a();
        Act r17 = r8.getActivity();
        if (r17 == null) goto L29;
        r2 = r17.act_id;
    L29:
        if (r2 == null) goto L32;
        r12 = r2;
    L32:
        r16.putString("key_family_party_show_id", r12);
        ChannelFamilyFloatLayout r18 = this.j;
        if (r18 == null) goto L39;
        r18.setNoticeMsg(FamilyNoticeType.FamilyParty);
        return;
    L39:
        return;
    L38:
        return;
    L21:
        r15 = null;
        goto L22
    L37:
        return;
    L36:
        return;
    L11:
        r9 = null;
    L7:
        r4 = null;
        goto L8
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onPageStop() {
        Qf();
    }

    public final void pg(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        if (ef() != null) goto L7;
        com.yy.base.logger.m.d("FamilyGroupPresenter", "window null", new Object[0]);
        return;
    L7:
        if (this.l != null) goto L9;
        this.l = new FamilyLuckyBagToastLayout(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(13, -1);
        ef().getExtLayer().addView(this.l, r0);
    L9:
        FamilyLuckyBagToastLayout r1 = this.l;
        if (r1 == null) goto L13;
        r1.u(r4, r5);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        if (com.yy.appbase.abtest.newab.d.l.x().matchB() == false) goto L6;
        return;
    L6:
        if ((r2 instanceof YYPlaceHolderView) == true) goto L8;
        return;
    L8:
        this.i = (YYPlaceHolderView) r2;
        Uf();
    }
}
