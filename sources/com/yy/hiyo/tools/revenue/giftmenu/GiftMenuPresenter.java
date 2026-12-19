package com.yy.hiyo.tools.revenue.giftmenu;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import com.yy.hiyo.channel.gift.GiftMenuData;
import com.yy.hiyo.highlight.shape.c;
import com.yy.hiyo.mvp.base.i;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.tools.revenue.giftmenu.ui.e;
import com.yy.hiyo.tools.revenue.prop.presenter.RoomPropPresenter;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.weight.bubble.BubbleStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.interact.GuideNotify;
import net.ihago.money.api.interact.GuideNotifyUri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftMenuPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> implements com.yy.hiyo.tools.revenue.giftmenu.callback.a, j1 {

    @NotNull
    public static final a q = null;

    @NotNull
    private final j h;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private e i;

    @Nullable
    private View j;

    @Nullable
    private com.yy.hiyo.highlight.a k;
    private long l;

    @Nullable
    private u<Map<Long, FacePoint>> m;
    private boolean n;

    @Nullable
    private Runnable o;

    @NotNull
    private final f<GuideNotify> p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f<GuideNotify> {
        final /* synthetic */ GiftMenuPresenter a;

        b(GiftMenuPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull GuideNotify r2) {
            Intrinsics.checkNotNullParameter(r2, "notify");
            Integer r3 = r2.uri;
            int r0 = GuideNotifyUri.UriHoldSeatNotify.getValue();
            if (r3 != null) goto L6;
            return;
        L6:
            if (r3.intValue() != r0) goto L9;
            GiftMenuPresenter.mf(this.a, false);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.interact";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((GuideNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        q = new a(null);
    }

    public GiftMenuPresenter() {
        this.h = k.b(new GiftMenuPresenter$kvoBinder$2(this));
        this.n = true;
        this.p = new b(this);
    }

    private final void Af(final boolean r10) {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        List<Long> r0 = getChannel().T2().d6();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L6:
        boolean r3 = false;
        if (r2.hasNext() == false) goto L13;
        Object r4 = r2.next();
        if (((Number) r4).longValue() <= 0) goto L11;
        r3 = true;
    L11:
        if (r3 == false) goto L6;
        r1.add(r4);
        goto L6
    L13:
        List<RelationInfo> r5 = new ArrayList(r.w(r1, 10));
        Iterator r6 = r1.iterator();
    L15:
        if (r6.hasNext() == false) goto L18;
        r5.add(((com.yy.hiyo.relation.base.a) ((ChannelPageContext) getMvpContext()).getServiceManager().U(com.yy.hiyo.relation.base.a.class)).zE(((Number) r6.next()).longValue()));
        goto L15
    L18:
        if (r5.isEmpty() == false) goto L20;
        return;
    L20:
        ArrayList r7 = new ArrayList();
        Iterator r8 = r5.iterator();
    L22:
        if (r8.hasNext() == false) goto L27;
        Object r9 = r8.next();
        if (((RelationInfo) r9).isFriend() == false) goto L22;
        r7.add(r9);
        goto L22
    L27:
        if (r7.isEmpty() == false) goto L37;
        r7 = new ArrayList();
        Iterator r11 = r5.iterator();
    L30:
        if (r11.hasNext() == false) goto L35;
        Object r12 = r11.next();
        if (((RelationInfo) r12).isFollow() == false) goto L30;
        r7.add(r12);
        goto L30
    L35:
        if (r7.isEmpty() == false) goto L37;
        final long r13 = sf(r5);
    L38:
        com.yy.hiyo.channel.cbase.channelhiido.a r14 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r10 == false) goto L41;
        r14.f0();
    L43:
        if (this.m != null) goto L46;
        this.m = new com.yy.hiyo.tools.revenue.giftmenu.a(r13, this, r10);
        LiveData<Map<Long, FacePoint>> r15 = ((SeatLocationPresenter) getPresenter(SeatLocationPresenter.class)).e5();
        i r16 = mo770getLifeCycleOwner();
        u<Map<Long, FacePoint>> r17 = this.m;
        Intrinsics.e(r17);
        r15.j(r16, r17);
        return;
    L46:
        m.l("GiftMenuPresenter", "showLongClickGuide return isFlyGuide :" + r10, new Object[0]);
        return;
    L41:
        r14.x0();
    L37:
        r13 = sf(r7);
        goto L38
    }

    private static final void Bf(long r1, GiftMenuPresenter r3, boolean r4, Map r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        FacePoint r2 = (FacePoint) r5.get(Long.valueOf(r1));
        if (r2 == null) goto L6;
        r3.Cf(r2, r4);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Cf(final FacePoint r5, final boolean r6) {
        m.l("GiftMenuPresenter", "showHighLightView realGameX:" + ((Point) r5).x + " realGameY: " + ((Point) r5).y, new Object[0]);
        if (this.j != null) goto L5;
        this.j = new YYFrameLayout(((ChannelPageContext) getMvpContext()).getContext());
        ef().getExtLayer().addView(this.j, new FrameLayout.LayoutParams(r5.getWidth(), r5.getHeight()));
    L5:
        View r0 = this.j;
        if (r0 == null) goto L16;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
        if (r1 == null) goto L15;
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1;
        r2.width = r5.getWidth();
        r2.height = r5.getHeight();
        if (e0.i() == false) goto L12;
        int r3 = -((Point) r5).x;
    L13:
        r2.setMarginStart(r3 - (r5.getWidth() / 2));
        r2.topMargin = ((Point) r5).y - (r5.getHeight() / 2);
        r0.setLayoutParams(r2);
        goto L16
    L12:
        r3 = ((Point) r5).x;
        goto L13
    L15:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    L16:
        com.yy.base.taskexecutor.u.Z(this.o);
        Runnable r4 = new com.yy.hiyo.tools.revenue.giftmenu.b(this, r5, r6);
        this.o = r4;
        com.yy.base.taskexecutor.u.X(r4, 500);
    }

    private static final void Df(GiftMenuPresenter r1, FacePoint r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$facePoint");
        r1.Ef(r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ef(FacePoint r12, boolean r13) {
        this.n = false;
        com.yy.hiyo.highlight.a r1 = this.k;
        if (r1 == null) goto L5;
        r1.a();
    L5:
        this.n = true;
        com.yy.hiyo.highlight.a.C1941a r2 = com.yy.hiyo.highlight.a.b;
        FragmentActivity r3 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        this.k = r2.a(r3, true);
        if (e0.i() == false) goto L8;
        int r4 = -((Point) r12).x;
    L9:
        int r7 = r4;
        int r8 = ((Point) r12).y;
        if (r8 <= qf(r13)) goto L12;
        boolean r5 = true;
    L13:
        View r14 = pf(r5, r13, a1.f().m() - r7, r7, r8, r12.getWidth());
        if (r5 == false) goto L16;
        List<? extends com.yy.hiyo.highlight.parameter.a> r0 = r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.h.a, com.yy.hiyo.highlight.parameter.a.C1942a.a, com.yy.hiyo.highlight.parameter.a.f.a, com.yy.hiyo.highlight.parameter.a.c.a});
    L17:
        final YYSvgaImageView r6 = (YYSvgaImageView) r14.findViewById(R.id.fliterSvga);
        com.yy.framework.core.ui.svga.i.m(r6, "home_play_finger_guide.svga", true);
        ArrayList r9 = new ArrayList();
        com.yy.hiyo.highlight.parameter.b.a r10 = new com.yy.hiyo.highlight.parameter.b.a();
        View r11 = this.j;
        Intrinsics.e(r11);
        r9.add(r10.e(r11).h(r14).c(new c(com.yy.hiyo.highlight.util.a.b(250.0f), com.yy.hiyo.highlight.util.a.b(250.0f), 0.0f, 4, null)).b(r0).g(GiftMenuPresenter$showLongClickGuide$1.INSTANCE).a());
        if (r13 == false) goto L22;
        com.yy.hiyo.highlight.a r15 = this.k;
        if (r15 == null) goto L22;
        r15.c(com.yy.base.utils.i.e("#00000000"));
    L22:
        com.yy.hiyo.highlight.a r16 = this.k;
        if (r16 == null) goto L32;
        com.yy.hiyo.highlight.a r17 = r16.b(true);
        if (r17 == null) goto L33;
        com.yy.hiyo.highlight.a r18 = r17.e(r9);
        if (r18 == null) goto L34;
        com.yy.hiyo.highlight.a r19 = r18.f(new GiftMenuPresenter$showLongClickGuide$2(r6, this));
        if (r19 == null) goto L35;
        r19.h();
        return;
    L35:
        return;
    L34:
        return;
    L33:
        return;
    L32:
        return;
    L16:
        r0 = r.p(new com.yy.hiyo.highlight.parameter.a[]{com.yy.hiyo.highlight.parameter.a.h.a, com.yy.hiyo.highlight.parameter.a.f.a, com.yy.hiyo.highlight.parameter.a.c.a});
        goto L17
    L12:
        r5 = false;
        goto L13
    L8:
        r4 = ((Point) r12).x;
        goto L9
    }

    private final void Ff(View r9, int r10, String r11, int r12) {
        YYTextView r13 = (YYTextView) r9.findViewById(R.id.tvText);
        r13.setText(r11);
        float r14 = (r13.getPaint().measureText(r11) + r13.getPaddingStart()) + r13.getPaddingEnd();
        int r0 = com.yy.appbase.f.z;
        if (r14 <= r0) goto L6;
        r14 = r0;
    L6:
        if (r14 > 0.0f) goto L8;
        return;
    L8:
        double r1 = r10;
        double r2 = ((double) r14) * 0.5d;
        if (r1 >= r2) goto L16;
        int r3 = (int) (r2 - r1);
        Intrinsics.checkNotNullExpressionValue(r13, "tvText");
        ViewGroup.LayoutParams r4 = r13.getLayoutParams();
        if (r4 == null) goto L15;
        ConstraintLayout.LayoutParams r5 = (ConstraintLayout.LayoutParams) r4;
        r5.setMarginEnd(r3 * 2);
    L13:
        r13.setLayoutParams(r5);
    L24:
        m.l("GiftMenuPresenter", "updateLayout " + r14 + " marginX " + r10 + " pointX " + r12 + " margin " + r3, new Object[0]);
        return;
    L15:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L16:
        double r6 = r12;
        if (r6 >= r2) goto L23;
        r3 = (int) (r2 - r6);
        Intrinsics.checkNotNullExpressionValue(r13, "tvText");
        ViewGroup.LayoutParams r7 = r13.getLayoutParams();
        if (r7 == null) goto L22;
        r5 = (ConstraintLayout.LayoutParams) r7;
        r5.setMarginStart(r3 * 2);
        goto L13
    L22:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L23:
        r3 = 0;
        goto L24
    }

    public static /* synthetic */ void jf(GiftMenuPresenter r0, FacePoint r1, boolean r2) {
        Df(r0, r1, r2);
    }

    public static /* synthetic */ void kf(long r0, GiftMenuPresenter r2, boolean r3, Map r4) {
        Bf(r0, r2, r3, r4);
    }

    public static final /* synthetic */ void lf(GiftMenuPresenter r0) {
        r0.uf();
    }

    public static final /* synthetic */ void mf(GiftMenuPresenter r0, boolean r1) {
        r0.Af(r1);
    }

    private final List<PackageGiftInfo> nf(List<PackageGiftInfo> r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r10 = r9.iterator();
    L3:
        boolean r2 = false;
        if (r10.hasNext() == false) goto L13;
        Object r1 = r10.next();
        PackageGiftInfo r3 = (PackageGiftInfo) r1;
        if (r3.getCount() <= 0) goto L8;
    L9:
        r2 = true;
    L10:
        if (r2 == false) goto L3;
        r0.add(r1);
        goto L3
    L8:
        if (com.yy.hiyo.wallet.base.revenue.gift.c.o(r3.getGiftItemInfo()) <= 0) goto L10;
    L13:
        if (r0.size() > 3) goto L15;
        return r0;
    L15:
        return r0.subList(0, 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final View pf(boolean r8, boolean r9, int r10, int r11, int r12, int r13) {
        FragmentActivity r3 = ((ChannelPageContext) getMvpContext()).getContext();
        if (r9 == false) goto L23;
        if (r8 == false) goto L6;
        int r4 = R.layout.layout_avatar_quick_gift_guide;
    L7:
        View r0 = View.inflate(r3, r4, null);
        YYSvgaImageView r5 = (YYSvgaImageView) r0.findViewById(R.id.fliterSvga);
        int r6 = com.yy.appbase.f.k;
        if (r10 >= r6) goto L15;
        if (r8 == true) goto L41;
        Intrinsics.checkNotNullExpressionValue(r5, "svga");
        ViewGroup.LayoutParams r7 = r5.getLayoutParams();
        if (r7 == null) goto L14;
        ConstraintLayout.LayoutParams r14 = (ConstraintLayout.LayoutParams) r7;
        r14.setMarginEnd(w0.d(100.0f));
        r5.setLayoutParams(r14);
        r5.setRotation(100.0f);
        goto L41
    L14:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L41:
        if (r9 == false) goto L43;
        int r15 = R.string.tips_quick_send_gift_guide;
    L44:
        String r16 = x0.k(r15);
        Intrinsics.checkNotNullExpressionValue(r16, RemoteMessageConst.Notification.CONTENT);
        Ff(r0, r10, r16, r11);
        YYSvgaImageView r17 = (YYSvgaImageView) r0.findViewById(R.id.fliterSvga);
        if (r8 == false) goto L51;
        Intrinsics.checkNotNullExpressionValue(r17, "svga");
        ViewGroup.LayoutParams r18 = r17.getLayoutParams();
        if (r18 == null) goto L50;
        ConstraintLayout.LayoutParams r19 = (ConstraintLayout.LayoutParams) r18;
        ((ViewGroup.MarginLayoutParams) r19).topMargin = r13 / 2;
        r17.setLayoutParams(r19);
        goto L51
    L50:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L51:
        return r0;
    L43:
        r15 = R.string.tips_long_click_send_gift_guide;
        goto L44
    L15:
        if (r11 >= r6) goto L41;
        if (r8 == true) goto L41;
        Intrinsics.checkNotNullExpressionValue(r5, "svga");
        ViewGroup.LayoutParams r20 = r5.getLayoutParams();
        if (r20 == null) goto L22;
        ConstraintLayout.LayoutParams r21 = (ConstraintLayout.LayoutParams) r20;
        r21.setMarginStart(w0.d(100.0f));
        r5.setLayoutParams(r21);
        float r22 = -40.0f;
    L20:
        r5.setRotation(r22);
        goto L41
    L22:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L6:
        r4 = R.layout.layout_avatar_quick_gift_down_guide;
        goto L7
    L23:
        if (r8 == false) goto L25;
        int r23 = R.layout.layout_avatar_long_click_guide;
    L26:
        r0 = View.inflate(r3, r23, null);
        r5 = (YYSvgaImageView) r0.findViewById(R.id.fliterSvga);
        int r24 = com.yy.appbase.f.k;
        if (r10 >= r24) goto L34;
        if (r8 == true) goto L41;
        Intrinsics.checkNotNullExpressionValue(r5, "svga");
        ViewGroup.LayoutParams r25 = r5.getLayoutParams();
        if (r25 == null) goto L33;
        ConstraintLayout.LayoutParams r26 = (ConstraintLayout.LayoutParams) r25;
        r26.s = -1;
        r26.q = 0;
        r26.setMarginStart(com.yy.appbase.f.d);
        r5.setLayoutParams(r26);
        r22 = 90.0f;
        goto L20
    L33:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L34:
        if (r11 >= r24) goto L41;
        if (r8 == true) goto L41;
        Intrinsics.checkNotNullExpressionValue(r5, "svga");
        ViewGroup.LayoutParams r27 = r5.getLayoutParams();
        if (r27 == null) goto L40;
        ConstraintLayout.LayoutParams r28 = (ConstraintLayout.LayoutParams) r27;
        r28.s = 0;
        r28.setMarginEnd(com.yy.appbase.f.d);
        r5.setLayoutParams(r28);
        goto L41
    L40:
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    L25:
        r23 = R.layout.layout_avatar_long_click_down_guide;
        goto L26
    }

    private final int qf(boolean r1) {
        return com.yy.appbase.f.k * 2;
    }

    private final com.yy.base.event.kvo.helper.a rf() {
        return (com.yy.base.event.kvo.helper.a) this.h.getValue();
    }

    private final long sf(List<RelationInfo> r5) {
        return r5.get((int) (Math.random() * ((double) r5.size()))).getUid();
    }

    private final void uf() {
        if (this.n == false) goto L12;
        u<Map<Long, FacePoint>> r0 = this.m;
        if (r0 != null) goto L7;
    L10:
        com.yy.hiyo.channel.cbase.channelhiido.a.a.e0();
        this.m = null;
        return;
    L7:
        if (isDestroyed() == false) goto L9;
        return;
    L9:
        ((SeatLocationPresenter) getPresenter(SeatLocationPresenter.class)).e5().o(r0);
        goto L10
    }

    public static /* synthetic */ void zf(GiftMenuPresenter r11, View r12, long r13, BubbleStyle.ArrowDirection r15, String r16, List r17, long r18, int r20, Object r21) {
        if ((r20 & 32) == 0) goto L5;
        long r9 = 10000;
    L6:
        r11.yf(r12, r13, r15, r16, r17, r9);
        return;
    L5:
        r9 = r18;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        vf((com.yy.hiyo.channel.plugins.voiceroom.b) r1, r2);
    }

    @Override // com.yy.hiyo.tools.revenue.giftmenu.callback.a
    public void Wb() {
        GiftMenuData r0 = ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).h4();
        List<PackageGiftInfo> r1 = r0.getGiftList();
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        m.l("GiftMenuPresenter", "showGiftMenu return", new Object[0]);
        return;
    L12:
        e r3 = this.i;
        if (r3 == null) goto L16;
        r3.Mc(nf(r0.getGiftList()));
        return;
    L16:
        return;
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        e r0 = this.i;
        if (r0 == null) goto L5;
        r0.destroy();
    L5:
        this.n = true;
        com.yy.hiyo.highlight.a r1 = this.k;
        if (r1 == null) goto L8;
        r1.a();
    L8:
        View r2 = this.j;
        if (r2 != null) goto L11;
    L21:
        uf();
        com.yy.base.taskexecutor.u.Z(this.o);
        this.o = null;
        rf().a();
        com.yy.hiyo.proto.r.o().S(this.p);
        ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).m2(e());
        return;
    L11:
        if (r2.getParent() == null) goto L21;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L21;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L16
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L16
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L16
    L16:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L21;
        throw e;
    }

    @Override // com.yy.hiyo.tools.revenue.giftmenu.callback.a
    public void onHidden() {
        getChannel().T2().Q6(this);
        this.l = 0;
    }

    @Override // com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r5) {
        if (this.l > 0) goto L5;
        return;
    L5:
        if (getChannel().T2().Fa(this.l) == true) goto L9;
        tf();
        return;
    }

    public final void tf() {
        e r0 = this.i;
        if (r0 == null) goto L6;
        r0.wc();
        return;
    }

    public void vf(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L6;
        com.yy.hiyo.proto.r.o().B(this.p);
        ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).yC(e(), B());
        GiftMenuData r5 = ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).h4();
        rf().d(r5);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.giftmenu.callback.a
    public void w0(@NotNull PackageGiftInfo r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        StringBuilder r0 = new StringBuilder();
        r0.append("onItemClick  uid ");
        r0.append(this.l);
        r0.append(" propid ");
        GiftItemInfo r1 = r7.getGiftItemInfo();
        if (r1 == null) goto L5;
        Integer r2 = Integer.valueOf(r1.getPropsId());
    L6:
        r0.append(r2);
        r0.append(" count  ");
        r0.append(r7.getCount());
        int r3 = 0;
        m.l("GiftMenuPresenter", r0.toString(), new Object[0]);
        if (this.l > 0) goto L9;
        return;
    L9:
        if (r7.getGiftItemInfo() == null) goto L26;
        com.yy.hiyo.channel.cbase.channelhiido.a r4 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        GiftItemInfo r5 = r7.getGiftItemInfo();
        if (r5 == null) goto L14;
        r3 = r5.getPropsId();
    L14:
        r4.m0(r3, r7.getCount());
        com.yy.appbase.account.a.a().putBoolean("key_gift_menu_guide", true);
        g0 r6 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r6 == null) goto L23;
        UserInfoKS r8 = r6.u3(this.l);
        if (r8 == null) goto L24;
        ArrayList r9 = new ArrayList();
        com.yy.hiyo.wallet.base.revenue.gift.param.b r10 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();
        r10.n(r8);
        r9.add(r10);
        if (isDestroyed() == true) goto L25;
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Df(new com.yy.hiyo.wallet.base.revenue.prop.bean.e(r9, r7.getGiftItemInfo(), 24, 1));
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    L26:
        return;
    L5:
        r2 = null;
        goto L6
    }

    public final void wf() {
        List<Long> r0 = getChannel().T2().d6();
        ArrayList r1 = new ArrayList();
        Iterator<T> r2 = r0.iterator();
    L3:
        boolean r3 = true;
        if (r2.hasNext() == false) goto L11;
        Object r4 = r2.next();
        if (((Number) r4).longValue() > 0) goto L9;
        r3 = false;
    L9:
        if (r3 == false) goto L3;
        r1.add(r4);
        goto L3
    L11:
        GiftMenuData r5 = ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).h4();
        if (r1.isEmpty() == false) goto L14;
    L17:
        ((RoomPropPresenter) getPresenter(RoomPropPresenter.class)).Af(25);
        return;
    L14:
        if (r5.getSwitch() == false) goto L17;
        Af(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xf(@NotNull View r12, long r13, @NotNull BubbleStyle.ArrowDirection r15) {
        Intrinsics.checkNotNullParameter(r12, "view");
        Intrinsics.checkNotNullParameter(r15, "arrow");
        com.yy.hiyo.channel.cbase.channelhiido.a r1 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r1.g();
        tf();
        this.l = r13;
        FragmentActivity r3 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        this.i = new e(r3, this);
        GiftMenuData r2 = ((com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class)).h4();
        List<PackageGiftInfo> r4 = r2.getGiftList();
        if (r4 != null) goto L5;
    L8:
        boolean r5 = true;
    L9:
        if (r5 == false) goto L11;
    L25:
        m.l("GiftMenuPresenter", "showGiftMenu return uid: " + r13, new Object[0]);
        return;
    L11:
        if (r13 <= 0) goto L25;
        e r14 = this.i;
        if (r14 == null) goto L16;
        r14.setTips(null);
    L16:
        e r6 = this.i;
        if (r6 == null) goto L19;
        e.Cc(r6, nf(r2.getGiftList()), r12, r15, 0, 8, null);
    L19:
        r1.n0();
        getChannel().T2().o2(this);
        if (r2.isReportLongClick() == false) goto L27;
        com.yy.hiyo.channel.gift.b r16 = (com.yy.hiyo.channel.gift.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.gift.b.class);
        if (r16 == null) goto L28;
        r16.Cx();
        return;
    L28:
        return;
    L27:
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r5 = false;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void yf(@NotNull View r8, long r9, @NotNull BubbleStyle.ArrowDirection r11, @NotNull String r12, @NotNull List<PackageGiftInfo> r13, long r14) {
        Intrinsics.checkNotNullParameter(r8, "view");
        Intrinsics.checkNotNullParameter(r11, "arrow");
        Intrinsics.checkNotNullParameter(r12, "tips");
        Intrinsics.checkNotNullParameter(r13, "giftList");
        tf();
        this.l = r9;
        FragmentActivity r10 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "mvpContext.context");
        e r15 = new e(r10, this);
        this.i = r15;
        r15.setTips(r12);
        e r1 = this.i;
        if (r1 == null) goto L5;
        r1.Bc(nf(r13), r8, r11, r14);
    L5:
        getChannel().T2().o2(this);
    }
}
