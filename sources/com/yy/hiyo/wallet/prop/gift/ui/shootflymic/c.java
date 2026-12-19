package com.yy.hiyo.wallet.prop.gift.ui.shootflymic;

import android.content.Context;
import android.graphics.Point;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.ConfigData;
import com.yy.hiyo.channel.base.bean.PhoneConfigData;
import com.yy.hiyo.channel.base.bean.f0;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public class c extends com.yy.hiyo.wallet.prop.gift.ui.a implements com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a {

    @NotNull
    public static final a z = null;

    @NotNull
    private final Map<String, Queue<com.yy.hiyo.wallet.base.revenue.gift.bean.e>> u;

    @NotNull
    private final Map<String, h> v;
    private long w;
    private long x;
    private long y;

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
        final /* synthetic */ FacePoint b;
        final /* synthetic */ i c;
        final /* synthetic */ h d;

        public b(c r1, FacePoint r2, i r3, h r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.I(this.a, this.b, this.c, this.d);
        }
    }

    static {
        z = new a(null);
    }

    public c(@NotNull ViewGroup r3, @NotNull com.yy.hiyo.wallet.base.revenue.gift.event.d r4, @NotNull String r5, @NotNull com.yy.hiyo.wallet.base.revenue.gift.d r6) {
        Intrinsics.checkNotNullParameter(r3, "micFlyLayer");
        Intrinsics.checkNotNullParameter(r4, "mGiftBehavior");
        Intrinsics.checkNotNullParameter(r5, "roomId");
        Intrinsics.checkNotNullParameter(r6, "iGiftHandler");
        super(r3, r4, r5, r6);
        this.u = new LinkedHashMap();
        this.v = new LinkedHashMap();
        this.w = 3;
        this.x = 3;
        this.y = 3;
        E((int) (((double) w0.j(r3.getContext())) * 0.5d));
        if (a1.f().n(k.n(r3)) == false) goto L5;
        G(SystemUtils.m(r3.getContext()) + 100);
    L5:
        this.x = K();
        this.w = L();
        this.y = M();
    }

    public static final /* synthetic */ void I(c r0, FacePoint r1, i r2, h r3) {
        r0.R(r1, r2, r3);
    }

    private final long K() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_SVGA_INTERVAL_CONFIG);
        if ((r0 instanceof f0) == false) goto L5;
        f0 r1 = (f0) r0;
    L6:
        int r2 = com.yy.base.g.e;
        if (r2 != 1) goto L9;
        if (r1 == null) goto L30;
        ConfigData r3 = r1.a();
        if (r3 == null) goto L30;
        PhoneConfigData r4 = r3.getShootSvgaEnd();
        if (r4 == null) goto L30;
        long r5 = r4.getLowPhone();
    L31:
        m.l("ShootFlyMicPresenterNew", "getMaxShootEndSvgaNum " + r5, new Object[0]);
        return r5;
    L30:
        r5 = 1;
        goto L31
    L9:
        if (r2 == 2) goto L17;
        if (r1 == null) goto L16;
        ConfigData r6 = r1.a();
        if (r6 == null) goto L16;
        PhoneConfigData r7 = r6.getShootSvgaEnd();
        if (r7 == null) goto L16;
        r5 = r7.getHighPhone();
    L16:
        r5 = 3;
        goto L31
    L17:
        if (r1 == null) goto L23;
        ConfigData r8 = r1.a();
        if (r8 == null) goto L23;
        PhoneConfigData r9 = r8.getShootSvgaEnd();
        if (r9 == null) goto L23;
        r5 = r9.getMiddlePhone();
    L23:
        r5 = 2;
        goto L31
    L5:
        r1 = null;
        goto L6
    }

    private final long L() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_SVGA_INTERVAL_CONFIG);
        if ((r0 instanceof f0) == false) goto L5;
        f0 r1 = (f0) r0;
    L6:
        int r2 = com.yy.base.g.e;
        if (r2 != 1) goto L9;
        if (r1 == null) goto L30;
        ConfigData r3 = r1.a();
        if (r3 == null) goto L30;
        PhoneConfigData r4 = r3.getShootSvgaFly();
        if (r4 == null) goto L30;
        long r5 = r4.getLowPhone();
    L31:
        m.l("ShootFlyMicPresenterNew", "getMaxShootFlySvgaNum " + r5, new Object[0]);
        return r5;
    L30:
        r5 = 1;
        goto L31
    L9:
        if (r2 == 2) goto L17;
        if (r1 == null) goto L16;
        ConfigData r6 = r1.a();
        if (r6 == null) goto L16;
        PhoneConfigData r7 = r6.getShootSvgaFly();
        if (r7 == null) goto L16;
        r5 = r7.getHighPhone();
    L16:
        r5 = 3;
        goto L31
    L17:
        if (r1 == null) goto L23;
        ConfigData r8 = r1.a();
        if (r8 == null) goto L23;
        PhoneConfigData r9 = r8.getShootSvgaFly();
        if (r9 == null) goto L23;
        r5 = r9.getMiddlePhone();
    L23:
        r5 = 2;
        goto L31
    L5:
        r1 = null;
        goto L6
    }

    private final long M() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_SVGA_INTERVAL_CONFIG);
        if ((r0 instanceof f0) == false) goto L5;
        f0 r1 = (f0) r0;
    L6:
        int r2 = com.yy.base.g.e;
        if (r2 != 1) goto L9;
        if (r1 == null) goto L30;
        ConfigData r3 = r1.a();
        if (r3 == null) goto L30;
        PhoneConfigData r4 = r3.getShootSvgaGroup();
        if (r4 == null) goto L30;
        long r5 = r4.getLowPhone();
    L31:
        m.l("ShootFlyMicPresenterNew", "getMaxShootGroupNum " + r5, new Object[0]);
        return r5;
    L30:
        r5 = 1;
        goto L31
    L9:
        if (r2 == 2) goto L17;
        if (r1 == null) goto L16;
        ConfigData r6 = r1.a();
        if (r6 == null) goto L16;
        PhoneConfigData r7 = r6.getShootSvgaGroup();
        if (r7 == null) goto L16;
        r5 = r7.getHighPhone();
    L16:
        r5 = 3;
        goto L31
    L17:
        if (r1 == null) goto L23;
        ConfigData r8 = r1.a();
        if (r8 == null) goto L23;
        PhoneConfigData r9 = r8.getShootSvgaGroup();
        if (r9 == null) goto L23;
        r5 = r9.getMiddlePhone();
    L23:
        r5 = 2;
        goto L31
    L5:
        r1 = null;
        goto L6
    }

    private final h N(i r8) {
        if (this.v.containsKey(r8.c()) == false) goto L7;
        return this.v.get(r8.c());
    L7:
        if (this.v.size() < this.y) goto L10;
        return null;
    L10:
        Context r1 = y().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "micFlyLayer.context");
        h r6 = new h(r1, (int) this.w, (int) this.x, this, r8);
        m.l("ShootFlyMicPresenterNew", "getShootSvgaContainer propId: " + r8.a().r(), new Object[0]);
        this.v.put(r8.c(), r6);
        return r6;
    }

    private final void O(Queue<com.yy.hiyo.wallet.base.revenue.gift.bean.e> r5) {
        com.yy.hiyo.wallet.base.revenue.gift.bean.e r0 = r5.peek();
        Boolean r2 = null;
        if ((r0 instanceof i) == false) goto L5;
        i r1 = (i) r0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        h r3 = N(r1);
        if (r3 != null) goto L11;
    L13:
        StringBuilder r6 = new StringBuilder();
        r6.append("nextPropId return size: ");
        r6.append(this.u.size());
        r6.append("  isAniming: ");
        if (r3 == null) goto L16;
        r2 = Boolean.valueOf(r3.uc());
    L16:
        r6.append(r2);
        r6.append(' ');
        r6.append(r1.a().r());
        m.l("ShootFlyMicPresenterNew", r6.toString(), new Object[0]);
        return;
    L11:
        if (r3.uc() == true) goto L13;
        r5.poll();
        Q(r1, r3);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void P(String r4) {
        if (this.v.containsKey(r4) == false) goto L23;
        m.l("ShootFlyMicPresenterNew", "removePropIdContainer propId: " + r4, new Object[0]);
        h r0 = this.v.get(r4);
        if (r0 == null) goto L7;
        r0.onDestroy();
    L7:
        if (r0 != null) goto L9;
    L19:
        this.v.remove(r4);
        return;
    L9:
        if (r0.getParent() == null) goto L19;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L19;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L14
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L14
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L14
    L14:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L19;
        throw e;
    }

    private final void Q(i r6, h r7) {
        m.l("ShootFlyMicPresenterNew", "showFlyMic", new Object[0]);
        com.yy.hiyo.wallet.base.revenue.gift.bean.d r0 = r6.a();
        Intrinsics.checkNotNullExpressionValue(r0.h(), "result.giftBroInfo");
        H(r0);
        Iterator<FacePoint> r1 = z().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        u.X(new b(this, r1.next(), r6, r7), 0);
        goto L4
    }

    private final void R(FacePoint r9, i r10, h r11) {
        if (A() == null) goto L25;
        if (r9 == null) goto L25;
        FacePoint r0 = A();
        Intrinsics.e(r0);
        if (((Point) r0).x < 0) goto L25;
        FacePoint r1 = A();
        Intrinsics.e(r1);
        if (((Point) r1).y < 0) goto L25;
        if (((Point) r9).x < 0) goto L25;
        if (((Point) r9).y < 0) goto L25;
        if (r() < x()) goto L17;
        boolean r3 = true;
    L18:
        m.l("ShootFlyMicPresenterNew", "startFlyMicAnim audioSvgaNum " + r(), new Object[0]);
        FacePoint r2 = A();
        Intrinsics.e(r2);
        r11.Fc(r10, r9, r2);
        if (r3 == true) goto L22;
        C(r() + 1);
    L22:
        if (r11.getParent() != null) goto L27;
        y().addView(r11);
        return;
    L27:
        return;
    L17:
        r3 = false;
    L25:
        m.l("ShootFlyMicPresenterNew", "error! fly location is illegality ", new Object[0]);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.a
    public void B() {
        if (s() == true) goto L6;
        m.l("ShootFlyMicPresenterNew", "next canAnimate: %b, size: %d", new Object[]{Boolean.valueOf(s()), Integer.valueOf(i().size())});
    L6:
        if (j() == false) goto L9;
        C(0);
        return;
    L9:
        Object r0 = o();
        if ((r0 instanceof i) == false) goto L12;
        i r1 = (i) r0;
    L13:
        if (r1 != null) goto L15;
        return;
    L15:
        Queue<com.yy.hiyo.wallet.base.revenue.gift.bean.e> r2 = this.u.get(r1.c());
        if (r2 != null) goto L18;
        r2 = new PriorityBlockingQueue();
    L18:
        r2.offer(r1);
        this.u.put(r1.c(), r2);
        O(r2);
        return;
    L12:
        r1 = null;
        goto L13
    }

    public void J(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
        Intrinsics.checkNotNullParameter(r3, "result");
        v().b(new i(r3));
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a
    public void c(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        d(r2, true);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a
    public void d(@NotNull i r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        boolean r1 = false;
        m.l("ShootFlyMicPresenterNew", "nextWithPropId propId: " + r5 + ".getCacheKey() destroy:" + r6, new Object[0]);
        if (this.u.containsKey(r5.c()) == false) goto L5;
    L6:
        Queue<com.yy.hiyo.wallet.base.revenue.gift.bean.e> r0 = this.u.get(r5.c());
        if (r0 != null) goto L9;
    L10:
        r1 = true;
    L11:
        if (r1 == false) goto L17;
        this.u.remove(r5.c());
        if (r6 == false) goto L15;
        P(r5.c());
    L15:
        B();
        return;
    L17:
        O(r0);
        return;
    L9:
        if (r0.isEmpty() == false) goto L11;
    L5:
        if (this.v.containsKey(r5.c()) == false) goto L15;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a
    public void e(long r3, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "svgaUrl");
        if (com.yy.base.g.e != 1) goto L5;
        return;
    L5:
        w().A(r5, r6, r3);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.a, com.yy.hiyo.wallet.prop.gift.effect.a
    public void h() {
        super.h();
        Iterator<Map.Entry<String, h>> r0 = this.v.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L16;
        Map.Entry<String, h> r1 = r0.next();
        r1.getValue().onDestroy();
        h r2 = r1.getValue();
        if (r2.getParent() == null) goto L4;
        if ((r2.getParent() instanceof ViewGroup) == false) goto L4;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L4;
        throw e;
    L16:
        this.v.clear();
        this.u.clear();
        y().removeAllViews();
    }
}
