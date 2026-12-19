package com.duowan.hiyo.dress.innner.business.paint.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.duowan.hiyo.dress.databinding.s1;
import com.duowan.hiyo.dress.innner.business.paint.ui.widget.PaletteUnlockBtnPanel;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MakeupModuleData;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.PaletteInfo;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.p;
import com.duowan.hiyo.dress.innner.widget.DressAutoRenewalView;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.PriceItem;
import net.ihago.money.api.dressup.RenewInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class i extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final MallBaseItem a;

    @NotNull
    private final String b;

    @NotNull
    private final s1 c;

    @NotNull
    private final com.duowan.hiyo.dress.innner.business.paint.e d;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.paint.ui.a f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @Nullable
    private com.yy.base.taskexecutor.i h;

    @NotNull
    private final ItemUiState i;

    public static final class a implements com.yy.weight.tablayout.e {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r1) {
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r2) {
            i.D(this.a).d(r2);
        }
    }

    public static final class b implements com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a
        public void a(@NotNull CartItem r3, @NotNull com.yy.appbase.callback.b<Integer> r4) {
            Intrinsics.checkNotNullParameter(r3, "item");
            Intrinsics.checkNotNullParameter(r4, "callback");
            com.duowan.hiyo.dress.innner.business.paint.ui.a r0 = this.a.F();
            if (r0 == null) goto L6;
            r0.p(r3, r4, "2");
            return;
        }

        @Override // com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a
        public void b(@NotNull CartItem r3, @NotNull com.yy.appbase.callback.b<Integer> r4) {
            Intrinsics.checkNotNullParameter(r3, "item");
            Intrinsics.checkNotNullParameter(r4, "callback");
            com.duowan.hiyo.dress.innner.business.paint.ui.a r0 = this.a.F();
            if (r0 == null) goto L6;
            r0.q(r3, r4, "2");
            return;
        }
    }

    public i(@NotNull Context r3, @NotNull MallBaseItem r4, @NotNull com.duowan.hiyo.dress.innner.business.paint.c r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "item");
        Intrinsics.checkNotNullParameter(r5, "behavior");
        super(r3, R.style.normal_yydialog);
        this.a = r4;
        this.b = "FTPalette_PalettePanel";
        LayoutInflater r6 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        s1 r7 = s1.c(r6);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …aintPageBinding::inflate)");
        this.c = r7;
        this.d = new com.duowan.hiyo.dress.innner.business.paint.e(r3, this.a, r5);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        this.i = new ItemUiState();
        H();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r8 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = s1.c(r8);
        goto L7
    }

    public static /* synthetic */ void B(i r0, View r1) {
        S(r0, r1);
    }

    public static /* synthetic */ void C(i r0, View r1) {
        L(r0, r1);
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.innner.business.paint.e D(i r0) {
        return r0.d;
    }

    private final void H() {
        setContentView(this.c.b());
        Window r0 = getWindow();
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r1 = r0.getAttributes();
    L6:
        if (r1 == null) goto L8;
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -2;
        r1.dimAmount = 0.0f;
    L8:
        if (r0 == null) goto L10;
        r0.setAttributes(r1);
        r0.getDecorView().setPadding(0, 0, 0, 0);
        r0.setWindowAnimations(R.style.bottom_dialog_anim);
        r0.setBackgroundDrawableResource(R.color.transparent);
    L10:
        setOnDismissListener(new com.duowan.hiyo.dress.innner.business.paint.ui.b(this));
        this.c.n.setAdapter(this.d);
        CommodityItem r2 = this.a.getCommodityItem();
        if (r2 == null) goto L15;
        List<com.duowan.hiyo.virtualmall.resource.c> r3 = r2.getMakeupExtendList();
        if (r3 == null) goto L15;
        this.d.e(r3);
        this.d.d(this.c.n.getCurrentItem());
    L15:
        this.c.k.setOnTabSelectListener(new a(this));
        s1 r4 = this.c;
        r4.k.setViewPager(r4.n);
        this.c.g.setOnClickListener(new c(this));
        this.c.i.setOnClickListener(new d(this));
        this.c.d.setOnClickListener(new e(this));
        T();
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void I(i r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.duowan.hiyo.dress.innner.business.paint.ui.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.m();
        return;
    }

    private static final void K(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.V();
        com.duowan.hiyo.dress.innner.business.paint.ui.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.o();
        return;
    }

    private static final void L(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.duowan.hiyo.dress.innner.business.paint.ui.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    private static final void N(i r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.duowan.hiyo.dress.innner.business.paint.ui.a r2 = r0.f;
        if (r2 == null) goto L6;
        r2.n();
        return;
    }

    private final void P(boolean r14) {
        if (r14 == false) goto L5;
        YYTextView r15 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r15, "viewBinding.btnConfirm");
        k.Y(r15);
        YYTextView r16 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r16, "viewBinding.btnRenewal");
        k.Y(r16);
        PaletteUnlockBtnPanel r17 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r17, "viewBinding.btnShortBuy");
        k.E(r17);
        DressAutoRenewalView r18 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r18, "viewBinding.autoRenewal");
        k.E(r18);
        PaletteUnlockBtnPanel r19 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r19, "viewBinding.btnLongBuy");
        k.E(r19);
        YYTextView r110 = this.c.m;
        Intrinsics.checkNotNullExpressionValue(r110, "viewBinding.tvPaletteCountdown");
        k.Y(r110);
        W(((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getExpireTime());
        return;
    L5:
        YYTextView r111 = this.c.d;
        Intrinsics.checkNotNullExpressionValue(r111, "viewBinding.btnConfirm");
        k.E(r111);
        YYTextView r112 = this.c.g;
        Intrinsics.checkNotNullExpressionValue(r112, "viewBinding.btnRenewal");
        k.E(r112);
        PaletteUnlockBtnPanel r113 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r113, "viewBinding.btnShortBuy");
        k.Y(r113);
        PaletteUnlockBtnPanel r114 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r114, "viewBinding.btnLongBuy");
        k.Y(r114);
        YYTextView r115 = this.c.m;
        Intrinsics.checkNotNullExpressionValue(r115, "viewBinding.tvPaletteCountdown");
        k.E(r115);
        MakeupModuleData r116 = ((p) ServiceManagerProxy.getService(p.class)).a();
        Y(r116.getPaletteInfo().getPriceList());
        this.c.h.setOnClickListener(new f(this));
        this.c.f.setOnClickListener(new g(this));
        MallItem r0 = r116.getPaletteInfo().getMallItem();
        if (r0 == null) goto L13;
        RenewInfo r1 = r0.getRenewalInfo();
        if (r1 == null) goto L13;
        Long r2 = r1.renew_id;
        Intrinsics.checkNotNullExpressionValue(r2, "it.renew_id");
        if (r2.longValue() <= 0) goto L12;
        this.c.b.setSource(-1);
        DressAutoRenewalView r7 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r7, "viewBinding.autoRenewal");
        MallItem r8 = r116.getPaletteInfo().getMallItem();
        Intrinsics.e(r8);
        DressAutoRenewalView.D(r7, r8, this.i, false, 4, null);
    L12:
        Unit r117 = Unit.a;
    L14:
        if (r117 != null) goto L18;
        DressAutoRenewalView r118 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r118, "viewBinding.autoRenewal");
        k.E(r118);
        return;
    L18:
        return;
    L13:
        r117 = null;
        goto L14
    }

    private static final void R(i r14, View r15) {
        Intrinsics.checkNotNullParameter(r14, "this$0");
        if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getMallItem() != null) goto L5;
        m.d(r14.b, "onPaletteLockChange mallItem is null", new Object[0]);
    L5:
        MallItem r6 = ((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getMallItem();
        if (r6 == null) goto L19;
        ItemUiState r16 = r14.i;
        PriceItem r0 = (PriceItem) r.k0(r6.getPriceList(), 0);
        if (r0 == null) goto L10;
        Long r1 = r0.id;
    L12:
        if (r1 != null) goto L14;
        long r3 = 0;
    L15:
        r16.setSelectPrice(r3);
        com.duowan.hiyo.dress.innner.service.c r4 = r14.a.getKey();
        SelectState r5 = new SelectState();
        r5.setSelected(true);
        Unit r17 = Unit.a;
        CartItem r9 = new CartItem(r4, 0L, r5, r6, r14.i);
        com.duowan.hiyo.dress.innner.business.paint.ui.a r8 = r14.f;
        if (r8 == null) goto L20;
        com.duowan.hiyo.dress.innner.business.paint.ui.a.C0277a.b(r8, r9, null, "1", 2, null);
        return;
    L20:
        return;
    L14:
        Intrinsics.checkNotNullExpressionValue(r1, "it.priceList.getOrNull(0)?.id ?: 0");
        r3 = r1.longValue();
        goto L15
    L10:
        r1 = null;
        goto L12
    }

    private static final void S(i r12, View r13) {
        Intrinsics.checkNotNullParameter(r12, "this$0");
        if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getMallItem() != null) goto L5;
        m.d(r12.b, "onPaletteLockChange mallItem is null", new Object[0]);
    L5:
        MallItem r4 = ((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getMallItem();
        if (r4 == null) goto L19;
        ItemUiState r14 = r12.i;
        PriceItem r0 = (PriceItem) r.k0(r4.getPriceList(), 1);
        if (r0 == null) goto L10;
        Long r1 = r0.id;
    L12:
        if (r1 != null) goto L14;
        long r5 = 0;
    L15:
        r14.setSelectPrice(r5);
        com.duowan.hiyo.dress.innner.service.c r15 = r12.a.getKey();
        SelectState r3 = new SelectState();
        r3.setSelected(true);
        Unit r2 = Unit.a;
        CartItem r7 = new CartItem(r15, 0L, r3, r4, r12.i);
        com.duowan.hiyo.dress.innner.business.paint.ui.a r6 = r12.f;
        if (r6 == null) goto L20;
        com.duowan.hiyo.dress.innner.business.paint.ui.a.C0277a.a(r6, r7, null, "1", 2, null);
        return;
    L20:
        return;
    L14:
        Intrinsics.checkNotNullExpressionValue(r1, "it.priceList.getOrNull(1)?.id ?: 0");
        r5 = r1.longValue();
        goto L15
    L10:
        r1 = null;
        goto L12
    }

    private final void V() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        new com.duowan.hiyo.dress.innner.business.paint.ui.dialog.e.a(r1).r(new b(this)).j(R.style.normal_yydialog).k(R.style.bottom_dialog_anim).h(false).a().v();
    }

    private final void W(long r10) {
        long r3 = 1000;
        long r0 = com.yy.base.utils.s1.f.a(r10 - (com.yy.base.utils.s1.l() / r3));
        com.yy.base.taskexecutor.i r5 = this.h;
        if (r5 == null) goto L6;
        r5.stop();
    L6:
        if (r0 < 1) goto L8;
        this.c.m.setText(x0.l(R.string.palette_countdown, new Object[]{Long.valueOf(r0)}));
        return;
    L8:
        final long r1 = SystemClock.elapsedRealtime() + ((r10 - (com.yy.base.utils.s1.l() / r3)) * r3);
        Runnable r11 = new h(r1, this);
        this.h = u.j(r11, 1000, true);
        r11.run();
        com.yy.base.taskexecutor.i r12 = this.h;
        if (r12 == null) goto L13;
        r12.start();
        return;
    }

    private static final void X(long r5, i r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if ((r5 - SystemClock.elapsedRealtime()) > 0) goto L7;
        ((p) ServiceManagerProxy.getService(p.class)).LL();
        com.yy.base.taskexecutor.i r6 = r7.h;
        if (r6 == null) goto L9;
        r6.stop();
        return;
    L9:
        return;
    L7:
        r7.c.m.setText(x0.l(R.string.palette_countdown_second, new Object[]{com.yy.base.utils.s1.d((r5 - SystemClock.elapsedRealtime()) / ((long) 1000))}));
    }

    private final void Y(List<PriceItem> r8) {
        MakeupModuleData r0 = ((p) ServiceManagerProxy.getService(p.class)).a();
        if (r8 == null) goto L9;
        PriceItem r3 = (PriceItem) r.k0(r8, 0);
        if (r3 == null) goto L9;
        this.c.h.r3(r0.getPaletteInfo().getMallItem(), r3, this.i);
        List<Long> r4 = r3.flags;
        Intrinsics.checkNotNullExpressionValue(r4, "it.flags");
        Long r5 = (Long) r.k0(r4, 0);
        if (r5 == null) goto L9;
        long r6 = r5.longValue();
        this.c.h.setLabel(r6);
    L9:
        if (r8 == null) goto L16;
        PriceItem r9 = (PriceItem) r.k0(r8, 1);
        if (r9 == null) goto L17;
        this.c.f.r3(r0.getPaletteInfo().getMallItem(), r9, this.i);
        List<Long> r10 = r9.flags;
        Intrinsics.checkNotNullExpressionValue(r10, "it.flags");
        Long r11 = (Long) r.k0(r10, 0);
        if (r11 == null) goto L18;
        long r1 = r11.longValue();
        this.c.f.setLabel(r1);
        return;
    L18:
        return;
    L17:
        return;
    }

    @KvoMethodAnnotation(name = "expireTime", sourceClass = PaletteInfo.class, thread = 1)
    private final void onPaletteExpireTimeChange(com.yy.base.event.kvo.b r4) {
        Long r5 = (Long) r4.o();
        m.l(this.b, "onPaletteExpireTimeChange expireTime:" + r5, new Object[0]);
        if (r5 == null) goto L6;
        r5.longValue();
        W(r5.longValue());
        return;
    }

    @KvoMethodAnnotation(name = "unlock", sourceClass = PaletteInfo.class, thread = 1)
    private final void onPaletteLockStateChange(com.yy.base.event.kvo.b r4) {
        Boolean r5 = (Boolean) r4.o();
        m.l(this.b, "onPaletteLockStateChange unlock:" + r5, new Object[0]);
        if (r5 == null) goto L6;
        r5.booleanValue();
        P(r5.booleanValue());
        return;
    }

    @KvoMethodAnnotation(name = "priceList", sourceClass = PaletteInfo.class, thread = 1)
    private final void onPriceListChange(com.yy.base.event.kvo.b r2) {
        List<PriceItem> r3 = (List) r2.o();
        if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getUnlock() == false) goto L6;
        PaletteUnlockBtnPanel r4 = this.c.f;
        Intrinsics.checkNotNullExpressionValue(r4, "viewBinding.btnLongBuy");
        k.E(r4);
        PaletteUnlockBtnPanel r5 = this.c.h;
        Intrinsics.checkNotNullExpressionValue(r5, "viewBinding.btnShortBuy");
        k.E(r5);
        DressAutoRenewalView r6 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r6, "viewBinding.autoRenewal");
        k.E(r6);
        return;
    L6:
        Y(r3);
    }

    public static /* synthetic */ void p(i r0, DialogInterface r1) {
        I(r0, r1);
    }

    public static /* synthetic */ void r(i r0, View r1) {
        R(r0, r1);
    }

    public static /* synthetic */ void s(i r0, View r1) {
        N(r0, r1);
    }

    public static /* synthetic */ void v(i r0, View r1) {
        K(r0, r1);
    }

    public static /* synthetic */ void z(long r0, i r2) {
        X(r0, r2);
    }

    @Nullable
    public final com.duowan.hiyo.virtualmall.resource.c E() {
        return this.d.b(this.c.n.getCurrentItem());
    L4:
        return null;
    }

    @Nullable
    public final com.duowan.hiyo.dress.innner.business.paint.ui.a F() {
        return this.f;
    }

    public final void T() {
        this.g.d(((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo());
    }

    public final void U(@Nullable com.duowan.hiyo.dress.innner.business.paint.ui.a r1) {
        this.f = r1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.base.taskexecutor.i r0 = this.h;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }
}
