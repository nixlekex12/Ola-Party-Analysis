package com.yy.hiyo.wallet.prop.gift.ui.mood;

import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.ConfigData;
import com.yy.hiyo.channel.base.bean.PhoneConfigData;
import com.yy.hiyo.channel.base.bean.f0;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class e implements com.yy.hiyo.wallet.prop.gift.ui.mood.a {

    @NotNull
    private final ViewGroup a;

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.event.d b;

    @NotNull
    private final String c;

    @NotNull
    private final Queue<b> d;

    @NotNull
    private final List<k> e;
    private long f;
    private boolean g;
    private int h;
    private long i;
    private long j;
    private int k;

    @NotNull
    private final Runnable l;

    @Nullable
    private MoodEffectViewContainer m;
    private boolean n;

    @NotNull
    private final com.yy.appbase.degrade.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> o;

    public static final class a implements com.yy.appbase.degrade.c<com.yy.hiyo.wallet.base.revenue.gift.bean.d> {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.c
        public void a() {
            e.g(this.a, true);
            e.f(this.a);
        }

        @Override // com.yy.appbase.degrade.c
        public void b() {
            e.g(this.a, false);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ DiscardResult c(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1, float r2, int r3, int r4) {
            return j(r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        @Nullable
        public List<com.yy.hiyo.wallet.base.revenue.gift.bean.d> d(@NotNull List<? extends com.yy.hiyo.wallet.base.revenue.gift.bean.d> r2, float r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "items");
            return com.yy.hiyo.wallet.base.revenue.gift.c.f(r2, r3, r4, r5);
        }

        @Override // com.yy.appbase.degrade.c
        public boolean e() {
            return false;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            return h(r1);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
            i(r1);
        }

        public boolean h(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            return r2.y();
        }

        public void i(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2) {
            Intrinsics.checkNotNullParameter(r2, "item");
            e.d(this.a, r2);
        }

        @NotNull
        public DiscardResult j(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, float r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "item");
            List r6 = com.yy.hiyo.wallet.base.revenue.gift.c.f(e.e(this.a), r3, r4, r5);
            if (r6 == null) goto L5;
            Iterator r7 = r6.iterator();
        L8:
            if (r7.hasNext() == false) goto L11;
            b r8 = (b) r7.next();
            e.e(this.a).remove(r8);
            goto L8
        L11:
            return DiscardResult.DISCARD_ADD_NEW;
        L5:
            return DiscardResult.NONE;
        }
    }

    public e(@NotNull ViewGroup r9, @NotNull com.yy.hiyo.wallet.base.revenue.gift.event.d r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r9, "rootView");
        Intrinsics.checkNotNullParameter(r10, "behavior");
        Intrinsics.checkNotNullParameter(r11, "roomId");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        this.d = new PriorityBlockingQueue();
        this.e = r.r(new k[]{new k(new f(1, 0, 1.0f, 84, 547, false)), new k(new f(2, 30, 0.85f, 58, 511, false)), new k(new f(3, -30, 0.7f, 187, 612, true)), new k(new f(4, -10, 0.85f, 108, 512, true)), new k(new f(5, 16, 0.7f, 81, 479, false)), new k(new f(6, -17, 0.85f, 138, 469, true)), new k(new f(7, 25, 1.0f, 10, 446, false)), new k(new f(8, -25, 1.0f, 163, 532, true)), new k(new f(9, 30, 0.7f, 2, 428, false)), new k(new f(10, -40, 0.7f, 236, 523, true))});
        this.i = -1;
        this.j = -1;
        this.l = new d(this);
        this.n = true;
        this.o = ((com.yy.appbase.degrade.a) ServiceManagerProxy.getService(com.yy.appbase.degrade.a.class)).pd("gift_mood", new a(this));
    }

    public static /* synthetic */ void b(e r0) {
        l(r0);
    }

    public static /* synthetic */ void c(e r0) {
        j(r0);
    }

    public static final /* synthetic */ void d(e r0, com.yy.hiyo.wallet.base.revenue.gift.bean.d r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ Queue e(e r0) {
        return r0.d;
    }

    public static final /* synthetic */ void f(e r0) {
        r0.r();
    }

    public static final /* synthetic */ void g(e r0, boolean r1) {
        r0.n = r1;
    }

    private final void i(com.yy.hiyo.wallet.base.revenue.gift.bean.d r14) {
        Object[] r0 = new Object[4];
        r0[0] = Integer.valueOf(r14.h().e());
        int r2 = 1;
        r0[1] = Integer.valueOf(r14.h().h().size());
        r0[2] = Integer.valueOf(r14.h().c());
        GiftItemInfo r1 = r14.p();
        if (r1 == null) goto L5;
        Integer r3 = Integer.valueOf(r1.showTimes());
    L6:
        r0[3] = r3;
        m.b("FTGiftMood", "addGiftEffect id: %d, revUserInfos: %d, propsCount: %d showTimes:%s", r0);
        GiftItemInfo r4 = r14.p();
        if (r4 == null) goto L9;
        int r5 = r4.showTimes();
    L10:
        int r6 = (int) (r5 * n());
        if (r6 > 0) goto L13;
        r6 = 1;
    L13:
        int r7 = (r14.h().h().size() * r14.h().c()) * r6;
        com.yy.hiyo.wallet.base.revenue.gift.bean.i r8 = r14.o();
        if (r8 == null) goto L16;
        long r9 = r8.e();
    L17:
        if (1 > r7) goto L21;
    L18:
        Queue<b> r10 = this.d;
        int r11 = r14.h().a();
        GiftItemInfo r12 = r14.p();
        Intrinsics.e(r12);
        String r13 = r12.getMoodSvga();
        Intrinsics.checkNotNullExpressionValue(r13, "result.giftInfo!!.moodSvga");
        GiftItemInfo r15 = r14.p();
        Intrinsics.e(r15);
        String r16 = r15.getMoodBgSvga();
        Intrinsics.checkNotNullExpressionValue(r16, "result.giftInfo!!.moodBgSvga");
        r10.add(new b(r14, r9, r11, r13, r16));
        r();
        if (r2 == r7) goto L23;
        r2 = r2 + 1;
        goto L18
    L23:
        return;
    L21:
        return;
    L16:
        r9 = r14.h().l();
        goto L17
    L9:
        r5 = 1;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private static final void j(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g = false;
        r1.r();
    }

    private static final void l(e r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        MoodEffectViewContainer r0 = r3.m;
        if (r0 != null) goto L5;
    L15:
        r3.m = null;
        r3.h = 0;
        return;
    L5:
        if (r0.getParent() == null) goto L15;
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    private final MoodEffectViewContainer m() {
        if (this.m != null) goto L5;
        Context r2 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "rootView.context");
        this.m = new MoodEffectViewContainer(r2, null, 0, 6, null);
        this.a.addView(this.m, new ViewGroup.LayoutParams(w0.i() + w0.d(CrashConfig.DEFAULT_MAX_NO_OF_LINES), -1));
    L5:
        MoodEffectViewContainer r0 = this.m;
        Intrinsics.e(r0);
        return r0;
    }

    private final float n() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_SVGA_INTERVAL_CONFIG);
        if ((r0 instanceof f0) == false) goto L5;
        f0 r1 = (f0) r0;
    L6:
        int r2 = com.yy.base.g.e;
        if (r2 != 1) goto L9;
        if (r1 == null) goto L26;
        ConfigData r3 = r1.a();
        if (r3 == null) goto L26;
        return r3.getLowPhoneMoodDiscard();
    L26:
        return 0.4f;
    L9:
        if (r2 == 2) goto L16;
        if (r1 == null) goto L14;
        ConfigData r4 = r1.a();
        if (r4 == null) goto L14;
        return r4.getHighPhoneMoodDiscard();
    L14:
        return 1.0f;
    L16:
        if (r1 == null) goto L20;
        ConfigData r5 = r1.a();
        if (r5 == null) goto L20;
        return r5.getMiddlePhoneMoodDiscard();
    L20:
        return 0.6f;
    L5:
        r1 = null;
        goto L6
    }

    private final long o() {
        long r0 = this.i;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_SVGA_INTERVAL_CONFIG);
        if ((r1 instanceof f0) == false) goto L8;
        f0 r2 = (f0) r1;
    L9:
        int r3 = com.yy.base.g.e;
        if (r3 != 1) goto L12;
        if (r2 == null) goto L33;
        ConfigData r4 = r2.a();
        if (r4 == null) goto L33;
        PhoneConfigData r5 = r4.getSvgaMood();
        if (r5 == null) goto L33;
        long r6 = r5.getLowPhone();
    L34:
        this.i = r6;
        long r7 = this.i;
        if (r7 > 0) goto L37;
        return 200;
    L37:
        return r7;
    L33:
        r6 = 1000;
        goto L34
    L12:
        if (r3 == 2) goto L20;
        if (r2 == null) goto L19;
        ConfigData r8 = r2.a();
        if (r8 == null) goto L19;
        PhoneConfigData r9 = r8.getSvgaMood();
        if (r9 == null) goto L19;
        r6 = r9.getHighPhone();
    L19:
        r6 = 200;
        goto L34
    L20:
        if (r2 == null) goto L26;
        ConfigData r10 = r2.a();
        if (r10 == null) goto L26;
        PhoneConfigData r11 = r10.getSvgaMood();
        if (r11 == null) goto L26;
        r6 = r11.getMiddlePhone();
    L26:
        r6 = 500;
        goto L34
    L8:
        r2 = null;
        goto L9
    }

    private final long p() {
        long r0 = this.j;
        if (r0 < 0) goto L5;
        return r0;
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.GIFT_SVGA_INTERVAL_CONFIG);
        if ((r1 instanceof f0) == false) goto L8;
        f0 r2 = (f0) r1;
    L9:
        int r3 = com.yy.base.g.e;
        if (r3 != 1) goto L12;
        if (r2 == null) goto L33;
        ConfigData r4 = r2.a();
        if (r4 == null) goto L33;
        PhoneConfigData r5 = r4.getSvgaMood();
        if (r5 == null) goto L33;
        long r6 = r5.getLowPhoneMaxAudioNum();
    L34:
        this.j = r6;
        m.l("FTGiftMood", "getMaxAudioSvgaNum " + this.j, new Object[0]);
        return this.j;
    L33:
        r6 = 1;
        goto L34
    L12:
        if (r3 == 2) goto L20;
        if (r2 == null) goto L19;
        ConfigData r7 = r2.a();
        if (r7 == null) goto L19;
        PhoneConfigData r8 = r7.getSvgaMood();
        if (r8 == null) goto L19;
        r6 = r8.getHighPhoneMaxAudioNum();
    L19:
        r6 = 3;
        goto L34
    L20:
        if (r2 == null) goto L26;
        ConfigData r9 = r2.a();
        if (r9 == null) goto L26;
        PhoneConfigData r10 = r9.getSvgaMood();
        if (r10 == null) goto L26;
        r6 = r10.getMiddlePhoneMaxAudioNum();
    L26:
        r6 = 2;
        goto L34
    L8:
        r2 = null;
        goto L9
    }

    private final int q() {
        int r0 = this.h + 1;
        this.h = r0;
        if (r0 < this.e.size()) goto L6;
        this.h = 0;
    L6:
        return this.h;
    }

    private final void r() {
        boolean r0 = this.n;
        boolean r2 = true;
        if (r0 == true) goto L5;
        m.l("FTGiftMood", "next canAnimate: %b, size: %d", new Object[]{Boolean.valueOf(r0), Integer.valueOf(this.d.size())});
    L5:
        k r4 = null;
        if (this.d.isEmpty() == false) goto L31;
        this.k = 0;
        MoodEffectViewContainer r1 = this.m;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.getChildCount() <= 1) goto L13;
        r2 = false;
    L13:
        if (r2 == true) goto L16;
        r1 = null;
    L16:
        if (r1 != null) goto L18;
        return;
    L18:
        if (r1.getParent() != null) goto L20;
    L28:
        this.h = 0;
        this.m = null;
        return;
    L20:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L28;
        ViewParent r3 = r1.getParent();     // Catch: Exception -> L23
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L23
        ((ViewGroup) r3).removeView(r1);     // Catch: Exception -> L23
    L23:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L28;
        throw e;
    L31:
        if (this.g == false) goto L33;
        return;
    L33:
        long r5 = SystemClock.elapsedRealtime();
        long r7 = r5 - this.f;
        if (r7 <= o()) goto L54;
        int r6 = this.e.size();
        int r8 = 0;
    L36:
        if (r8 >= r6) goto L41;
        k r9 = this.e.get(q());
        if (r9.e() == true) goto L39;
        r8 = r8 + 1;
        goto L36
    L39:
        r4 = r9;
    L41:
        if (r4 == null) goto L63;
        b r10 = this.d.poll();
        if (this.k < p()) goto L45;
        boolean r11 = true;
    L46:
        m.l("FTGiftMood", "startFlyMicAnim " + this.k, new Object[0]);
        if (r10 == null) goto L64;
        r4.i(r10.d());
        r4.h(r5);
        r4.f(r10.c());
        r4.g(false);
        r4.j(r11);
        if (r11 == true) goto L51;
        this.k++;
    L51:
        m().U(r4, this);
        this.f = r5;
        if (this.d.isEmpty() == true) goto L65;
        u.Z(this.l);
        Runnable r12 = this.l;
        long r13 = o();
    L55:
        u.X(r12, r13);
        return;
    L65:
        return;
    L64:
        return;
    L45:
        r11 = false;
        goto L46
    L63:
        return;
    L54:
        this.g = true;
        u.Z(this.l);
        r12 = this.l;
        r13 = o() - r7;
        goto L55
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.mood.a
    public void a(@NotNull k r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "info");
        r1.g(true);
        if (r1.d() == true) goto L5;
        this.k--;
    L5:
        r();
    }

    public void h(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r3) {
        Intrinsics.checkNotNullParameter(r3, "result");
        if (r3.p() != null) goto L6;
        m.d("FTGiftMood", "addGiftEffect result.giftInfo is null", new Object[0]);
        return;
    L6:
        this.o.a(r3, this.d.size());
    }

    public void k() {
        u.Z(this.l);
        this.d.clear();
        this.o.destroy();
        this.k = 0;
        u.W(new c(this));
    }
}
