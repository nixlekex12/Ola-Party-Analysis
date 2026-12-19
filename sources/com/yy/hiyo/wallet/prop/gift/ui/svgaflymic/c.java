package com.yy.hiyo.wallet.prop.gift.ui.svgaflymic;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.yy.appbase.common.FacePoint;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.g;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends com.yy.hiyo.wallet.prop.gift.ui.a implements d<f> {

    @NotNull
    public static final a x = null;
    private long u;
    private boolean v;

    @NotNull
    private final Runnable w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ c a;
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.bean.d b;
        final /* synthetic */ int c;
        final /* synthetic */ FacePoint d;
        final /* synthetic */ e f;

        public b(c r1, com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, int r3, FacePoint r4, e r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c r0 = this.a;
            GiftItemInfo r1 = this.b.p();
            if (r1 == null) goto L5;
            String r2 = r1.getVoiceSvga();
        L6:
            if (r2 != null) goto L8;
            r2 = "";
        L9:
            c.K(r0, r2, this.c, this.d, this.f);
            return;
        L8:
            Intrinsics.checkNotNullExpressionValue(r2, "result.giftInfo?.voiceSvga ?: \"\"");
            goto L9
        L5:
            r2 = null;
            goto L6
        }
    }

    static {
        x = new a(null);
    }

    public c(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.wallet.base.revenue.gift.event.d r4, @NotNull String r5, @NotNull com.yy.hiyo.wallet.base.revenue.gift.d r6) {
        Intrinsics.checkNotNullParameter(r3, "micFlyLayer");
        Intrinsics.checkNotNullParameter(r4, "mGiftBehavior");
        Intrinsics.checkNotNullParameter(r5, "roomId");
        Intrinsics.checkNotNullParameter(r6, "iGiftHandler");
        super(r3, r4, r5, r6);
        this.w = new com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.b(this);
        E((int) (((double) w0.j(r3.getContext())) * 0.5d));
        if (a1.f().n(k.n(r3)) == false) goto L6;
        G(SystemUtils.m(r3.getContext()) + 100);
        return;
    }

    public static /* synthetic */ void I(c r0, f r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void J(c r0) {
        M(r0);
    }

    public static final /* synthetic */ void K(c r0, String r1, int r2, FacePoint r3, e r4) {
        r0.R(r1, r2, r3, r4);
    }

    private static final void M(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.v = false;
        r1.B();
    }

    private static final void P(c r1, f r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.y().removeView(r2);
    }

    private final void Q(e r13) {
        m.l("SvgaFlyMIcPresenter", "showFlyMic", new Object[0]);
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r0 = r13.a();
        g r1 = r0.h();
        Intrinsics.checkNotNullExpressionValue(r1, "result.giftBroInfo");
        H(r0);
        int r2 = r1.c();
        Iterator<FacePoint> r3 = z().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        u.X(new b(this, r0, r2, r3.next(), r13), 0);
        goto L4
    }

    private final void R(String r13, int r14, FacePoint r15, e r16) {
        if (r13.length() != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
    L30:
        m.l("SvgaFlyMIcPresenter", "error! fly location is illegality ", new Object[0]);
        return;
    L9:
        if (A() == null) goto L30;
        if (r15 == null) goto L30;
        FacePoint r1 = A();
        Intrinsics.e(r1);
        if (((Point) r1).x < 0) goto L30;
        FacePoint r2 = A();
        Intrinsics.e(r2);
        if (((Point) r2).y < 0) goto L30;
        if (((Point) r15).x < 0) goto L30;
        if (((Point) r15).y < 0) goto L30;
        if (r() < x()) goto L23;
        boolean r10 = true;
    L24:
        m.l("SvgaFlyMIcPresenter", "startFlyMicAnim audioSvgaNum " + r(), new Object[0]);
        Context r3 = y().getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "micFlyLayer.context");
        FacePoint r4 = A();
        Intrinsics.e(r4);
        f r11 = new f(r3, this, r4, r15, r13, r14, r10, r16);
        if (r10 == true) goto L28;
        C(r() + 1);
    L28:
        y().addView(r11);
        r11.u3();
        return;
    L23:
        r10 = false;
        goto L24
    L5:
        r0 = false;
        goto L7
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.a
    public void B() {
        if (s() == true) goto L6;
        m.l("SvgaFlyMIcPresenter", "next canAnimate: %b, size: %d", new Object[]{Boolean.valueOf(s()), Integer.valueOf(i().size())});
    L6:
        if (j() == false) goto L10;
        C(0);
        return;
    L10:
        if (this.v == false) goto L12;
        return;
    L12:
        long r2 = SystemClock.elapsedRealtime();
        long r4 = r2 - this.u;
        if (r4 > u()) goto L15;
        this.v = true;
        u.Z(this.w);
        Runnable r0 = this.w;
        long r1 = u() - r4;
    L24:
        u.X(r0, r1);
        return;
    L15:
        if (j() == true) goto L26;
        com.yy.hiyo.wallet.base.revenue.gift.bean.e r3 = o();
        if ((r3 instanceof e) == false) goto L19;
        e r5 = (e) r3;
    L20:
        if (r5 == null) goto L22;
        Q(r5);
        this.u = r2;
    L22:
        u.Z(this.w);
        r0 = this.w;
        r1 = u();
        goto L24
    L19:
        r5 = null;
        goto L20
    }

    public void L(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
        Intrinsics.checkNotNullParameter(r3, "result");
        v().b(new e(r3));
    }

    public void N(@Nullable f r6) {
        if (com.yy.base.g.e != 1) goto L5;
        m.d("SvgaFlyMIcPresenter", "onStartSvga return phone type is too low", new Object[0]);
    L5:
        if (r6 == null) goto L18;
        e r0 = r6.getFlyMicInfo();
        if (r0 == null) goto L19;
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r1 = r0.a();
        if (r1 == null) goto L20;
        GiftItemInfo r2 = r1.p();
        if (r2 == null) goto L21;
        GiftItemInfo.SvgaFlyConfig r3 = r2.getSvgaFlyConfig();
        if (r3 != null) goto L15;
        return;
    L15:
        if (r3.getFlyType() <= 0) goto L23;
        w().A(r3.getFlyType(), r3.getSplitSvga(), r6.getFlyMicInfo().a().t());
        return;
    L23:
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    }

    public void O(@Nullable final f r4) {
        m.l("SvgaFlyMIcPresenter", "removeFlyMicAnim", new Object[0]);
        if (r4 == null) goto L7;
        u.W(new com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.a(this, r4));
        if (r4.getWithOutAudio() == true) goto L7;
        C(r() - 1);
    L7:
        B();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.d
    public /* bridge */ /* synthetic */ void a(f r1) {
        N(r1);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.svgaflymic.d
    public /* bridge */ /* synthetic */ void f(f r1) {
        O(r1);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.a, com.yy.hiyo.wallet.prop.gift.effect.a
    public void h() {
        super.h();
        u.Z(this.w);
    }
}
