package com.yy.hiyo.tools.revenue.giftmenuv2.quick;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Size;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.gift.GiftProgressItemInfo;
import com.yy.hiyo.tools.revenue.databinding.z;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.PackageGiftInfo;
import com.yy.weight.rclayout.RCLinearLayout;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class QuickGiftMenuContainer extends YYConstraintLayout {

    @NotNull
    public static final a w = null;

    @NotNull
    private final com.yy.hiyo.tools.revenue.giftmenuv2.quick.a d;

    @NotNull
    private final z f;
    private final int g;
    private long h;
    private int i;

    @Nullable
    private PackageGiftInfo j;

    @Nullable
    private GiftProgressItemInfo k;

    @NotNull
    private final j l;
    private float m;
    private float n;
    private boolean o;
    private boolean p;
    private final int q;
    private final int r;

    @NotNull
    private final j s;

    @NotNull
    private final j t;

    @NotNull
    private final j u;

    @NotNull
    private final j v;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        b() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
        }
    }

    public static final class c implements View.OnTouchListener {
        final /* synthetic */ QuickGiftMenuContainer a;

        c(QuickGiftMenuContainer r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@Nullable View r4, @Nullable MotionEvent r5) {
            if (r4 == null) goto L19;
            if (r5 == null) goto L20;
            int r6 = r5.getAction();
            if (r6 == 0) goto L16;
            if (r6 == 1) goto L14;
            if (r6 != 2) goto L21;
            QuickGiftMenuContainer.r3(this.a, r5.getRawX(), r5.getRawY());
        L17:
            return true;
        L21:
            return false;
        L14:
            if (QuickGiftMenuContainer.t3(this.a) == true) goto L17;
            QuickGiftMenuContainer.v3(this.a);
            goto L17
        L16:
            QuickGiftMenuContainer.w3(this.a, r5.getRawX());
            QuickGiftMenuContainer.y3(this.a, r5.getRawY());
            QuickGiftMenuContainer.z3(this.a, false);
            goto L17
        L20:
            return false;
        L19:
            return false;
        }
    }

    static {
        w = new a(null);
    }

    public QuickGiftMenuContainer(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.giftmenuv2.quick.a r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super(r4);
        this.d = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        z r7 = z.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…MenuItemBinding::inflate)");
        this.f = r7;
        this.g = w0.d(55);
        this.h = 10;
        this.l = k.b(new QuickGiftMenuContainer$kvoBinder$2(this));
        this.m = -1.0f;
        this.n = -1.0f;
        this.q = a1.f().m() - f.i;
        this.r = a1.f().e() - f.n;
        this.s = k.b(new QuickGiftMenuContainer$clickScaleAnim$2(this));
        this.t = k.b(new QuickGiftMenuContainer$changeAnim$2(this));
        this.u = k.b(new QuickGiftMenuContainer$entranceAnim$2(this));
        this.v = k.b(new QuickGiftMenuContainer$hideAnim$2(this));
        r7.k.setAlpha(0.0f);
        r7.l.setAlpha(0.0f);
        YYTextView r8 = r7.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.priceTv");
        com.yy.weight.extensions.k.D(r8, FontUtils.FontType.HagoNumber);
        setVisibility(8);
        RCLinearLayout r9 = r7.j;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.progressContainer");
        setTouchMove(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r7 = z.c(r10, this, true);
        goto L7
    }

    public static final /* synthetic */ void B3(QuickGiftMenuContainer r0, int r1) {
        r0.S3(r1);
    }

    private final void C3(float r7, float r8) {
        float r0 = r7 - this.m;
        float r1 = r8 - this.n;
        if (Math.abs(r0) <= ViewConfiguration.get(getContext()).getScaledTouchSlop()) goto L5;
    L6:
        this.o = true;
    L8:
        if (this.p == true) goto L10;
        return;
    L10:
        float r2 = getX() + r0;
        int r3 = this.q;
        if (r2 <= r3) goto L14;
        setX(r3);
    L17:
        float r4 = getY() + r1;
        int r5 = this.r;
        if (r4 <= r5) goto L22;
        float r6 = r5;
    L20:
        setY(r6);
    L25:
        this.m = r7;
        this.n = r8;
        return;
    L22:
        if ((getY() + r1) >= 0.0f) goto L24;
        setY(0.0f);
        goto L25
    L24:
        r6 = getY() + r1;
        goto L20
    L14:
        if ((getX() + r0) >= 0.0f) goto L16;
        setX(0.0f);
        goto L17
    L16:
        setX(getX() + r0);
        goto L17
    L5:
        if (Math.abs(r1) <= ViewConfiguration.get(getContext()).getScaledTouchSlop()) goto L8;
        goto L6
    }

    private final void H3(View r7, @Size int[] r8) {
        if (r8 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L18;
        r8[0] = 0;
        r8[1] = 0;
        if (r7 == null) goto L19;
        r7.getLocationInWindow(r8);
        int r4 = r7.getWidth();
        int r9 = r7.getHeight();
        com.yy.weight.f.a.b(r8);
        if (e0.i() == false) goto L14;
        r8[0] = (-(a1.f().m() - r8[0])) + (r4 / 2);
    L15:
        r8[1] = r8[1] + (r9 / 2);
        return;
    L14:
        r8[0] = r8[0] + (r4 / 2);
        goto L15
    L19:
        return;
    L18:
        throw new IllegalArgumentException("outLocation must be an array of two integers".toString());
    L5:
        if (r8.length < 2) goto L7;
        r3 = true;
        goto L8
    }

    private final void J3() {
        Q3();
        PackageGiftInfo r0 = this.j;
        if (r0 == null) goto L6;
        this.d.v6(r0, new b());
        return;
    }

    private final void M3() {
        m.l("QuickGiftMenuContainer", "startChangeScaleAnim", new Object[0]);
        getChangeAnim().start();
    }

    private final void N3() {
        Q3();
        R3();
    }

    private final void O3() {
        m.l("QuickGiftMenuContainer", "startHideAnim", new Object[0]);
        getHideAnim().cancel();
        getHideAnim().start();
    }

    private final void P3() {
        m.l("QuickGiftMenuContainer", "startProgressEnterAnim", new Object[0]);
        S3(this.i);
        getEntranceAnim().start();
    }

    private final void Q3() {
        m.l("QuickGiftMenuContainer", "startProgressScaleAnim", new Object[0]);
        getClickScaleAnim().start();
    }

    private final void R3() {
        if (this.f.k.getAlpha() <= 0.0f) goto L5;
    L8:
        M3();
    L9:
        O3();
        return;
    L5:
        if (this.f.l.getAlpha() > 0.0f) goto L8;
        P3();
        goto L9
    }

    private final void S3(int r9) {
        long r0 = 0;
        if (r9 <= 0) goto L10;
        long r2 = this.h;
        if (r2 <= 0) goto L10;
        long r4 = ((long) r9) % r2;
        if (r4 != 0) goto L9;
        r0 = r2;
        goto L10
    L9:
        r0 = r4;
    L10:
        int r10 = this.g;
        long r3 = ((long) r10) - ((((long) r10) * r0) / this.h);
        m.l("QuickGiftMenuContainer", "updateProgress progress " + r0 + " progressCount " + this.h + " transY " + r3, new Object[0]);
        ObjectAnimator r11 = ObjectAnimator.ofPropertyValuesHolder(this.f.h, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{(float) r3})});
        Intrinsics.checkNotNullExpressionValue(r11, "ofPropertyValuesHolder(\n…ansY.toFloat())\n        )");
        r11.setDuration(500);
        com.yy.base.ani.a.c(r11, this.f.h, "");
        r11.start();
        this.f.k.setText(String.valueOf(r0));
    }

    private final ObjectAnimator getChangeAnim() {
        return (ObjectAnimator) this.t.getValue();
    }

    private final AnimatorSet getClickScaleAnim() {
        return (AnimatorSet) this.s.getValue();
    }

    private final AnimatorSet getEntranceAnim() {
        return (AnimatorSet) this.u.getValue();
    }

    private final AnimatorSet getHideAnim() {
        return (AnimatorSet) this.v.getValue();
    }

    private final com.yy.base.event.kvo.helper.a getKvoBinder() {
        return (com.yy.base.event.kvo.helper.a) this.l.getValue();
    }

    public static final /* synthetic */ void r3(QuickGiftMenuContainer r0, float r1, float r2) {
        r0.C3(r1, r2);
    }

    public static final /* synthetic */ z s3(QuickGiftMenuContainer r0) {
        return r0.f;
    }

    private final void setTouchMove(View r2) {
        r2.setOnTouchListener(new c(this));
    }

    public static final /* synthetic */ boolean t3(QuickGiftMenuContainer r0) {
        return r0.o;
    }

    public static final /* synthetic */ int u3(QuickGiftMenuContainer r0) {
        return r0.i;
    }

    public static final /* synthetic */ void v3(QuickGiftMenuContainer r0) {
        r0.J3();
    }

    public static final /* synthetic */ void w3(QuickGiftMenuContainer r0, float r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void y3(QuickGiftMenuContainer r0, float r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void z3(QuickGiftMenuContainer r0, boolean r1) {
        r0.o = r1;
    }

    public final void D3() {
        GiftProgressItemInfo r0 = this.k;
        if (r0 == null) goto L5;
        int r1 = r0.getProgress();
    L6:
        this.i = r1;
        S3(r1);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    public final void K3(@NotNull GiftProgressItemInfo r5, @NotNull PackageGiftInfo r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "item");
        Intrinsics.checkNotNullParameter(r6, "info");
        this.k = r5;
        this.p = r7;
        this.j = r6;
        this.h = Math.max(r5.getGiftItemInfo().getAmbienceInfo().a(), 1);
        PackageGiftInfo r8 = this.j;
        if (r8 == null) goto L5;
        GiftItemInfo r9 = r8.getGiftItemInfo();
    L6:
        long r0 = com.yy.hiyo.wallet.base.revenue.gift.c.o(r9);
        if (r0 <= 0) goto L13;
        this.f.d.setVisibility(0);
        PackageGiftInfo r10 = this.j;
        if (r10 != null) goto L11;
    L15:
        GiftGradientTextView r11 = this.f.l;
        StringBuilder r1 = new StringBuilder();
        r1.append('/');
        r1.append(this.h);
        r11.setText(r1.toString());
        getKvoBinder().a();
        getKvoBinder().d(r5);
        getKvoBinder().d(r6);
        return;
    L11:
        if (r10.getGiftItemInfo() == null) goto L15;
        YYTextView r12 = this.f.g;
        String r2 = String.valueOf(r0);
    L14:
        r12.setText(r2);
        goto L15
    L13:
        r12 = this.f.g;
        r2 = x0.k(R.string.short_tips_free);
        goto L14
    L5:
        r9 = null;
        goto L6
    }

    public final void L3(boolean r3) {
        if (r3 == false) goto L4;
        int r4 = (int) this.h;
    L5:
        this.i = r4;
        N3();
        return;
    L4:
        r4 = this.i + 1;
        goto L5
    }

    @NotNull
    public final com.yy.hiyo.tools.revenue.giftmenuv2.quick.a getCallback() {
        return this.d;
    }

    @NotNull
    public final int[] getLocation() {
        int[] r0 = new int[2];
        H3(this.f.j, r0);
        return r0;
    }

    public final int getProgressHeight() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void onDestroy() {
        getKvoBinder().a();
    }

    @KvoMethodAnnotation(name = "kvo_package_gift_info", sourceClass = PackageGiftInfo.class, thread = 1)
    public final void onGiftInfoChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        PackageGiftInfo r5 = this.j;
        String r0 = null;
        if (r5 == null) goto L5;
        GiftItemInfo r6 = r5.getGiftItemInfo();
    L6:
        if (r6 != null) goto L8;
        setVisibility(8);
        return;
    L8:
        setVisibility(0);
        RecycleImageView r7 = this.f.f;
        PackageGiftInfo r1 = this.j;
        if (r1 == null) goto L13;
        GiftItemInfo r2 = r1.getGiftItemInfo();
        if (r2 == null) goto L13;
        r0 = r2.getStaticIcon();
    L13:
        float r3 = 40;
        g.C(r7, r0, w0.d(r3), w0.d(r3));
        return;
    L5:
        r6 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_gift_progress", sourceClass = GiftProgressItemInfo.class, thread = 1)
    public final void onGiftProgressChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        GiftProgressItemInfo r5 = this.k;
        boolean r0 = false;
        if (r5 == null) goto L5;
        int r6 = r5.getProgress();
    L7:
        if (this.i == r6) goto L17;
        this.i = r6;
        GiftProgressItemInfo r1 = this.k;
        if (r1 != null) goto L11;
    L13:
        if (r0 == false) goto L15;
        R3();
        return;
    L15:
        S3(r6);
        return;
    L11:
        if (r1.getSendFromQuickGift() != true) goto L13;
        r0 = true;
        goto L13
    L17:
        return;
    L5:
        r6 = 0;
        goto L7
    }
}
