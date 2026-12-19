package com.yy.hiyo.im.session.ui.window.chattab.page.channel;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import androidx.lifecycle.Lifecycle;
import com.google.android.material.appbar.AppBarLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.u1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.activity.ChannelActivityEntranceLayout;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.service.certification.CertificationItem;
import com.yy.hiyo.channel.base.service.p0;
import com.yy.hiyo.channel.creator.bean.ChannelTemplateData;
import com.yy.hiyo.channel.zone.ChannelZoneLayout;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.im.session.base.data.PartyResResultBean;
import com.yy.hiyo.im.session.base.view.PartySource;
import com.yy.hiyo.im.session.ui.window.chattab.channeltemplate.ChannelTemplateDescriptionDialog;
import com.yy.hiyo.im.session.ui.window.chattab.tab.ChannelTab;
import com.yy.weight.YYPlaceHolderView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ImChannelPage implements com.yy.hiyo.im.session.base.interfaces.g {

    @NotNull
    public static final a A = null;

    @NotNull
    private final Context a;

    @NotNull
    private final ChannelTab b;

    @NotNull
    private final MyJoinChannelItem c;

    @Nullable
    private View d;

    @NotNull
    private final ImChannelTabContext f;

    @Nullable
    private AppBarLayout g;

    @Nullable
    private RecycleImageView h;

    @Nullable
    private YYView i;

    @Nullable
    private YYTextView j;

    @Nullable
    private YYTextView k;

    @Nullable
    private YYImageView l;

    @Nullable
    private YYTextView m;

    @Nullable
    private YYTextView n;

    @Nullable
    private YYImageView o;

    @Nullable
    private YYImageView p;

    @Nullable
    private YYPlaceHolderView q;

    @Nullable
    private YYPlaceHolderView r;

    @NotNull
    private com.yy.hiyo.im.session.base.view.a s;

    @Nullable
    private View t;

    @NotNull
    private f u;

    @Nullable
    private com.yy.hiyo.highlight.a v;

    @NotNull
    private final List<com.yy.hiyo.highlight.parameter.b> w;
    private boolean x;

    @NotNull
    private final kotlin.j y;

    @NotNull
    private final com.yy.base.event.kvo.helper.a z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.a<CertificationItem> {
        final /* synthetic */ ImChannelPage a;

        b(ImChannelPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((CertificationItem) r1, r2);
        }

        public void a(@NotNull CertificationItem r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            YYImageView r4 = ImChannelPage.f(this.a);
            if (r4 == null) goto L5;
            com.yy.weight.extensions.k.Y(r4);
        L5:
            com.yy.base.imageloader.g.C(ImChannelPage.f(this.a), r2.getPrefixIcon(), 22, 22);
        }
    }

    static {
        A = new a(null);
    }

    public ImChannelPage(@NotNull Context r9, @NotNull ChannelTab r10) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "channelTab");
        this.a = r9;
        this.b = r10;
        MyJoinChannelItem r0 = r10.getChannelItem();
        this.c = r0;
        ImChannelTabContext r2 = new ImChannelTabContext(r9);
        this.f = r2;
        com.yy.hiyo.im.session.base.service.a r1 = (com.yy.hiyo.im.session.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.a.class);
        String r3 = r10.getChannelItem().cid;
        Intrinsics.checkNotNullExpressionValue(r3, "channelTab.channelItem.cid");
        this.s = com.yy.hiyo.im.session.base.service.a.C1948a.a(r1, r2, r3, PartySource.IM, false, 8, null);
        this.u = new com.yy.hiyo.im.session.ui.window.chattab.page.channel.b(r10);
        this.w = new ArrayList();
        this.y = kotlin.k.b(ImChannelPage$service$2.INSTANCE);
        this.z = new com.yy.base.event.kvo.helper.a(this);
        String r11 = r0.cid;
        if (r11 != null) goto L5;
    L8:
        boolean r12 = true;
    L9:
        if (r12 == true) goto L12;
        com.yy.hiyo.im.session.base.service.a r13 = l();
        Intrinsics.checkNotNullExpressionValue(r11, "cid");
        r13.O7(r11);
        return;
    L12:
        return;
    L5:
        if (kotlin.text.h.C(r11) == true) goto L8;
        r12 = false;
        goto L9
    }

    private final boolean A(String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
    L12:
        return true;
    L11:
        if (Intrinsics.c(r4, "https://o-static.ihago.net/ikxd/22e01f3a0ae739ace0d43f4216037839/groupframe.png") == true) goto L12;
        return false;
    L5:
        if (r4.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final void B() {
        com.yy.hiyo.im.session.ui.window.o.a.e(this.c.cid, Integer.valueOf(l().a().getChannelPartyList().size()));
    }

    private final void C() {
        if ((!this.w.isEmpty()) == false) goto L18;
        com.yy.hiyo.highlight.a r0 = this.v;
        if (r0 == null) goto L19;
        com.yy.hiyo.highlight.a r1 = r0.e(this.w);
        if (r1 == null) goto L20;
        com.yy.hiyo.highlight.a r2 = r1.c(Color.parseColor("#80000000"));
        if (r2 == null) goto L21;
        com.yy.hiyo.highlight.a r3 = r2.b(true);
        if (r3 == null) goto L22;
        com.yy.hiyo.highlight.a r4 = r3.f(ImChannelPage$showGuide$1.INSTANCE);
        if (r4 == null) goto L23;
        com.yy.hiyo.highlight.a r5 = r4.g(ImChannelPage$showGuide$2.INSTANCE);
        if (r5 == null) goto L24;
        r5.h();
        return;
    L24:
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    }

    private final void D() {
        com.yy.hiyo.channel.base.service.j r0 = k();
        if (r0 == null) goto L7;
        p0 r1 = r0.P2();
        if (r1 == null) goto L7;
        r1.N9(this.f, this.c);
    L7:
        com.yy.hiyo.im.session.ui.window.o.a.d(this.c.cid);
    }

    private final void E() {
        com.yy.hiyo.im.session.base.data.a r0 = l().a().getEnterChannelTabParam();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.c() == 0) goto L8;
        return;
    L8:
        if (r0.d() == true) goto L10;
        return;
    L10:
        if (kotlin.text.h.C(r0.b()) == false) goto L12;
        return;
    L12:
        if (kotlin.text.h.C(r0.a()) == false) goto L15;
        return;
    L15:
        if (Intrinsics.c(r0.b(), this.c.cid) == true) goto L18;
        return;
    L18:
        if (com.yy.hiyo.im.base.n.b.getBoolean("had_shown_template_dialog_" + r0.b(), false) == false) goto L20;
        return;
    L20:
        Iterator<ChannelTemplateData> r1 = ((com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class)).a().getChannelTemplateList().iterator();
    L22:
        if (r1.hasNext() == false) goto L26;
        ChannelTemplateData r2 = r1.next();
        if (Intrinsics.c(r2.getId(), r0.a()) == false) goto L22;
    L27:
        ChannelTemplateData r3 = r2;
        if (r3 != null) goto L31;
        return;
    L31:
        if (kotlin.text.h.C(r3.getDialogTitle()) == false) goto L33;
        return;
    L33:
        if (kotlin.text.h.C(r3.getDialogDesc()) == false) goto L35;
        return;
    L35:
        if (r3.getPartyList().isEmpty() == true) goto L48;
        ChannelTemplateDescriptionDialog r4 = new ChannelTemplateDescriptionDialog();
        new com.yy.framework.core.ui.dialog.frame.h(this.a).x(r4);
        r4.c(this.c, r3);
        com.yy.hiyo.im.base.n.b.putBoolean("had_shown_template_dialog_" + r0.b(), true);
        return;
    L48:
        return;
    L26:
        r2 = null;
        goto L27
    }

    private final void F() {
        YYTextView r0 = this.j;
        if (r0 == null) goto L6;
        r0.setText(this.c.name);
    L6:
        YYTextView r1 = this.k;
        if (r1 == null) goto L10;
        r1.setText(String.valueOf(this.c.roleCount));
    L10:
        YYImageView r2 = this.l;
        if (r2 == null) goto L14;
        com.yy.weight.extensions.k.E(r2);
    L14:
        if (this.c.isFamily() == false) goto L19;
        YYImageView r3 = this.l;
        if (r3 == null) goto L18;
        com.yy.weight.extensions.k.Y(r3);
    L18:
        com.yy.base.imageloader.g.Z(R.drawable.icon_im_channel_famiy, this.l, com.yy.base.imageloader.d.a());
        return;
    L19:
        com.yy.hiyo.channel.base.service.j r4 = k();
        if (r4 == null) goto L26;
        com.yy.hiyo.channel.base.service.certification.a r5 = r4.m3();
        if (r5 == null) goto L27;
        r5.R2(new b(this));
        return;
    L27:
        return;
    }

    public static /* synthetic */ void a(boolean r0, ImChannelPage r1, boolean r2) {
        h(r0, r1, r2);
    }

    public static /* synthetic */ void b(ImChannelPage r0, View r1) {
        u(r0, r1);
    }

    public static /* synthetic */ void c(ImChannelPage r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void d(ImChannelPage r0, AppBarLayout r1, int r2) {
        o(r0, r1, r2);
    }

    public static final /* synthetic */ ChannelTab e(ImChannelPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ YYImageView f(ImChannelPage r0) {
        return r0.l;
    }

    private final void g() {
        if (l().fy() == false) goto L5;
        return;
    L5:
        if (u1.a.a("40500") == false) goto L7;
    L8:
        final boolean r0 = d1.g("key_im_channel_show_channel_guide", false);
        final boolean r1 = d1.g("key_im_channel_show_party_guide", false);
        if (r0 == false) goto L11;
        if (r1 == false) goto L11;
        return;
    L11:
        com.yy.base.taskexecutor.u.X(new j(r0, this, r1), 0);
        return;
    L7:
        if (com.yy.base.env.l.G() == true) goto L8;
    }

    private static final void h(boolean r1, ImChannelPage r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1 == true) goto L5;
        r2.w.add(r2.i());
    L5:
        if (r3 == true) goto L9;
        com.yy.hiyo.highlight.parameter.b r4 = r2.j();
        if (r4 == null) goto L9;
        r2.w.add(r4);
    L9:
        r2.C();
    }

    private final com.yy.hiyo.highlight.parameter.b i() {
        com.yy.hiyo.highlight.parameter.b.a r0 = new com.yy.hiyo.highlight.parameter.b.a();
        View r1 = this.t;
        Intrinsics.e(r1);
        return r0.e(r1).i(R.layout.im_channel_guide_show_channel_layout).c(new com.yy.hiyo.highlight.shape.c(6.0f, 6.0f, 8.0f)).d(8.0f).b(com.yy.hiyo.highlight.parameter.a.b.a.a(com.yy.hiyo.highlight.parameter.a.f.a)).f(new com.yy.hiyo.highlight.parameter.c(w0.d(8), 0, 0, 0, 14, null)).g(new ImChannelPage$createChannelGuideParam$1(this)).a();
    }

    private final com.yy.hiyo.highlight.parameter.b j() {
        final View r0 = this.s.b();
        if (r0 != null) goto L5;
        return null;
    L5:
        return new com.yy.hiyo.highlight.parameter.b.a().e(r0).i(R.layout.im_channel_guide_show_party_layout).c(new com.yy.hiyo.highlight.shape.c(6.0f, 6.0f, 8.0f)).d(8.0f).b(com.yy.hiyo.highlight.parameter.a.g.a.a(com.yy.hiyo.highlight.parameter.a.f.a)).g(new ImChannelPage$createPartyGuideParam$1(r0)).a();
    }

    private final com.yy.hiyo.channel.base.service.j k() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.tm(this.c.cid);
    }

    private final com.yy.hiyo.im.session.base.service.a l() {
        return (com.yy.hiyo.im.session.base.service.a) this.y.getValue();
    }

    private final boolean m() {
        if (this.c.myRoleData.roleType < 5) goto L5;
        return true;
    L5:
        return false;
    }

    private final void n() {
        AppBarLayout r0 = this.g;
        if (r0 == null) goto L6;
        r0.addOnOffsetChangedListener(new i(this));
        return;
    }

    private static final void o(ImChannelPage r0, AppBarLayout r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        YYView r3 = r0.i;
        if (r3 == null) goto L7;
        r3.setAlpha((0 - r2) / 150);
        return;
    }

    private final void p(com.yy.hiyo.channel.base.service.j r3) {
        YYPlaceHolderView r0 = this.q;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.f());
    L7:
        if (com.yy.appbase.extension.a.b(r1, true) == false) goto L9;
        return;
    L9:
        ChannelActivityEntranceLayout r2 = new ChannelActivityEntranceLayout(this.a, r3);
        YYPlaceHolderView r4 = this.q;
        if (r4 == null) goto L13;
        r4.c(r2);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void q() {
        if (A(this.c.channelAvatar) == false) goto L17;
        String r0 = this.c.name;
        Intrinsics.checkNotNullExpressionValue(r0, "channelItem.name");
        if (r0.length() <= 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == false) goto L17;
        com.yy.base.imageloader.g.P(this.h, this.b.getRandomIcon());
        YYTextView r2 = this.m;
        if (r2 == null) goto L13;
        r2.setVisibility(0);
    L13:
        YYTextView r3 = this.m;
        if (r3 == null) goto L21;
        r3.setText(this.c.name);
    L21:
        Drawable r4 = x0.e(R.drawable.icon_im_channel_member_count);
        r4.setBounds(0, 0, w0.d(12.0f), w0.d(12.0f));
        if (e0.i() == false) goto L26;
        YYTextView r5 = this.k;
        if (r5 == null) goto L30;
        r5.setCompoundDrawables(null, null, r4, null);
        return;
    L30:
        return;
    L26:
        YYTextView r6 = this.k;
        if (r6 == null) goto L32;
        r6.setCompoundDrawables(r4, null, null, null);
        return;
    L32:
        return;
    L7:
        r1 = false;
    L17:
        com.yy.base.imageloader.g.Q(this.h, this.c.channelAvatar + x1.r());
        YYTextView r7 = this.m;
        if (r7 == null) goto L21;
        r7.setVisibility(8);
        goto L21
    }

    private final void r(View r4) {
        this.g = (AppBarLayout) r4.findViewById(R.id.appbarLayout);
        this.h = (RecycleImageView) r4.findViewById(R.id.channelBg);
        this.i = (YYView) r4.findViewById(R.id.shadowView);
        this.j = (YYTextView) r4.findViewById(R.id.channelNameTv);
        this.k = (YYTextView) r4.findViewById(R.id.channelMemberCountTv);
        this.l = (YYImageView) r4.findViewById(R.id.familyIcon);
        this.m = (YYTextView) r4.findViewById(R.id.nullBgTv);
        this.n = (YYTextView) r4.findViewById(R.id.inviteTv);
        this.o = (YYImageView) r4.findViewById(R.id.inviteIv);
        this.p = (YYImageView) r4.findViewById(R.id.shareIv);
        f r0 = this.u;
        View r1 = r4.findViewById(R.id.channelInfoComponentPlaceholder);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.c…InfoComponentPlaceholder)");
        this.t = r0.a((ViewStub) r1);
        com.yy.hiyo.im.session.base.view.a r2 = this.s;
        View r3 = r4.findViewById(R.id.channelPartyListPlaceholder);
        Intrinsics.checkNotNullExpressionValue(r3, "view.findViewById(R.id.c…nnelPartyListPlaceholder)");
        r2.a((ViewStub) r3);
        this.q = (YYPlaceHolderView) r4.findViewById(R.id.holder_channel_activity);
        this.r = (YYPlaceHolderView) r4.findViewById(R.id.holder_channel_zone);
    }

    private final void s(com.yy.hiyo.channel.base.service.j r3) {
        YYPlaceHolderView r0 = this.r;
        if (r0 == null) goto L5;
        Boolean r1 = Boolean.valueOf(r0.f());
    L7:
        if (com.yy.appbase.extension.a.b(r1, true) == false) goto L9;
        return;
    L9:
        ChannelZoneLayout r2 = new ChannelZoneLayout(this.a, r3);
        YYPlaceHolderView r4 = this.r;
        if (r4 == null) goto L13;
        r4.c(r2);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void t() {
        YYTextView r0 = this.n;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new g(this));
    L5:
        YYImageView r1 = this.p;
        if (r1 == null) goto L9;
        r1.setOnClickListener(new h(this));
        return;
    }

    private static final void u(ImChannelPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.D();
    }

    private static final void v(ImChannelPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.D();
    }

    private final void w() {
        Context r0 = this.a;
        if ((r0 instanceof Activity) == false) goto L6;
        this.v = com.yy.hiyo.highlight.a.C1941a.c(com.yy.hiyo.highlight.a.b, (Activity) r0, false, 2, null);
        return;
    }

    private final void x() {
        YYTextView r0 = this.n;
        int r1 = 0;
        if (r0 != null) goto L6;
    L10:
        YYImageView r2 = this.o;
        if (r2 != null) goto L14;
    L18:
        YYImageView r3 = this.p;
        if (r3 != null) goto L22;
        return;
    L22:
        if (m() == false) goto L24;
        r1 = 8;
    L24:
        r3.setVisibility(r1);
        return;
    L14:
        if (m() == false) goto L16;
        int r4 = 0;
    L17:
        r2.setVisibility(r4);
        goto L18
    L16:
        r4 = 8;
        goto L17
    L6:
        if (m() == false) goto L8;
        int r5 = 0;
    L9:
        r0.setVisibility(r5);
        goto L10
    L8:
        r5 = 8;
        goto L9
    }

    private final void y() {
        YYView r0 = this.i;
        if (r0 == null) goto L7;
        r0.setAlpha(0.0f);
        return;
    }

    private final void z() {
        YYTextView r0 = this.k;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.H(r0);
        return;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void H8(int r1) {
        com.yy.hiyo.im.session.base.interfaces.g.a.a(this, r1);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void Q5(boolean r4) {
        boolean r0 = false;
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onHide", new Object[0]);
        this.x = false;
        this.b.setEnterChannelMark(false);
        this.f.E0(Lifecycle.Event.ON_PAUSE);
        this.z.a();
        com.yy.hiyo.highlight.a r5 = this.v;
        if (r5 == null) goto L5;
        r5.a();
    L5:
        this.w.clear();
        this.u.onHide();
        this.s.onHide();
        String r6 = this.c.cid;
        com.yy.hiyo.im.session.base.data.a r1 = l().a().getEnterChannelTabParam();
        if (r1 == null) goto L8;
        String r2 = r1.b();
    L10:
        if (Intrinsics.c(r6, r2) == true) goto L17;
        com.yy.hiyo.im.session.base.data.a r7 = l().a().getEnterChannelTabParam();
        if (r7 != null) goto L14;
    L16:
        if (r0 == true) goto L17;
        return;
    L14:
        if (r7.e() != true) goto L16;
        r0 = true;
    L17:
        l().a().setEnterChannelTabParam(null);
        return;
    L8:
        r2 = null;
        goto L10
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    @NotNull
    public View getView() {
        if (this.d != null) goto L5;
        View r0 = View.inflate(this.a, R.layout.im_channel_page, null);
        this.d = r0;
        Intrinsics.e(r0);
        r(r0);
        y();
        n();
        w();
        x();
        t();
        z();
        q();
    L5:
        View r1 = this.d;
        Intrinsics.e(r1);
        return r1;
    }

    @KvoMethodAnnotation(name = "kvo_party_response_result", sourceClass = PartyResResultBean.class)
    public final void notifyPartyListResult(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        com.yy.base.event.kvo.e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.source()");
        PartyResResultBean r4 = (PartyResResultBean) r3;
        if (r4.getResult() == false) goto L13;
        if (this.x == false) goto L13;
        if (this.b.getEnterChannelMark() == true) goto L13;
        g();
    L13:
        if (r4.getResult() == true) goto L15;
        return;
    L15:
        if (this.x == false) goto L19;
        B();
        return;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void onDestroy() {
        this.f.E0(Lifecycle.Event.ON_DESTROY);
        this.w.clear();
    }

    @KvoMethodAnnotation(name = "kvo_my_role_map", sourceClass = ChatPageModuleData.class)
    public final void onMyRoleChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        com.yy.base.event.kvo.map.s r4 = (com.yy.base.event.kvo.map.s) r3.o();
        if (r4 != null) goto L5;
        return;
    L5:
        String r0 = this.c.cid;
        if (r0 != null) goto L8;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == false) goto L14;
        return;
    L14:
        Integer r5 = (Integer) r4.get(r0);
        if (r5 != null) goto L18;
        return;
    L18:
        if (r5.intValue() < 5) goto L24;
        com.yy.hiyo.channel.base.service.j r6 = k();
        if (r6 != null) goto L22;
        return;
    L22:
        p(r6);
        s(r6);
        return;
    L24:
        return;
    L8:
        if (kotlin.text.h.C(r0) == true) goto L11;
        r1 = false;
        goto L12
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void y1(boolean r3) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onShow", new Object[0]);
        this.x = true;
        this.f.E0(Lifecycle.Event.ON_RESUME);
        this.z.d(l().a());
        PartyResResultBean r4 = l().Pd(this.b.getChannelItem().cid);
        this.z.d(r4);
        F();
        this.u.onShow();
        this.s.onShow();
        E();
    }
}
