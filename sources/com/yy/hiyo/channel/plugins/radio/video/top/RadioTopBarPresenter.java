package com.yy.hiyo.channel.plugins.radio.video.top;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.dialog.k0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.contributionnew.NewContributionPresenter;
import com.yy.hiyo.channel.component.topbar.TopView;
import com.yy.hiyo.channel.component.topbar.VoiceRoomTopPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioPresenter;
import com.yy.hiyo.channel.plugins.radio.bottom.RadioBottomPresenterV2;
import com.yy.hiyo.channel.plugins.radio.star.l;
import com.yy.hiyo.channel.plugins.radio.video.live.CatonType;
import com.yy.hiyo.channel.plugins.radio.video.top.bar.RadioVideoTopView;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.callback.n;
import ikxd.through.KxdThrough;
import ikxd.through.WebMessageNotify;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.anchorlevel.ViewerInfo;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class RadioTopBarPresenter extends VoiceRoomTopPresenter {

    @NotNull
    private static final a I = null;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> A;

    @NotNull
    private final kotlin.j B;
    private long C;

    @Nullable
    private com.yy.appbase.push.pushhiido.a<Boolean> D;

    @NotNull
    private final kotlin.j E;

    @Nullable
    private List<ViewerInfo> F;

    @NotNull
    private Runnable G;
    private Runnable H;
    private boolean z;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        I = new a(null);
    }

    public RadioTopBarPresenter() {
        this.A = new com.yy.appbase.safelivedata.a();
        this.B = k.b(RadioTopBarPresenter$starNotify$2.INSTANCE);
        this.E = k.b(new RadioTopBarPresenter$avatarClickListener$2(this));
        this.G = new c(this);
        this.H = n.f(this, new d(this));
    }

    public static /* synthetic */ void Ag(RadioTopBarPresenter r0) {
        Ng(r0);
    }

    public static /* synthetic */ void Bg(RadioTopBarPresenter r0, KxdThrough r1) {
        Sg(r0, r1);
    }

    public static final /* synthetic */ void Cg(RadioTopBarPresenter r0, long r1) {
        r0.C = r1;
    }

    private final void Fg(int r2, boolean r3) {
        ((RadioNoticePresenter) getPresenter(RadioNoticePresenter.class)).Gf(r3);
        ((NewContributionPresenter) getPresenter(NewContributionPresenter.class)).jf(r3);
        ((RadioTLCornerActPresenter) getPresenter(RadioTLCornerActPresenter.class)).Hf(r3);
        if ((getPresenter(BottomPresenter.class) instanceof RadioBottomPresenterV2) == false) goto L6;
        BasePresenter r4 = getPresenter(BottomPresenter.class);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.bottom.RadioBottomPresenterV2");
        ((RadioBottomPresenterV2) r4).zj(r3);
        return;
    }

    private final void Gg() {
        boolean r0 = getChannel().R2().yf().isVideoMode();
        m.l("RadioTopBarPresenter", "changeTopBarMode isVideoMode:" + r0, new Object[0]);
        if (r0 == true) goto L5;
    L11:
        if (r0 == false) goto L13;
        return;
    L13:
        if (this.z == true) goto L15;
        return;
    L15:
        if ((yf() instanceof TopView) == false) goto L17;
        return;
    L17:
        if (yf() == null) goto L25;
        Object r1 = yf();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.View");
        View r2 = (View) r1;
        ViewParent r3 = r2.getParent();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");
        Wg(r2, (ViewGroup) r3);
        return;
    L25:
        return;
    L5:
        if (this.z == true) goto L11;
        if ((yf() instanceof RadioVideoTopView) == true) goto L11;
        if (yf() == null) goto L20;
        Object r4 = yf();
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.View");
        View r5 = (View) r4;
        ViewParent r6 = r5.getParent();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");
        Wg(r5, (ViewGroup) r6);
        ((RadioPresenter) getPresenter(RadioPresenter.class)).dg(1);
        return;
    }

    private final void Hg() {
        List<ViewerInfo> r0 = this.F;
        if (r0 == null) goto L12;
        com.yy.hiyo.channel.component.topbar.g r1 = yf();
        if ((r1 instanceof RadioVideoTopView) == false) goto L7;
        RadioVideoTopView r2 = (RadioVideoTopView) r1;
    L8:
        if (r2 == null) goto L10;
        r2.x0(r0);
    L10:
        this.F = null;
        return;
    L7:
        r2 = null;
        goto L8
    }

    private final RadioTopBarPresenter$avatarClickListener$2.a Jg() {
        return (RadioTopBarPresenter$avatarClickListener$2.a) this.E.getValue();
    }

    private final l Mg() {
        return (l) this.B.getValue();
    }

    private static final void Ng(RadioTopBarPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Og();
    }

    private static final void Pg(RadioTopBarPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Qg();
    }

    private final void Rg() {
        if (ChannelDefine.n(getChannel().R2().yf().mode) == true) goto L5;
        return;
    L5:
        if ((yf() instanceof TopView) == false) goto L9;
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.topbar.TopView");
        ((TopView) r0).hideBackBtn();
        return;
    }

    private static final void Sg(RadioTopBarPresenter r8, KxdThrough r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        StringBuilder r0 = new StringBuilder();
        WebMessageNotify r1 = r9.web_message_notify;
        Long r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.name;
    L6:
        r0.append(r3);
        r0.append(", ");
        WebMessageNotify r4 = r9.web_message_notify;
        if (r4 == null) goto L11;
        ByteString r5 = r4.data;
        if (r5 == null) goto L11;
        String r6 = r5.utf8();
    L12:
        r0.append(r6);
        m.l("RadioTopBarPresenter", r0.toString(), new Object[0]);
        WebMessageNotify r7 = r9.web_message_notify;
        if (r7 == null) goto L15;
        String r10 = r7.name;
    L17:
        if (Intrinsics.c(r10, "kUriAnchorInfoChange") == false) goto L26;
        WebMessageNotify r11 = r9.web_message_notify;
        if (r11 == null) goto L49;
        ByteString r12 = r11.data;
        if (r12 == null) goto L50;
        m.l("RadioTopBarPresenter", "kUriAnchorInfoChange " + r12.utf8(), new Object[0]);     // Catch: Exception -> L24
        r8.Lg().q(com.yy.base.utils.json.a.f(r12.utf8()).optString("nick_icon_url", ""));     // Catch: Exception -> L24
        return;
    L24:
        e = move-exception;
        m.c("RadioTopBarPresenter", "kUriAnchorInfoChange", e, new Object[0]);
        return;
    L50:
        return;
    L49:
        return;
    L26:
        WebMessageNotify r13 = r9.web_message_notify;
        if (r13 == null) goto L29;
        String r14 = r13.name;
    L31:
        if (Intrinsics.c(r14, "kUriStarryInfoChange") == false) goto L52;
        JSONObject r15 = com.yy.base.utils.json.a.f(r9.web_message_notify.data.utf8()).optJSONObject("starry_info");     // Catch: Exception -> L42
        if (r15 == null) goto L35;
        r2 = Long.valueOf(CommonExtensionsKt.p(Long.valueOf(r15.optLong("level"))));     // Catch: Exception -> L42
    L35:
        m.l("RadioTopBarPresenter", "kUriStarryInfoChange " + r8.C + ", " + r2, new Object[0]);     // Catch: Exception -> L42
        long r16 = r8.C;     // Catch: Exception -> L42
        if (r2 != null) goto L39;
    L40:
        r8.C = CommonExtensionsKt.p(r2);     // Catch: Exception -> L42
        r8.Xg();     // Catch: Exception -> L42
        return;
    L39:
        if (r2.longValue() != r16) goto L40;
        return;
    L42:
        e = move-exception;
        m.e("RadioTopBarPresenter", e);
        return;
    L52:
        return;
    L29:
        r14 = null;
        goto L31
    L15:
        r10 = null;
    L11:
        r6 = null;
        goto L12
    L5:
        r3 = null;
        goto L6
    }

    private final void Wg(View r5, ViewGroup r6) {
        kg(Cf());
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        Intrinsics.e(r0);
        r0.setPresenter(this);
        com.yy.hiyo.channel.component.topbar.g r1 = yf();
        Intrinsics.e(r1);
        r1.setOnViewClickListener(xf());
        Object r2 = yf();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.View");
        View r3 = (View) r2;
        r3.setId(r5.getId());
        int r4 = r6.indexOfChild(r5);
        r6.removeViewInLayout(r5);
        if (r3.getParent() != null) goto L5;
    L13:
        ViewGroup.LayoutParams r7 = r5.getLayoutParams();
        if (r7 == null) goto L16;
        r6.addView(r3, r4, r7);
    L17:
        initView();
        Rg();
        Hg();
        return;
    L16:
        r6.addView(r3, r4);
        goto L17
    L5:
        if ((r3.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r8 = r3.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r8, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r8).removeView(r3);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    private final void Xg() {
        m.l("RadioTopBarPresenter", "requestStarInfo", new Object[0]);
        new e().a(e(), getChannel().getOwnerUid(), new RadioTopBarPresenter$requestStarInfo$1(this));
    }

    private final void Zg(String r3, String r4) {
        k0 r0 = new k0(r4, null);
        r0.g(r3);
        r0.e(x0.k(R.string.dialog_audience_closeed_btn));
        r0.f(false);
        com.yy.framework.core.ui.dialog.frame.h r5 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager();
        if (r5 == null) goto L6;
        r5.x(r0);
        return;
    }

    public static /* synthetic */ void zg(RadioTopBarPresenter r0) {
        Pg(r0);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    @NotNull
    protected com.yy.hiyo.channel.component.topbar.g Cf() {
        m.l("RadioTopBarPresenter", "getTopView isVideoMode:" + getChannel().R2().yf().isVideoMode(), new Object[0]);
        if (getChannel().R2().yf().isVideoMode() == false) goto L5;
        this.z = true;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        return new RadioVideoTopView(r1, Jg());
    L5:
        this.z = false;
        return super.Cf();
    }

    public void Dg(int r3, @NotNull List<ViewerInfo> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L5;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L6:
        if (r1 == null) goto L9;
        r1.d0(r3, r4);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void Eg(@NotNull com.yy.appbase.push.pushhiido.a<Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "lockChangeListener");
        this.D = r2;
        r2.onSuccess(Boolean.valueOf(Ze().baseInfo.isLock()));
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L9;
        int r4 = ((RadioPresenter) getPresenter(RadioPresenter.class)).Df();
        Fg(r4, com.yy.hiyo.channel.plugins.radio.i.a.a(getChannel()));
        if (r4 != (-1)) goto L7;
        return;
    L7:
        Gg();
        return;
    }

    public final void Ig() {
        Ef();
    }

    @Nullable
    public View Kg() {
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L5;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L6:
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.getSeatView();
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<String> Lg() {
        return this.A;
    }

    public final void Og() {
        u.Z(this.H);
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L5;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L6:
        if (r1 == null) goto L11;
        ViewGroup r2 = RadioVideoTopView.j0(r1, null, 1, null);
        if (r2 == null) goto L12;
        r2.setVisibility(8);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void Qg() {
        u.Z(this.G);
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L5;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L6:
        if (r1 == null) goto L11;
        ViewGroup r2 = r1.getHdTopTipView();
        if (r2 == null) goto L12;
        r2.setVisibility(8);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public void Tg() {
        super.Hf("");
    }

    public void Ug() {
        super.Lf();
    }

    public void Vg(@NotNull List<ViewerInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L5;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L6:
        if (r1 == null) goto L9;
        r1.r0(r3);
        return;
    L9:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void Yg(@NotNull CatonType r3) {
        Intrinsics.checkNotNullParameter(r3, "catonType");
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L5;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L6:
        if (r1 == null) goto L11;
        ViewGroup r4 = r1.i0(r3);
        if (r4 == null) goto L12;
        r4.setVisibility(0);
        u.Z(this.H);
        u.X(this.H, 10000);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void ah() {
        String r0 = x0.k(R.string.dialog_title_audience_blurred);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.dialog_title_audience_blurred)");
        String r1 = x0.k(R.string.dialog_content_audience_blurred);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.dialo…content_audience_blurred)");
        Zg(r0, r1);
    }

    public final void bh() {
        String r0 = x0.k(R.string.dialog_title_audience_caton);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.dialog_title_audience_caton)");
        String r1 = x0.k(R.string.dialog_content_audience_caton);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.dialog_content_audience_caton)");
        Zg(r0, r1);
    }

    public final void ch() {
        if (com.yy.hiyo.channel.cbase.module.common.a.a.a() == true) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L8;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L9:
        if (r1 == null) goto L14;
        ViewGroup r2 = r1.getHdTopTipView();
        if (r2 == null) goto L15;
        r2.setVisibility(0);
        u.Z(this.G);
        u.X(this.G, 10000);
        return;
    L15:
        return;
    L14:
        return;
    L8:
        r1 = null;
        goto L9
    }

    public final void dh() {
        int r0 = com.yy.hiyo.channel.cbase.module.common.a.a.h();
        z.i().l(y.b(v2.b, Integer.valueOf(r0)));
        com.yy.hiyo.channel.cbase.channelhiido.f.a.a0(r0);
        SharedPreferences.Editor r1 = com.yy.hiyo.voice.base.channelvoice.c.a.b().edit();
        Intrinsics.checkNotNullExpressionValue(r1, "editor");
        r1.putInt("anchor_last_quality", r0);
        r1.apply();
        ToastUtils.m(ef().getContext(), R.string.tips_radio_current_hd_tip, 0);
    }

    public void eh(@NotNull List<ViewerInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L5;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L6:
        if (r1 == null) goto L8;
        r1.x0(r3);
        return;
    L8:
        this.F = r3;
        return;
    L5:
        r1 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter
    protected void fg(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        m.l("RadioTopBarPresenter", "resetView " + getChannel().R2().yf().isVideoMode(), new Object[0]);
        if ((r4 instanceof RadioVideoTopView) == false) goto L5;
        com.yy.hiyo.channel.cbase.utils.a.a(r4.getClass());
        kg((com.yy.hiyo.channel.component.topbar.g) r4);
        com.yy.hiyo.channel.component.topbar.g r5 = yf();
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.video.top.bar.RadioVideoTopView");
        ((RadioVideoTopView) r5).setListener(Jg());
        this.z = true;
        return;
    L5:
        super.fg(r4);
        Gg();
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@NotNull String r2, @Nullable ChannelDetailInfo r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        super.g5(r2, r3);
        com.yy.appbase.push.pushhiido.a<Boolean> r4 = this.D;
        if (r4 == null) goto L11;
        if (r3 == null) goto L8;
        ChannelInfo r5 = r3.baseInfo;
        if (r5 == null) goto L8;
        boolean r6 = r5.isLock();
    L9:
        r4.onSuccess(Boolean.valueOf(r6));
        return;
    L8:
        r6 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        m.l("RadioTopBarPresenter", "onInit", new Object[0]);
        z.i().p(com.yy.hiyo.channel.cbase.module.radio.c.e, this);
        Xg();
        Mg().a(new b(this));
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        super.notify(r3);
        if (r3.a != com.yy.hiyo.channel.cbase.module.radio.c.e) goto L9;
        int r4 = ((RadioPresenter) getPresenter(RadioPresenter.class)).Df();
        Fg(r4, com.yy.hiyo.channel.plugins.radio.i.a.a(getChannel()));
        if (r4 != (-1)) goto L7;
        return;
    L7:
        Gg();
        return;
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        if (ff() == false) goto L10;
        com.yy.hiyo.channel.component.topbar.g r0 = yf();
        if ((r0 instanceof RadioVideoTopView) == false) goto L7;
        RadioVideoTopView r1 = (RadioVideoTopView) r0;
    L8:
        if (r1 == null) goto L10;
        r1.ec();
        goto L10
    L7:
        r1 = null;
    L10:
        z.i().t(com.yy.hiyo.channel.cbase.module.radio.c.e, this);
        super.onDestroy();
        Mg().k();
        Mg().f();
        this.F = null;
        kg(null);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.topbar.TopPresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        Rg();
        Hg();
    }
}
