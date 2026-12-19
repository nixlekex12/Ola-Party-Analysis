package com.yy.hiyo.channel.subpage.module.channeltoplayer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.e;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.certification.CertificationItem;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerContext;
import com.yy.hiyo.channel.component.channellist.d;
import com.yy.hiyo.channel.component.channellist.g;
import com.yy.hiyo.channel.component.invite.online.data.h;
import com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.general.party.main.PartyModel;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DrawerChannelOnlineUserLayer extends YYFrameLayout implements y.b {

    @Nullable
    private final ChannelDrawerContext a;

    @Nullable
    private final g b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @NotNull
    private final j k;
    private long l;

    @NotNull
    private final c m;

    public static final class a implements e<h> {
        final /* synthetic */ DrawerChannelOnlineUserLayer a;

        a(DrawerChannelOnlineUserLayer r1) {
            this.a = r1;
        }

        public void a(@Nullable h r2) {
            if (this.a.getDrawerContext().isDestroy() == false) goto L5;
            return;
        L5:
            OnlineView r0 = DrawerChannelOnlineUserLayer.mc(this.a);
            if (r0 == null) goto L9;
            r0.y3(r2);
            return;
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(h r1) {
            a(r1);
        }
    }

    public static final class b extends com.yy.appbase.callback.a<CertificationItem> {
        final /* synthetic */ DrawerChannelOnlineUserLayer a;

        b(DrawerChannelOnlineUserLayer r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((CertificationItem) r1, r2);
        }

        public void a(@NotNull CertificationItem r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            RecycleImageView r4 = DrawerChannelOnlineUserLayer.pc(this.a);
            Intrinsics.checkNotNullExpressionValue(r4, "mTagView");
            k.Y(r4);
            com.yy.base.imageloader.g.C(DrawerChannelOnlineUserLayer.pc(this.a), r2.getPrefixIcon(), 22, 22);
        }
    }

    public static final class c implements OnlineView.b {
        final /* synthetic */ DrawerChannelOnlineUserLayer a;

        c(DrawerChannelOnlineUserLayer r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView.b
        public void a() {
            ChannelDrawerContext r0 = this.a.getDrawerContext();
            if (r0 == null) goto L9;
            com.yy.hiyo.mvp.base.h r1 = r0.k();
            if (r1 == null) goto L9;
            TopPresenter r2 = (TopPresenter) r1.getPresenter(TopPresenter.class);
            if (r2 == null) goto L9;
            r2.rg();
        L9:
            d r3 = d.a;
            ChannelDrawerContext r4 = this.a.getDrawerContext();
            if (r4 == null) goto L12;
            String r5 = r4.h();
        L13:
            r3.f(r5);
            return;
        L12:
            r5 = null;
            goto L13
        }

        @Override // com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView.b
        public void b() {
            ChannelDrawerContext r0 = this.a.getDrawerContext();
            if (r0 == null) goto L9;
            com.yy.hiyo.mvp.base.h r1 = r0.k();
            if (r1 == null) goto L9;
            TopPresenter r2 = (TopPresenter) r1.getPresenter(TopPresenter.class);
            if (r2 == null) goto L9;
            r2.Tf();
        L9:
            d r3 = d.a;
            ChannelDrawerContext r4 = this.a.getDrawerContext();
            if (r4 == null) goto L12;
            String r5 = r4.h();
        L13:
            r3.e(r5);
            return;
        L12:
            r5 = null;
            goto L13
        }

        @Override // com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.OnlineView.b
        public void c(long r4) {
            ChannelDrawerContext r0 = this.a.getDrawerContext();
            if (r0 == null) goto L10;
            com.yy.hiyo.mvp.base.h r1 = r0.k();
            if (r1 == null) goto L11;
            ProfileCardPresenter r2 = (ProfileCardPresenter) r1.getPresenter(ProfileCardPresenter.class);
            if (r2 == null) goto L12;
            r2.Bf(r4, true, OpenProfileFrom.FROM_PARTY_ONLINE);
            return;
        L12:
            return;
        L11:
            return;
        }
    }

    public DrawerChannelOnlineUserLayer(@Nullable ChannelDrawerContext r3, @Nullable g r4, @Nullable AttributeSet r5, int r6) {
        if (r3 == null) goto L4;
        Context r0 = r3.getContext();
    L5:
        super(r0, r5, r6);
        this.a = r3;
        this.b = r4;
        this.c = kotlin.k.b(new DrawerChannelOnlineUserLayer$mOnlineView$2(this));
        this.d = kotlin.k.b(new DrawerChannelOnlineUserLayer$mChannelAvatar$2(this));
        this.f = kotlin.k.b(new DrawerChannelOnlineUserLayer$mChannelName$2(this));
        this.g = kotlin.k.b(new DrawerChannelOnlineUserLayer$mSettingEntrance$2(this));
        this.h = kotlin.k.b(new DrawerChannelOnlineUserLayer$mStatusBarSpace$2(this));
        this.i = kotlin.k.b(new DrawerChannelOnlineUserLayer$mTopLayer$2(this));
        this.j = kotlin.k.b(new DrawerChannelOnlineUserLayer$mMaskingView$2(this));
        this.k = kotlin.k.b(new DrawerChannelOnlineUserLayer$mTagView$2(this));
        this.m = new c(this);
        View.inflate(getContext(), R.layout.layout_drawer_channel_top_layer, this);
        final int r7 = StatusBarManager.INSTANCE.getStatusBarHeight(getContext());
        getMStatusBarSpace().getLayoutParams().height = r7;
        ViewGroup.LayoutParams r8 = getMTopLayer().getLayoutParams();
        float r9 = (float) 130.0d;
        r8.height = w0.d(r9) + r7;
        ViewGroup.LayoutParams r10 = getMMaskingView().getLayoutParams();
        r10.height = w0.d(r9) + r7;
        getMSettingEntrance().setOnClickListener(new com.yy.hiyo.channel.subpage.module.channeltoplayer.a(this));
        if (r3 == null) goto L16;
        com.yy.hiyo.channel.base.service.j r11 = r3.g();
        if (r11 == null) goto L16;
        y r12 = r11.x();
        if (r12 == null) goto L16;
        ChannelDetailInfo r13 = r12.a1();
        if (r13 == null) goto L16;
        ChannelInfo r14 = r13.baseInfo;
        if (r14 == null) goto L16;
        getMChannelName().setText(r14.name);
        com.yy.base.imageloader.g.C(getMChannelAvatar(), r14.avatar, 315, (w0.d(r9) + r7) / 2);
    L16:
        getMTopLayer().post(new com.yy.hiyo.channel.subpage.module.channeltoplayer.b(this, r7));
        xc();
        wc();
        return;
    L4:
        r0 = null;
        goto L5
    }

    public /* synthetic */ DrawerChannelOnlineUserLayer(ChannelDrawerContext r1, g r2, AttributeSet r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = 0;
    L8:
        this(r1, r2, r3, r4);
    }

    public static /* synthetic */ void gc(DrawerChannelOnlineUserLayer r0, int r1) {
        lc(r0, r1);
    }

    private final RecycleImageView getMChannelAvatar() {
        return (RecycleImageView) this.d.getValue();
    }

    private final TextView getMChannelName() {
        return (TextView) this.f.getValue();
    }

    private final View getMMaskingView() {
        return (View) this.j.getValue();
    }

    private final OnlineView getMOnlineView() {
        return (OnlineView) this.c.getValue();
    }

    private final View getMSettingEntrance() {
        return (View) this.g.getValue();
    }

    private final Space getMStatusBarSpace() {
        return (Space) this.h.getValue();
    }

    private final RecycleImageView getMTagView() {
        return (RecycleImageView) this.k.getValue();
    }

    private final View getMTopLayer() {
        return (View) this.i.getValue();
    }

    public static /* synthetic */ void hc(DrawerChannelOnlineUserLayer r0, View r1) {
        jc(r0, r1);
    }

    private static final void jc(DrawerChannelOnlineUserLayer r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ChannelDrawerContext r3 = r1.a;
        if (r3 == null) goto L9;
        com.yy.hiyo.mvp.base.h r4 = r3.k();
        if (r4 == null) goto L9;
        TopPresenter r5 = (TopPresenter) r4.getPresenter(TopPresenter.class);
        if (r5 == null) goto L9;
        r5.ag();
    L9:
        d r6 = d.a;
        ChannelDrawerContext r7 = r1.a;
        if (r7 == null) goto L12;
        String r8 = r7.h();
    L13:
        r6.g(r8);
        return;
    L12:
        r8 = null;
        goto L13
    }

    private static final void lc(DrawerChannelOnlineUserLayer r7, int r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        ChannelDrawerContext r0 = r7.a;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        return;
    L10:
        ViewGroup.LayoutParams r2 = r7.getMTopLayer().getLayoutParams();
        r2.height = (int) ((((double) r7.getMTopLayer().getMeasuredWidth()) * (CommonExtensionsKt.q(Integer.valueOf(r8)).doubleValue() + 130.0d)) / 315.0d);
        ViewGroup.LayoutParams r9 = r7.getMMaskingView().getLayoutParams();
        r9.height = r7.getMTopLayer().getLayoutParams().height;
        return;
    L5:
        if (r0.isDestroy() != true) goto L7;
        goto L7
    }

    public static final /* synthetic */ OnlineView mc(DrawerChannelOnlineUserLayer r0) {
        return r0.getMOnlineView();
    }

    public static final /* synthetic */ RecycleImageView pc(DrawerChannelOnlineUserLayer r0) {
        return r0.getMTagView();
    }

    private final void qc(boolean r3) {
        ChannelDrawerContext r4 = this.a;
        if (r4 == null) goto L8;
        com.yy.hiyo.channel.base.service.j r5 = r4.g();
        if (r5 == null) goto L9;
        PartyModel.a.b(r5, new a(this));
        return;
    L9:
        return;
    }

    static /* synthetic */ void uc(DrawerChannelOnlineUserLayer r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.qc(r1);
    }

    private final void wc() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L24;
        l r1 = (l) r0.U(l.class);
        if (r1 == null) goto L25;
        ChannelDrawerContext r2 = this.a;
        if (r2 == null) goto L17;
        com.yy.hiyo.channel.base.service.j r3 = r2.g();
        if (r3 == null) goto L17;
        y r4 = r3.x();
        if (r4 == null) goto L17;
        ChannelDetailInfo r5 = r4.a1();
        if (r5 == null) goto L17;
        ChannelInfo r6 = r5.baseInfo;
        if (r6 == null) goto L17;
        String r7 = r6.getParentId();
    L18:
        com.yy.hiyo.channel.base.service.j r8 = r1.tm(r7);
        if (r8 == null) goto L26;
        com.yy.hiyo.channel.base.service.certification.a r9 = r8.m3();
        if (r9 == null) goto L27;
        r9.R2(new b(this));
        return;
    L27:
        return;
    L26:
        return;
    L17:
        r7 = null;
        goto L18
    L25:
        return;
    }

    private final void xc() {
        getMOnlineView().setPresenter(this.m);
        ChannelDrawerContext r0 = this.a;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r1 = r0.g();
        if (r1 == null) goto L9;
        y r2 = r1.x();
        if (r2 == null) goto L9;
        r2.c5(this);
    L9:
        uc(this, false, 1, null);
    }

    public final void Ac() {
        ChannelDrawerContext r0 = this.a;
        if (r0 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r1 = r0.g();
        if (r1 == null) goto L11;
        y r2 = r1.x();
        if (r2 == null) goto L12;
        r2.U3(this);
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void Bc() {
        uc(this, false, 1, null);
        ChannelDrawerContext r0 = this.a;
        if (r0 == null) goto L9;
        com.yy.hiyo.channel.base.service.j r1 = r0.g();
        if (r1 == null) goto L9;
        y r2 = r1.x();
        if (r2 == null) goto L9;
        r2.U3(this);
    L9:
        ChannelDrawerContext r3 = this.a;
        if (r3 == null) goto L17;
        com.yy.hiyo.channel.base.service.j r4 = r3.g();
        if (r4 == null) goto L18;
        y r5 = r4.x();
        if (r5 == null) goto L19;
        r5.c5(this);
        return;
    L19:
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public void Hc(@Nullable String r3, long r4) {
        if (r4 == this.l) goto L6;
        this.l = r4;
        uc(this, false, 1, null);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void aa(String r1, String r2) {
        z.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void e4(String r1, List r2) {
        z.c(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void g5(String r1, ChannelDetailInfo r2) {
        z.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void g9(String r1, p r2, List r3, List r4, ThemeItemBean r5) {
        z.e(this, r1, r2, r3, r4, r5);
    }

    @Nullable
    public final ChannelDrawerContext getDrawerContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Ac();
    }
}
