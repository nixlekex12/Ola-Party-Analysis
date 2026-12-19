package com.yy.hiyo.wallet.prop.gift.ui;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.ConfigData;
import com.yy.hiyo.channel.base.bean.PhoneConfigData;
import com.yy.hiyo.channel.base.bean.f0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.e;
import com.yy.hiyo.wallet.base.revenue.gift.bean.f;
import com.yy.hiyo.wallet.base.revenue.gift.c;
import com.yy.hiyo.wallet.base.revenue.gift.event.d;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.s0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends com.yy.hiyo.wallet.prop.gift.effect.a<e> {

    @NotNull
    public static final C2524a t = null;

    @NotNull
    private final ViewGroup c;

    @NotNull
    private final d d;

    @NotNull
    private final String f;

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.d g;

    @Nullable
    private Map<Long, FacePoint> h;

    @Nullable
    private Map<Long, FacePoint> i;

    @NotNull
    private final List<FacePoint> j;

    @Nullable
    private FacePoint k;

    @Nullable
    private com.yy.appbase.degrade.b<e> l;
    private int m;
    private long n;
    private int o;
    private int p;
    private boolean q;

    @NotNull
    private final List<Long> r;

    @NotNull
    private final b s;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.a$a, reason: collision with other inner class name */
    public static final class C2524a {
        private C2524a() {
        }

        public /* synthetic */ C2524a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.degrade.d<e> {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void a() {
            this.a.D(true);
            this.a.B();
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public void b() {
            this.a.D(false);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ DiscardResult c(Object r1, float r2, int r3, int r4) {
            return j((e) r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        @Nullable
        public List<e> d(@NotNull List<? extends e> r2, float r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "items");
            return c.f(r2, r3, r4, r5);
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public boolean e() {
            return false;
        }

        @Override // com.yy.appbase.degrade.d, com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Object r1) {
            return h((e) r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Object r1) {
            i((e) r1);
        }

        public boolean h(@NotNull e r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            return r2.a().y();
        }

        public void i(@NotNull e r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            a.p(this.a, r2);
            this.a.B();
        }

        @NotNull
        public DiscardResult j(@NotNull e r1, float r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "item");
            return DiscardResult.NONE;
        }
    }

    static {
        t = new C2524a(null);
    }

    public a(@NotNull ViewGroup r3, @NotNull d r4, @NotNull String r5, @NotNull com.yy.hiyo.wallet.base.revenue.gift.d r6) {
        Intrinsics.checkNotNullParameter(r3, "micFlyLayer");
        Intrinsics.checkNotNullParameter(r4, "mGiftBehavior");
        Intrinsics.checkNotNullParameter(r5, "roomId");
        Intrinsics.checkNotNullParameter(r6, "iGiftHandler");
        super(r4);
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.j = new ArrayList();
        this.n = -1;
        this.p = 100;
        this.q = true;
        this.r = new ArrayList();
        this.s = new b(this);
        this.m = (int) (((double) w0.j(r3.getContext())) * 0.5d);
        if (a1.f().n(k.n(r3)) == false) goto L6;
        this.p = SystemUtils.m(r3.getContext()) + 100;
        return;
    }

    public static final /* synthetic */ void p(a r0, e r1) {
        r0.g(r1);
    }

    @Nullable
    protected final FacePoint A() {
        return this.k;
    }

    public abstract void B();

    protected final void C(int r1) {
        this.o = r1;
    }

    protected final void D(boolean r1) {
        this.q = r1;
    }

    protected final void E(int r1) {
        this.m = r1;
    }

    protected final void G(int r1) {
        this.p = r1;
    }

    public final void H(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r20) {
        Intrinsics.checkNotNullParameter(r20, "info");
        this.r.clear();
        this.j.clear();
        Iterator<f> r1 = r20.h().h().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        f r3 = r1.next();
        if (r3.b() <= 0) goto L4;
        this.r.add(Long.valueOf(r3.b()));
        goto L4
    L8:
        long r4 = r20.h().j();
        Map<Long, FacePoint> r2 = this.d.N(this.g, s0.c(Long.valueOf(r4)));
        this.i = r2;
        double r5 = 0.7d;
        if (r2 == null) goto L66;
        FacePoint r6 = new FacePoint();
        this.k = r6;
        ((Point) r6).x = this.m;
        ((Point) r6).y = this.p;
        if (this.d.P(this.g, r20.h().j()) == false) goto L40;
        Map<Long, FacePoint> r7 = this.i;
        Intrinsics.e(r7);
        FacePoint r8 = r7.get(Long.valueOf(r4));
        int r9 = this.d.l();
        boolean r10 = this.d.J(r4);
        int r11 = this.d.u();
        if (r9 != 14) goto L48;
        if (r10 == false) goto L48;
        if (r11 != 2) goto L48;
        int r12 = this.d.m();
        int r13 = this.d.D();
        if (r12 == 1) goto L27;
        if (r12 == 2) goto L27;
        if (r13 == 2) goto L27;
        if (r8 == null) goto L24;
        ((Point) r8).x = (int) (((double) w0.j(this.c.getContext())) * 0.5d);
    L24:
        if (r8 == null) goto L34;
        double r14 = ((double) w0.g(this.c.getContext())) * 0.7d;
    L33:
        ((Point) r8).y = (int) r14;
    L34:
        if (r8 == null) goto L37;
        r8.setWidth(w0.d(128.0f));
    L37:
        if (r8 == null) goto L48;
        int r15 = w0.d(128.0f);
    L46:
        r8.setHeight(r15);
    L27:
        if (r8 == null) goto L30;
        ((Point) r8).x = (int) (((double) w0.j(this.c.getContext())) * 0.25d);
    L30:
        if (r8 == null) goto L34;
        r14 = (((double) w0.j(this.c.getContext())) * 0.667d) + ((double) w0.d(20.0f));
    L48:
        if (r8 == null) goto L66;
        if (e0.i() == false) goto L65;
        FacePoint r16 = this.k;
        if (r16 == null) goto L55;
        ((Point) r16).x = -((Point) r8).x;
    L55:
        if (r16 == null) goto L58;
        ((Point) r16).y = ((Point) r8).y;
    L58:
        if (r16 == null) goto L61;
        r16.setWidth(r8.getWidth());
    L61:
        FacePoint r17 = this.k;
        if (r17 == null) goto L66;
        r17.setHeight(r8.getHeight());
        goto L66
    L65:
        this.k = r8;
        goto L66
    L40:
        int r18 = this.d.l();
        int r19 = this.d.u();
        if (r18 != 14) goto L44;
        if (r19 != 2) goto L44;
    L45:
        r8 = new FacePoint();
        ((Point) r8).x = w0.j(this.c.getContext()) - w0.d(75.0f);
        ((Point) r8).y = w0.g(this.c.getContext()) - w0.d(75.0f);
        r8.setWidth(w0.d(75.0f));
        r15 = w0.d(75.0f);
    L44:
        if (r18 == 15) goto L45;
        r8 = null;
    L66:
        Map<Long, FacePoint> r21 = this.d.N(this.g, this.r);
        this.h = r21;
        if (r21 == null) goto L92;
        Intrinsics.e(r21);
        Iterator<Map.Entry<Long, FacePoint>> r22 = r21.entrySet().iterator();
    L70:
        if (r22.hasNext() == false) goto L102;
        Map.Entry<Long, FacePoint> r23 = r22.next();
        FacePoint r24 = new FacePoint();
        ((Point) r24).x = this.d.F().x;
        ((Point) r24).y = this.d.F().y;
        long r110 = r23.getKey().longValue();
        FacePoint r25 = r23.getValue();
        if (this.d.P(this.g, r110) == false) goto L91;
        int r26 = this.d.l();
        boolean r111 = this.d.J(r110);
        int r112 = this.d.u();
        if (r26 != 14) goto L87;
        if (r111 == false) goto L87;
        if (r112 != 2) goto L87;
        int r27 = this.d.m();
        int r113 = this.d.D();
        if (r27 == 1) goto L83;
        if (r27 == 2) goto L83;
        if (r113 == 2) goto L83;
        ((Point) r25).x = (int) (((double) w0.j(this.c.getContext())) * 0.5d);
        ((Point) r25).y = (int) (((double) w0.g(this.c.getContext())) * r5);
    L84:
        r25.setWidth(w0.d(128.0f));
        r25.setHeight(w0.d(128.0f));
    L83:
        ((Point) r25).x = (int) (((double) w0.j(this.c.getContext())) * 0.25d);
        ((Point) r25).y = (int) ((((double) w0.j(this.c.getContext())) * 0.667d) + ((double) w0.d(20.0f)));
    L87:
        if (e0.i() == false) goto L89;
        ((Point) r24).x = -((Point) r25).x;
        ((Point) r24).y = ((Point) r25).y;
        r24.setWidth(r25.getWidth());
        r24.setHeight(r25.getHeight());
        goto L91
    L89:
        r24 = r25;
    L91:
        this.j.add(r24);
        r5 = 0.7d;
        goto L70
    L102:
        return;
    }

    @Override // com.yy.hiyo.wallet.prop.gift.effect.a
    public void h() {
        super.h();
        if (this.c.getChildCount() <= 0) goto L8;
        int r0 = this.c.getChildCount();
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L7;
        View r3 = this.c.getChildAt(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "micFlyLayer.getChildAt(i)");
        ViewCompat.e(r3).c();
        r2 = r2 + 1;
        goto L5
    L7:
        this.c.removeAllViews();
    L8:
        com.yy.appbase.degrade.b<e> r1 = this.l;
        if (r1 == null) goto L11;
        r1.destroy();
    L11:
        this.o = 0;
    }

    protected final int r() {
        return this.o;
    }

    protected final boolean s() {
        return this.q;
    }

    public final long u() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_SVGA_INTERVAL_CONFIG);
        if ((r0 instanceof f0) == false) goto L5;
        f0 r1 = (f0) r0;
    L6:
        int r2 = g.e;
        if (r2 == 1) goto L27;
        if (r2 == 2) goto L18;
        if (r1 == null) goto L16;
        ConfigData r3 = r1.a();
        if (r3 == null) goto L16;
        PhoneConfigData r4 = r3.getSvgaFlyMic();
        if (r4 == null) goto L16;
        return r4.getHighPhone();
    L16:
        return 200;
    L18:
        if (r1 == null) goto L24;
        ConfigData r5 = r1.a();
        if (r5 == null) goto L24;
        PhoneConfigData r6 = r5.getSvgaFlyMic();
        if (r6 == null) goto L24;
        return r6.getMiddlePhone();
    L24:
        return 500;
    L27:
        if (l.I() == false) goto L36;
        if (r1 == null) goto L34;
        ConfigData r7 = r1.a();
        if (r7 == null) goto L34;
        PhoneConfigData r8 = r7.getSvgaFlyMic();
        if (r8 == null) goto L34;
        return r8.getSuperLowPhone();
    L34:
        return 2000;
    L36:
        if (r1 == null) goto L42;
        ConfigData r9 = r1.a();
        if (r9 == null) goto L42;
        PhoneConfigData r10 = r9.getSvgaFlyMic();
        if (r10 == null) goto L42;
        return r10.getLowPhone();
    L42:
        return 1000;
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final com.yy.appbase.degrade.b<e> v() {
        com.yy.appbase.degrade.b<e> r0 = this.l;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        com.yy.appbase.degrade.b<e> r1 = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("svga_gift_mic_fly", this.s);
        this.l = r1;
        Intrinsics.e(r1);
        return r1;
    }

    @NotNull
    public final d w() {
        return this.d;
    }

    protected final long x() {
        long r0 = this.n;
        long r2 = 0;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_SVGA_INTERVAL_CONFIG);
        if ((r1 instanceof f0) == false) goto L8;
        f0 r3 = (f0) r1;
    L9:
        int r4 = g.e;
        if (r4 == 1) goto L29;
        if (r4 == 2) goto L20;
        if (r3 == null) goto L19;
        ConfigData r5 = r3.a();
        if (r5 == null) goto L19;
        PhoneConfigData r6 = r5.getSvgaFlyMic();
        if (r6 == null) goto L19;
        long r7 = r6.getHighPhoneMaxAudioNum();
    L27:
        this.n = r7;
        m.l("BaseFlyMicPresenter", "getMaxAudioSvgaNum " + this.n, new Object[0]);
        return this.n;
    L19:
        r7 = 3;
        goto L27
    L20:
        if (r3 == null) goto L26;
        ConfigData r8 = r3.a();
        if (r8 == null) goto L26;
        PhoneConfigData r9 = r8.getSvgaFlyMic();
        if (r9 == null) goto L26;
        r7 = r9.getMiddlePhoneMaxAudioNum();
    L26:
        r7 = 2;
        goto L27
    L29:
        if (l.I() == false) goto L37;
        if (r3 == null) goto L36;
        ConfigData r10 = r3.a();
        if (r10 == null) goto L36;
        PhoneConfigData r11 = r10.getSvgaFlyMic();
        if (r11 == null) goto L36;
        r2 = r11.getSuperLowPhoneMaxAudioNum();
    L36:
        this.n = r2;
    L37:
        if (r3 == null) goto L43;
        ConfigData r12 = r3.a();
        if (r12 == null) goto L43;
        PhoneConfigData r13 = r12.getSvgaFlyMic();
        if (r13 == null) goto L43;
        r7 = r13.getLowPhoneMaxAudioNum();
    L43:
        r7 = 1;
        goto L27
    L8:
        r3 = null;
        goto L9
    }

    @NotNull
    public final ViewGroup y() {
        return this.c;
    }

    @NotNull
    protected final List<FacePoint> z() {
        return this.j;
    }
}
