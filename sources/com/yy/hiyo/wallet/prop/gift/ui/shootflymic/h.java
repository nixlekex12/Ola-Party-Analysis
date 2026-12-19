package com.yy.hiyo.wallet.prop.gift.ui.shootflymic;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.opensource.svgaplayer.z;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class h extends YYFrameLayout implements com.yy.hiyo.wallet.prop.gift.ui.shootflymic.b {

    @NotNull
    public static final a v = null;
    private final int a;
    private final int b;

    @NotNull
    private final com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a c;

    @NotNull
    private i d;
    private int f;
    private int g;
    private int h;
    private int i;
    private boolean j;

    @NotNull
    private ShootFlySvgaView k;

    @NotNull
    private Map<Integer, List<ShootFlySvgaView>> l;

    @Nullable
    private i m;

    @Nullable
    private FacePoint n;

    @Nullable
    private FacePoint o;
    private long p;
    private boolean q;
    private boolean r;
    private int s;
    private long t;

    @NotNull
    private Runnable u;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ h a;
        final /* synthetic */ int b;
        final /* synthetic */ ShootFlySvgaView c;
        final /* synthetic */ com.yy.appbase.resource.file.e d;

        b(h r1, int r2, ShootFlySvgaView r3, com.yy.appbase.resource.file.e r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r4, "e");
            m.d("ShootSvgaFlyMicView", "loadSvga onFailed url: " + this.d.h() + " crash " + r4, new Object[0]);
            this.a.setAniming(false);
            this.a.getCallback().c(this.a.getFlyMicInfo());
            h r5 = this.a;
            h.lc(r5, h.hc(r5) + (-1));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r4) {
            Intrinsics.checkNotNullParameter(r4, "entity");
            h r0 = this.a;
            h.lc(r0, h.hc(r0) - 1);
            h.jc(this.a, this.b, r4, this.c);
        }
    }

    static {
        v = new a(null);
    }

    public h(@NotNull Context r2, int r3, int r4, @NotNull com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a r5, @NotNull i r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "flyMicInfo");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.k = new ShootFlySvgaView(r2, 0, this);
        this.l = new LinkedHashMap();
        GiftItemInfo r7 = this.d.a().p();
        if (r7 == null) goto L7;
        GiftItemInfo.ShootFlyStartConfig r8 = r7.getShootStart();
        if (r8 == null) goto L7;
        long r9 = r8.getDuration();
    L8:
        this.t = r9;
        this.u = new g(this);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        qc();
        addView(this.k);
        return;
    L7:
        r9 = 0;
        goto L8
    }

    private final void Ac(int r1, z r2, YYSvgaImageView r3) {
        if (r1 != 2) goto L13;
        Drawable r4 = r3.getDrawable();
        if ((r4 instanceof com.opensource.svgaplayer.h) == false) goto L7;
        com.opensource.svgaplayer.h r5 = (com.opensource.svgaplayer.h) r4;
    L8:
        if (r5 == null) goto L13;
        z r6 = r5.f();
        if (r6 == null) goto L13;
        this.p = (long) ((r6.w() / r6.s()) * 1000);
        goto L13
    L7:
        r5 = null;
    L13:
        if (this.q == true) goto L15;
        return;
    L15:
        if (this.r == false) goto L17;
        return;
    L17:
        if (this.m == null) goto L26;
        FacePoint r7 = this.o;
        if (r7 != null) goto L21;
        return;
    L21:
        if (this.n == null) goto L28;
        Intrinsics.e(r7);
        FacePoint r8 = this.n;
        Intrinsics.e(r8);
        i r9 = this.m;
        Intrinsics.e(r9);
        Bc(r7, r8, r9);
        return;
    L28:
        return;
    }

    private final void Bc(FacePoint r22, FacePoint r23, i r24) {
        if (this.s <= 0) goto L7;
        m.l("ShootSvgaFlyMicView", "realStartAnim return loadResCount: " + this.s, new Object[0]);
        return;
    L7:
        if (r22.getWidth() <= 0) goto L9;
        int r2 = (int) (((double) r22.getWidth()) * 1.5d);
    L10:
        int r9 = r2;
        if (r23.getWidth() <= 0) goto L13;
        int r3 = (int) (((double) r23.getWidth()) * 1.5d);
    L14:
        int r10 = r3;
        Kc(r22, r23, r9, r10);
        if (this.d.a().h().b().b() <= 1) goto L17;
        boolean r4 = true;
    L18:
        long r5 = 0;
        if (r4 == true) goto L25;
        GiftItemInfo r6 = this.d.a().p();
        if (r6 == null) goto L25;
        GiftItemInfo.ShootFlyFlyConfig r7 = r6.getShootFly();
        if (r7 == null) goto L25;
        long r11 = r7.getTriggerTime();
    L26:
        GiftItemInfo r8 = this.d.a().p();
        if (r8 == null) goto L31;
        GiftItemInfo.ShootFlyFlyConfig r12 = r8.getShootFly();
        if (r12 == null) goto L31;
        int r13 = r12.getCount();
    L32:
        if (r13 <= 1) goto L34;
        boolean r14 = true;
    L35:
        if (r14 == false) goto L41;
        GiftItemInfo r15 = this.d.a().p();
        if (r15 == null) goto L41;
        GiftItemInfo.ShootFlyFlyConfig r16 = r15.getShootFly();
        if (r16 == null) goto L41;
        long r17 = r16.getInterval();
    L42:
        GiftItemInfo r18 = this.d.a().p();
        if (r18 == null) goto L47;
        GiftItemInfo.ShootFlyStartConfig r19 = r18.getShootStart();
        if (r19 == null) goto L47;
        boolean r20 = r19.isRotatable();
    L48:
        GiftItemInfo r21 = this.d.a().p();
        if (r21 == null) goto L53;
        GiftItemInfo.ShootFlyFlyConfig r25 = r21.getShootFly();
        if (r25 == null) goto L53;
        boolean r26 = r25.isRotatable();
    L54:
        GiftItemInfo r27 = this.d.a().p();
        if (r27 == null) goto L59;
        GiftItemInfo.ShootFlyEndConfig r28 = r27.getShootEnd();
        if (r28 == null) goto L59;
        boolean r110 = r28.isRotatable();
    L60:
        GiftItemInfo r29 = this.d.a().p();
        if (r29 == null) goto L65;
        GiftItemInfo.ShootFlyEndConfig r30 = r29.getShootEnd();
        if (r30 == null) goto L65;
        r5 = r30.getTriggerTime();
    L65:
        long r111 = r5;
        this.d.a().h().c();
        GiftItemInfo r31 = this.d.a().p();
        if (r31 == null) goto L70;
        GiftItemInfo.ShootFlyFlyConfig r32 = r31.getShootFly();
        if (r32 == null) goto L70;
        int r112 = r32.getCount();
    L72:
        if (((Point) r22).x == ((Point) r23).x) goto L74;
    L76:
        boolean r210 = false;
    L77:
        if (r210 == true) goto L83;
        this.r = true;
        if (r20 == false) goto L81;
        Ec();
    L81:
        ViewGroup.LayoutParams r0 = this.k.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
        int r33 = r9 / 2;
        r1.setMarginStart(this.f - r33);
        r1.topMargin = this.g - r33;
        r1.width = r9;
        r1.height = r9;
        this.k.setLayoutParams(r1);
        this.k.A();
        h r34 = this;
        r34.Jc(r112, r26, r11, r17, r9, r10);
    L85:
        r34.Ic(r24, r111, r11, r17, r110, r9, r10, r210, r112);
        return;
    L83:
        if (pc(1) == null) goto L87;
        this.r = true;
        r112 = 1;
        r34 = this;
        goto L85
    L87:
        return;
    L74:
        if (((Point) r22).y != ((Point) r23).y) goto L76;
        r210 = true;
    L70:
        r112 = 0;
    L59:
        r110 = false;
    L53:
        r26 = false;
    L47:
        r20 = false;
    L41:
        r17 = 0;
        goto L42
    L34:
        r14 = false;
    L31:
        r13 = 0;
    L25:
        r11 = 0;
        goto L26
    L17:
        r4 = false;
        goto L18
    L13:
        r3 = w0.d(80.0f);
        goto L14
    L9:
        r2 = w0.d(80.0f);
        goto L10
    }

    private static final void Cc(h r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.q = false;
        r1.c.c(r1.d);
    }

    private final void Ec() {
        double r0 = Math.atan(((double) (this.i - this.g)) / ((double) (this.h - this.f)));
        if (this.h < this.f) goto L5;
        ShootFlySvgaView r2 = this.k;
        float r3 = -1.0f;
    L6:
        r2.setScaleX(r3);
        this.k.setRotation((float) Math.toDegrees(r0));
        return;
    L5:
        r2 = this.k;
        r3 = 1.0f;
        goto L6
    }

    private final void Ic(i r21, long r22, long r24, long r26, boolean r28, int r29, int r30, boolean r31, int r32) {
        GiftItemInfo r1 = r21.a().p();
        int r2 = 0;
        if (r1 == null) goto L7;
        GiftItemInfo.SvgaFlyConfig r3 = r1.getSvgaFlyConfig();
        if (r3 == null) goto L7;
        int r4 = r3.getFlyType();
    L8:
        int r15 = r2 + 1;
        if (r2 >= r32) goto L24;
        long r6 = (r22 + r24) + (((long) r15) * r26);
        ShootFlySvgaView r5 = pc(1);
        if (r5 == null) goto L23;
        r5.setSendToSelf(r31);
        int r8 = this.h;
        int r9 = this.i;
        int r10 = this.f;
        int r11 = this.g;
        com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a r13 = this.c;
        long r16 = r21.a().t();
        GiftItemInfo r7 = r21.a().p();
        if (r7 == null) goto L17;
        GiftItemInfo.SvgaFlyConfig r12 = r7.getSvgaFlyConfig();
        if (r12 == null) goto L17;
        String r14 = r12.getSplitSvga();
    L18:
        if (r14 != null) goto L20;
        r14 = "";
    L21:
        int r17 = r4;
        r5.i0(r29, r30, r6, r8, r9, r10, r11, r28, r13, r17, r16, r14);
        goto L23
    L20:
        Intrinsics.checkNotNullExpressionValue(r14, "result.result.giftInfo?.…lyConfig?.splitSvga ?: \"\"");
    L17:
        r14 = null;
    L23:
        r2 = r15;
        goto L8
    L24:
        return;
    L7:
        r4 = 0;
        goto L8
    }

    private final void Jc(int r17, boolean r18, long r19, long r21, int r23, int r24) {
        int r1 = 0;
    L3:
        int r2 = r1 + 1;
        if (r1 >= r17) goto L11;
        ShootFlySvgaView r4 = pc(2);
        if (r4 == null) goto L16;
        if (r2 != 0) goto L9;
        long r9 = r19;
    L10:
        r4.k0(this.p, r23, r24, r9, this.h, this.i, this.f, this.g, r18);
        r1 = r2;
        goto L3
    L9:
        r9 = ((long) r2) * r21;
        goto L10
    L16:
        return;
    }

    private final void Kc(FacePoint r1, FacePoint r2, int r3, int r4) {
        this.h = ((Point) r2).x + mc(r2, this.d);
        this.i = ((Point) r2).y + mc(r2, this.d);
        this.f = ((Point) r1).x;
        this.g = ((Point) r1).y;
    }

    public static /* synthetic */ void gc(h r0) {
        Cc(r0);
    }

    public static final /* synthetic */ int hc(h r0) {
        return r0.s;
    }

    public static final /* synthetic */ void jc(h r0, int r1, z r2, YYSvgaImageView r3) {
        r0.Ac(r1, r2, r3);
    }

    public static final /* synthetic */ void lc(h r0, int r1) {
        r0.s = r1;
    }

    private final int mc(FacePoint r5, i r6) {
        GiftItemInfo r7 = r6.a().p();
        if (r7 == null) goto L10;
        GiftItemInfo.SvgaFlyConfig r8 = r7.getSvgaFlyConfig();
        if (r8 != null) goto L7;
        return 0;
    L7:
        if (r8.isJitter() == true) goto L9;
        return 0;
    L9:
        return (int) (((Math.random() * ((double) r5.getWidth())) * 0.5d) - (((double) r5.getWidth()) * 0.1d));
    L10:
        return 0;
    }

    private final ShootFlySvgaView pc(int r7) {
        List<ShootFlySvgaView> r0 = this.l.get(Integer.valueOf(r7));
        if (r0 != null) goto L5;
        r0 = new ArrayList();
    L5:
        Iterator<T> r1 = r0.iterator();
    L6:
        int r4 = 1;
        if (r1.hasNext() == false) goto L11;
        Object r2 = r1.next();
        if ((!((ShootFlySvgaView) r2).c0()) == false) goto L6;
    L12:
        ShootFlySvgaView r3 = (ShootFlySvgaView) r2;
        if (r3 == null) goto L15;
        return r3;
    L15:
        if (r7 != 1) goto L17;
        r4 = this.b;
    L22:
        if (r0.size() < r4) goto L25;
        m.l("ShootSvgaFlyMicView", "getFlySvga return size: " + r0.size() + " fly：" + r7 + " maxCount:" + r4, new Object[0]);
        return null;
    L25:
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        ShootFlySvgaView r6 = new ShootFlySvgaView(r5, r7, this);
        r0.add(r6);
        this.l.put(Integer.valueOf(r7), r0);
        addView(r6);
        wc(r6, r7);
        return r6;
    L17:
        if (r7 != 2) goto L22;
        r4 = this.a;
        goto L22
    L11:
        r2 = null;
        goto L12
    }

    private final void qc() {
        int r1 = 0;
        wc(this.k, 0);
        this.k.setDuration(this.t);
        GiftItemInfo r0 = this.d.a().p();
        if (r0 == null) goto L7;
        GiftItemInfo.ShootFlyFlyConfig r2 = r0.getShootFly();
        if (r2 == null) goto L7;
        int r3 = r2.getCount();
    L8:
        int r4 = r1 + 1;
        if (r1 >= l.f(r3, this.a)) goto L11;
        pc(2);
        r1 = r4;
    L11:
        int r5 = r4 + 1;
        if (r4 >= l.f(r3, this.b)) goto L14;
        pc(1);
        r4 = r5;
        goto L11
    L14:
        return;
    L7:
        r3 = 0;
        goto L8
    }

    private final void wc(ShootFlySvgaView r13, int r14) {
        this.s++;
        String r0 = null;
        if (r14 == 0) goto L22;
        if (r14 != 1) goto L6;
        GiftItemInfo r1 = this.d.a().p();
        if (r1 == null) goto L20;
        GiftItemInfo.ShootFlyEndConfig r2 = r1.getShootEnd();
        if (r2 == null) goto L20;
        r0 = r2.getSvga();
    L20:
        if (r0 == null) goto L7;
    L29:
        String r4 = r0;
    L30:
        com.yy.appbase.resource.file.e r3 = new com.yy.appbase.resource.file.e(r4, "", null, -1, null, 16, null);
        ResPersistUtils.m(r13, ResPersistUtils.Dir.GIFT_SVGA, r3, new b(this, r14, r13, r3), this.j);
        return;
    L7:
        r4 = "";
        goto L30
    L6:
        if (r14 != 2) goto L7;
        GiftItemInfo r5 = this.d.a().p();
        if (r5 == null) goto L13;
        GiftItemInfo.ShootFlyFlyConfig r6 = r5.getShootFly();
        if (r6 == null) goto L13;
        r0 = r6.getSvga();
    L13:
        if (r0 != null) goto L29;
    L22:
        GiftItemInfo r7 = this.d.a().p();
        if (r7 == null) goto L27;
        GiftItemInfo.ShootFlyStartConfig r8 = r7.getShootStart();
        if (r8 == null) goto L27;
        r0 = r8.getSvga();
    L27:
        if (r0 != null) goto L29;
        goto L29
    }

    public final void Fc(@NotNull i r3, @NotNull FacePoint r4, @NotNull FacePoint r5) {
        Intrinsics.checkNotNullParameter(r3, "result");
        Intrinsics.checkNotNullParameter(r4, "recvPoint");
        Intrinsics.checkNotNullParameter(r5, "sendPoint");
        if (this.q == false) goto L6;
        m.l("ShootSvgaFlyMicView", "starAnim return isAniming: " + this.q, new Object[0]);
        return;
    L6:
        this.q = true;
        this.r = false;
        this.m = r3;
        this.n = r4;
        this.o = r5;
        u.Z(this.u);
        Bc(r5, r4, r3);
    }

    @NotNull
    public final com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a getCallback() {
        return this.c;
    }

    @NotNull
    public final i getFlyMicInfo() {
        return this.d;
    }

    public final int getMaxEndCount() {
        return this.b;
    }

    public final int getMaxFlyCount() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onDestroy() {
        m.l("ShootSvgaFlyMicView", "onDestroy", new Object[0]);
        Iterator<Map.Entry<Integer, List<ShootFlySvgaView>>> r1 = this.l.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        Iterator<T> r2 = r1.next().getValue().iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        ((ShootFlySvgaView) r2.next()).destroy();
        goto L7
    L9:
        this.q = false;
        u.Z(this.u);
        this.k.destroy();
        this.l.clear();
        removeAllViews();
    }

    public final void setAniming(boolean r1) {
        this.q = r1;
    }

    public final void setFlyMicInfo(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final boolean uc() {
        return this.q;
    }

    public void xc(int r3) {
        u.Z(this.u);
        u.X(this.u, 1500);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.shootflymic.b
    public void z6(int r5, boolean r6) {
        if (this.q == true) goto L5;
    L14:
        if (r5 == 0) goto L18;
        if (r6 == true) goto L17;
        return;
    L17:
        if (r5 == 1) goto L18;
        return;
    L18:
        this.q = false;
        com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a.C2536a.a(this.c, this.d, false, 2, null);
        xc(r5);
        return;
    L5:
        if (this.r == true) goto L14;
        if (this.m == null) goto L13;
        FacePoint r7 = this.o;
        if (r7 == null) goto L13;
        if (this.n == null) goto L13;
        Intrinsics.e(r7);
        FacePoint r8 = this.n;
        Intrinsics.e(r8);
        i r0 = this.m;
        Intrinsics.e(r0);
        Bc(r7, r8, r0);
        return;
    L13:
        this.q = false;
        com.yy.hiyo.wallet.prop.gift.ui.shootflymic.a.C2536a.a(this.c, this.d, false, 2, null);
    }
}
