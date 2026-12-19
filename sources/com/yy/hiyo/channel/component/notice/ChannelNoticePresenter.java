package com.yy.hiyo.channel.component.notice;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.utils.n0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.callback.f;
import com.yy.hiyo.channel.base.callback.g;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.component.notice.view.ChannelNoticeLayout;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelNoticePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {

    @NotNull
    public static final b n = null;

    @Nullable
    private ChannelDetailInfo h;

    @Nullable
    private ChannelNoticeLayout i;

    @Nullable
    private f j;

    @Nullable
    private GroupSettingViewModel k;
    private int l;

    @NotNull
    private final LiveData<Boolean> m;

    public static final class a implements f {
        final /* synthetic */ ChannelNoticePresenter a;

        a(ChannelNoticePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void A(String r1, List r2) {
            com.yy.hiyo.channel.base.callback.e.v(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.h
        public /* synthetic */ void B(String r1, String r2, BaseImMsg r3) {
            g.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void C(String r1, NotifyDataDefine.SetHiddenChannelNick r2) {
            com.yy.hiyo.channel.base.callback.e.s(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void D(String r1, NotifyDataDefine.DisbandGroup r2) {
            com.yy.hiyo.channel.base.callback.e.i(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public void E(@Nullable String r3, @Nullable NotifyDataDefine.SetAnnouncement r4) {
            m.s("cpt", "公告变更 " + com.yy.base.utils.json.a.o(r4));
            ChannelDetailInfo r0 = ChannelNoticePresenter.lf(this.a);
            String r1 = null;
            if (r0 == null) goto L7;
            ChannelInfo r2 = r0.baseInfo;
            if (r2 == null) goto L7;
            String r5 = r2.getChannelId();
        L9:
            if (Intrinsics.c(r3, r5) == false) goto L15;
            ChannelNoticePresenter r6 = this.a;
            if (r4 == null) goto L13;
            r1 = r4.announcement;
        L13:
            ChannelNoticePresenter.nf(r6, r1);
            return;
        L15:
            return;
        L7:
            r5 = null;
            goto L9
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void F(String r1, long r2) {
            com.yy.hiyo.channel.base.callback.e.j(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void G(String r1, NotifyDataDefine.InviteApprove r2) {
            com.yy.hiyo.channel.base.callback.e.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f, com.yy.hiyo.channel.base.callback.h
        public /* synthetic */ void b(String r1, q r2) {
            com.yy.hiyo.channel.base.callback.e.f(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void c(String r1, NotifyDataDefine.SetGuestSpeakLimit r2) {
            com.yy.hiyo.channel.base.callback.e.m(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void f(String r1, NotifyDataDefine.ChannelNewPost r2) {
            com.yy.hiyo.channel.base.callback.e.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void g(String r1, NotifyDataDefine.CreateGroup r2) {
            com.yy.hiyo.channel.base.callback.e.h(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void h(String r1, NotifyDataDefine.FamilyShowNotify r2) {
            com.yy.hiyo.channel.base.callback.e.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void i(String r1, NotifyDataDefine.SetName r2) {
            com.yy.hiyo.channel.base.callback.e.o(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void j(String r1, NotifyDataDefine.SetPicSendMode r2) {
            com.yy.hiyo.channel.base.callback.e.t(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void k(String r1, NotifyDataDefine.SetJoinMode r2) {
            com.yy.hiyo.channel.base.callback.e.n(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void m(String r1, NotifyDataDefine.InviteApproveStatus r2) {
            com.yy.hiyo.channel.base.callback.e.e(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void n(String r1, NotifyDataDefine.SetSpeakMode r2) {
            com.yy.hiyo.channel.base.callback.e.q(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void o(String r1, NotifyDataDefine.SetVoiceEnterMode r2) {
            com.yy.hiyo.channel.base.callback.e.r(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void p(String r1, NotifyDataDefine.SetRole r2) {
            com.yy.hiyo.channel.base.callback.e.p(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void r(String r1, NotifyDataDefine.SetHiddenChannelTitle r2) {
            com.yy.hiyo.channel.base.callback.e.u(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void s(String r1, List r2) {
            com.yy.hiyo.channel.base.callback.e.k(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void w(String r1, NotifyDataDefine.ChannelNewPost r2) {
            com.yy.hiyo.channel.base.callback.e.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.callback.f
        public /* synthetic */ void z(String r1, long r2, boolean r4, long r5) {
            com.yy.hiyo.channel.base.callback.e.g(this, r1, r2, r4, r5);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements d1.f {
        final /* synthetic */ ChannelNoticePresenter a;

        c(ChannelNoticePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            m.l("cpt", "request get my roleType failed, cid: " + r1 + "  errorCode: " + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r3, int r4) {
            m.l("ChannelSettingController", "request my roleType: " + r4, new Object[0]);
            ChannelNoticePresenter.mf(this.a, r4);
        }
    }

    static {
        n = new b(null);
    }

    public ChannelNoticePresenter() {
        this.l = -1;
        this.m = new t();
        if (this.j != null) goto L10;
        this.j = new a(this);
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L12;
        r1.wD(this.j);
        return;
    L12:
        return;
    L11:
        return;
    }

    public static /* synthetic */ void jf(ChannelNoticePresenter r0, View r1) {
        uf(r0, r1);
    }

    public static /* synthetic */ void kf(ChannelNoticePresenter r0, View r1) {
        vf(r0, r1);
    }

    public static final /* synthetic */ ChannelDetailInfo lf(ChannelNoticePresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void mf(ChannelNoticePresenter r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void nf(ChannelNoticePresenter r0, String r1) {
        r0.zf(r1);
    }

    private final void pf() {
        ChannelNoticeLayout r0 = this.i;
        if (r0 == null) goto L6;
        r0.setClickListener(null);
    L6:
        this.i = null;
    }

    private final String rf() {
        StringBuilder r0 = new StringBuilder();
        r0.append("key_has_show_channel_notice_");
        StringBuilder r1 = new StringBuilder();
        ChannelDetailInfo r2 = this.h;
        String r3 = null;
        if (r2 == null) goto L7;
        ChannelInfo r4 = r2.baseInfo;
        if (r4 == null) goto L7;
        String r5 = r4.getChannelId();
    L8:
        r1.append(r5);
        ChannelDetailInfo r6 = this.h;
        if (r6 == null) goto L13;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L13;
        r3 = r7.announcement;
    L13:
        r1.append(r3);
        r1.append(com.yy.appbase.account.b.n());
        r0.append(n0.g(r1.toString()));
        return r0.toString();
    L7:
        r5 = null;
        goto L8
    }

    private final void sf() {
        Message r0 = Message.obtain();
        String r2 = null;
        if (this.l != 15) goto L13;
        ChannelDetailInfo r1 = this.h;
        if (r1 == null) goto L9;
        ChannelInfo r3 = r1.baseInfo;
        if (r3 == null) goto L9;
        String r4 = r3.announcement;
    L11:
        if (TextUtils.isEmpty(r4) == false) goto L13;
        int r5 = com.yy.appbase.a.d.M;
    L14:
        r0.what = r5;
        Bundle r6 = new Bundle();
        ChannelDetailInfo r7 = this.h;
        if (r7 == null) goto L19;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L19;
        String r9 = r8.getChannelId();
    L20:
        r6.putString("currentGroupId", r9);
        ChannelDetailInfo r10 = this.h;
        if (r10 == null) goto L25;
        ChannelInfo r11 = r10.baseInfo;
        if (r11 == null) goto L25;
        String r12 = r11.announcement;
    L26:
        r6.putString("contentData", r12);
        r0.setData(r6);
        v.r().v(r0);
        com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "notice_click");
        ChannelDetailInfo r14 = this.h;
        if (r14 == null) goto L31;
        ChannelInfo r15 = r14.baseInfo;
        if (r15 == null) goto L31;
        r2 = r15.getChannelId();
    L31:
        i.O(r13.p("room_id", r2));
        return;
    L25:
        r12 = null;
    L19:
        r9 = null;
    L9:
        r4 = null;
    L13:
        r5 = com.yy.appbase.a.d.w;
        goto L14
    }

    private static final void uf(ChannelNoticePresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.sf();
        r0.xf();
        com.yy.base.utils.d1.u(r0.rf(), true);
    }

    private static final void vf(ChannelNoticePresenter r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.xf();
        com.yy.base.utils.d1.u(r3.rf(), true);
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "notify_pop_close_click");
        ChannelDetailInfo r0 = r3.h;
        String r1 = null;
        if (r0 == null) goto L7;
        ChannelInfo r2 = r0.baseInfo;
        if (r2 == null) goto L7;
        String r6 = r2.getChannelId();
    L8:
        com.yy.yylite.commonbase.hiido.a r7 = r5.p("room_id", r6);
        ChannelDetailInfo r8 = r3.getChannel().x().a1();
        if (r8 == null) goto L13;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L13;
        String r10 = Integer.valueOf(r9.firstType).toString();
    L14:
        com.yy.yylite.commonbase.hiido.a r11 = r7.p("themeone_id", r10);
        ChannelDetailInfo r12 = r3.getChannel().x().a1();
        if (r12 == null) goto L19;
        ChannelInfo r13 = r12.baseInfo;
        if (r13 == null) goto L19;
        r1 = Integer.valueOf(r13.secondType).toString();
    L19:
        i.O(r11.p("themetwo_id", r1));
        return;
    L13:
        r10 = null;
    L7:
        r6 = null;
        goto L8
    }

    private final void xf() {
        ChannelNoticeLayout r0 = this.i;
        if (r0 == null) goto L5;
        k.E(r0);
    L5:
        LiveData<Boolean> r1 = this.m;
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        ((t) r1).q(Boolean.FALSE);
    }

    private final void yf() {
        ChannelNoticeLayout r0 = this.i;
        if (r0 == null) goto L5;
        k.Y(r0);
    L5:
        LiveData<Boolean> r1 = this.m;
        Intrinsics.f(r1, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Boolean>");
        ((t) r1).q(Boolean.TRUE);
    }

    private final void zf(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L7;
        xf();
        return;
    L7:
        if (com.yy.base.utils.d1.g(rf(), false) == false) goto L10;
        xf();
        return;
    L10:
        ChannelNoticeLayout r0 = this.i;
        if (r0 == null) goto L13;
        Intrinsics.e(r4);
        r0.setNotice(r4);
    L13:
        yf();
        com.yy.base.utils.d1.u(rf(), true);
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "notice_show");
        ChannelDetailInfo r1 = this.h;
        String r2 = null;
        if (r1 == null) goto L18;
        ChannelInfo r3 = r1.baseInfo;
        if (r3 == null) goto L18;
        String r6 = r3.getChannelId();
    L19:
        com.yy.yylite.commonbase.hiido.a r7 = r5.p("room_id", r6);
        ChannelDetailInfo r8 = getChannel().x().a1();
        if (r8 == null) goto L24;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L24;
        String r10 = Integer.valueOf(r9.firstType).toString();
    L25:
        com.yy.yylite.commonbase.hiido.a r11 = r7.p("themeone_id", r10);
        ChannelDetailInfo r12 = getChannel().x().a1();
        if (r12 == null) goto L30;
        ChannelInfo r13 = r12.baseInfo;
        if (r13 == null) goto L30;
        r2 = Integer.valueOf(r13.secondType).toString();
    L30:
        i.O(r11.p("themetwo_id", r2));
        return;
    L24:
        r10 = null;
    L18:
        r6 = null;
        goto L19
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        pf();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L7;
        r1.Fl(this.j);
    L7:
        this.j = null;
    }

    @NotNull
    public final LiveData<Boolean> qf() {
        return this.m;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        pf();
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ChannelNoticeLayout r0 = new ChannelNoticeLayout(r1);
        ((YYPlaceHolderView) r4).c(r0);
        r0.setClickListener(new com.yy.hiyo.channel.component.notice.a(this));
        r0.setCloseClickListener(new com.yy.hiyo.channel.component.notice.b(this));
        this.i = r0;
        xf();
    }

    public final boolean tf() {
        ChannelNoticeLayout r0 = this.i;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() == 0) goto L7;
        return false;
    L7:
        return true;
    }

    public final void wf(@NotNull ChannelDetailInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "channelDetail");
        this.h = r3;
        String r0 = null;
        if (r3 == null) goto L7;
        ChannelInfo r4 = r3.baseInfo;
        if (r4 == null) goto L7;
        String r5 = r4.getChannelId();
    L8:
        String r6 = CommonExtensionsKt.h(r5);
        if (r6 == null) goto L11;
        GroupSettingViewModel r1 = new GroupSettingViewModel(r6);
        this.k = r1;
        r1.C(new c(this));
    L11:
        ChannelDetailInfo r7 = this.h;
        if (r7 == null) goto L16;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L16;
        r0 = r8.announcement;
    L16:
        zf(r0);
        return;
    L7:
        r5 = null;
        goto L8
    }
}
