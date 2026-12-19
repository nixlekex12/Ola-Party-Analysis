package com.yy.hiyo.channel.plugins.ktv.upgrade;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.l;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.bean.p0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.ktvtool.base.widget.KtvMedalView;
import com.yy.weight.extensions.k;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends l {

    @NotNull
    private static final a o = null;

    @NotNull
    private final YYSvgaImageView a;

    @NotNull
    private final YYSvgaImageView b;

    @NotNull
    private final CircleImageView c;

    @NotNull
    private final KtvMedalView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYLinearLayout i;

    @NotNull
    private final YYLinearLayout j;

    @NotNull
    private final YYTextView k;
    private int l;

    @Nullable
    private b m;

    @NotNull
    private final Runnable n;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.ktv.upgrade.c$c, reason: collision with other inner class name */
    public static final class C1591c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ c a;

        C1591c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            if (r1 == null) goto L5;
            c.Y(this.a).A();
            return;
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ c a;

        d(c r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r1) {
            if (r1 == null) goto L5;
            c.X(this.a).A();
            return;
        }
    }

    static {
        o = new a(null);
    }

    public c(@Nullable Context r3) {
        super(r3);
        this.l = 5;
        this.n = new com.yy.hiyo.channel.plugins.ktv.upgrade.a(this);
        setContent(View.inflate(getContext(), R.layout.layout_ktv_popularity_upgrade_page, null), new RelativeLayout.LayoutParams(-1, -1));
        View r4 = findViewById(R.id.mSvgaSoundWaves);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.mSvgaSoundWaves)");
        YYSvgaImageView r5 = (YYSvgaImageView) r4;
        this.a = r5;
        View r0 = findViewById(R.id.mSvgaRibbon);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.mSvgaRibbon)");
        this.b = (YYSvgaImageView) r0;
        View r1 = findViewById(R.id.mCivAvatar);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.mCivAvatar)");
        this.c = (CircleImageView) r1;
        View r2 = findViewById(R.id.mViewUserKtvMedal);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.mViewUserKtvMedal)");
        this.d = (KtvMedalView) r2;
        View r6 = findViewById(R.id.mTvUserName);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.mTvUserName)");
        this.f = (YYTextView) r6;
        View r7 = findViewById(R.id.mTvUpgradeContent);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.mTvUpgradeContent)");
        this.g = (YYTextView) r7;
        View r8 = findViewById(R.id.next_level_rewarded_tips);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.next_level_rewarded_tips)");
        this.h = (YYTextView) r8;
        View r9 = findViewById(R.id.mLayoutRewarded);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.mLayoutRewarded)");
        this.i = (YYLinearLayout) r9;
        View r10 = findViewById(R.id.mLayoutNextLevelRewarded);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.mLayoutNextLevelRewarded)");
        this.j = (YYLinearLayout) r10;
        View r11 = findViewById(R.id.mTvBtnClose);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.mTvBtnClose)");
        YYTextView r12 = (YYTextView) r11;
        this.k = r12;
        r12.setOnClickListener(new com.yy.hiyo.channel.plugins.ktv.upgrade.b(this));
        setClickable(true);
        ViewGroup.LayoutParams r13 = r5.getLayoutParams();
        r13.height = (a1.f().j() * 100) / 360;
        ViewGroup.LayoutParams r14 = r5.getLayoutParams();
        r14.width = a1.f().j();
    }

    public static /* synthetic */ void U(c r0, View r1) {
        W(r0, r1);
    }

    public static /* synthetic */ void V(c r0) {
        h0(r0);
    }

    private static final void W(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Z();
    }

    public static final /* synthetic */ YYSvgaImageView X(c r0) {
        return r0.b;
    }

    public static final /* synthetic */ YYSvgaImageView Y(c r0) {
        return r0.a;
    }

    private final void Z() {
        m0();
        b r0 = this.m;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    private final void b0(List<p0> r4) {
        this.i.removeAllViews();
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(w0.d(80), w0.d(90));
        float r1 = 2;
        r0.leftMargin = w0.d(r1);
        r0.rightMargin = w0.d(r1);
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        this.i.addView(c0(this, (p0) r5.next()), r0);
        goto L4
    }

    private static final PopularityUpgradeRewardedLayout c0(c r1, p0 r2) {
        PopularityUpgradeRewardedLayout r0 = new PopularityUpgradeRewardedLayout(r1.getContext());
        r0.setData(r2);
        return r0;
    }

    private final void d0(List<p0> r4) {
        this.j.removeAllViews();
        if (r4.isEmpty() == false) goto L5;
        k.E(this.j);
        k.E(this.h);
    L6:
        float r1 = 40;
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(w0.d(r1), w0.d(r1));
        float r2 = 2;
        r0.leftMargin = w0.d(r2);
        r0.rightMargin = w0.d(r2);
        Iterator<T> r5 = r4.iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        this.j.addView(f0(this, ((p0) r5.next()).a()), r0);
        goto L8
    L10:
        return;
    L5:
        k.Y(this.j);
        k.Y(this.h);
        goto L6
    }

    private static final RecycleImageView f0(c r1, String r2) {
        RecycleImageView r0 = new RecycleImageView(r1.getContext());
        g.Q(r0, r2);
        return r0;
    }

    private final void g0(long r2) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r0 == null) goto L8;
        UserInfoKS r3 = r0.u3(r2);
        if (r3 == null) goto L9;
        g.Q(this.c, r3.avatar);
        this.f.setText(r3.nick);
        return;
    L9:
        return;
    }

    private static final void h0(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r0 = r1.l - 1;
        r1.l = r0;
        if (r0 >= 0) goto L5;
        r1.Z();
        return;
    L5:
        r1.i0();
    }

    private final void i0() {
        if (this.l <= 0) goto L5;
        YYTextView r0 = this.k;
        String r1 = x0.k(R.string.ktv_popularity_upgrade_btn_close) + ' ' + this.l + 's';
    L6:
        r0.setText(r1);
        postDelayed(this.n, 1000);
        return;
    L5:
        r0 = this.k;
        r1 = x0.k(R.string.ktv_popularity_upgrade_btn_close);
        goto L6
    }

    private final void j0() {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.a;
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.channel.plugins.ktv.a.b;
        Intrinsics.checkNotNullExpressionValue(r2, "ktv_popularity_upgrade_sound_waves");
        r0.k(r1, r2, new C1591c(this));
        YYSvgaImageView r3 = this.b;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.plugins.ktv.a.a;
        Intrinsics.checkNotNullExpressionValue(r4, "ktv_popularity_upgrade_ribbon");
        r0.k(r3, r4, new d(this));
    }

    private final void m0() {
        this.a.I();
        this.b.I();
    }

    @Nullable
    public final b getMCallback() {
        return this.m;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void k0(int r5, long r6) {
        this.l = 5;
        j0();
        i0();
        g0(com.yy.appbase.account.b.n());
        this.g.setText(x0.l(R.string.ktv_popularity_upgrade_tips, new Object[]{Integer.valueOf(r5)}));
        com.yy.hiyo.ktvtool.base.service.c r0 = ((com.yy.hiyo.ktvtool.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.ktvtool.base.service.d.class)).Yg();
        b0(r0.b(r5));
        d0(r0.b(r5 + 1));
        this.d.U(r5, r6);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m0();
    }

    public final void setMCallback(@Nullable b r1) {
        this.m = r1;
    }
}
