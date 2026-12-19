package com.duowan.hiyo.dress.innner.business.paint.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import com.duowan.hiyo.dress.innner.business.paint.ui.widget.PaletteUnlockBtn;
import com.duowan.hiyo.dress.innner.business.shopcart.data.CartItem;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MakeupModuleData;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.p;
import com.duowan.hiyo.dress.innner.widget.DressAutoRenewalView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.i;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.g;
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
public final class e extends com.yy.framework.core.ui.dialog.frame.b<com.duowan.hiyo.dress.databinding.e> {

    @Nullable
    private com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a n;

    @Nullable
    private i o;

    @SourceDebugExtension
    public static final class a extends com.yy.framework.core.ui.dialog.frame.b.a<e, com.duowan.hiyo.dress.databinding.e> {

        @NotNull
        private final Context l;

        @Nullable
        private com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a m;

        @NotNull
        private final ItemUiState n;

        /* JADX INFO: renamed from: com.duowan.hiyo.dress.innner.business.paint.ui.dialog.e$a$a, reason: collision with other inner class name */
        public static final class C0278a implements com.yy.appbase.callback.b<Integer> {
            final /* synthetic */ e a;

            C0278a(e r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@Nullable Integer r1, @NotNull Object... r2) {
                Intrinsics.checkNotNullParameter(r2, "ext");
                this.a.g();
            }
        }

        public static final class b implements com.yy.appbase.callback.b<Integer> {
            final /* synthetic */ e a;

            b(e r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@Nullable Integer r1, @NotNull Object... r2) {
                Intrinsics.checkNotNullParameter(r2, "ext");
                this.a.g();
            }
        }

        public a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super(r2);
            this.l = r2;
            this.n = new ItemUiState();
        }

        public static /* synthetic */ void l(MallItem r0, a r1, e r2, View r3) {
            o(r0, r1, r2, r3);
        }

        public static /* synthetic */ void m(MallItem r0, a r1, e r2, View r3) {
            p(r0, r1, r2, r3);
        }

        private static final void o(MallItem r11, a r12, e r13, View r14) {
            Intrinsics.checkNotNullParameter(r12, "this$0");
            Intrinsics.checkNotNullParameter(r13, "$dialog");
            if (r11 == null) goto L16;
            ItemUiState r15 = r12.n;
            PriceItem r0 = (PriceItem) r.k0(r11.getPriceList(), 0);
            if (r0 == null) goto L7;
            Long r1 = r0.id;
        L9:
            if (r1 != null) goto L11;
            long r3 = 0;
        L12:
            r15.setSelectPrice(r3);
            com.duowan.hiyo.dress.innner.service.c r6 = r11.getKey();
            SelectState r8 = new SelectState();
            r8.setSelected(true);
            Unit r16 = Unit.a;
            CartItem r17 = new CartItem(r6, 0L, r8, r11, r12.n);
            com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a r18 = r12.m;
            if (r18 == null) goto L17;
            r18.b(r17, new C0278a(r13));
            return;
        L17:
            return;
        L11:
            Intrinsics.checkNotNullExpressionValue(r1, "item.priceList.getOrNull(0)?.id ?: 0");
            r3 = r1.longValue();
            goto L12
        L7:
            r1 = null;
            goto L9
        }

        private static final void p(MallItem r12, a r13, e r14, View r15) {
            Intrinsics.checkNotNullParameter(r13, "this$0");
            Intrinsics.checkNotNullParameter(r14, "$dialog");
            if (r12 == null) goto L16;
            ItemUiState r16 = r13.n;
            PriceItem r0 = (PriceItem) r.k0(r12.getPriceList(), 1);
            if (r0 == null) goto L7;
            Long r1 = r0.id;
        L9:
            if (r1 != null) goto L11;
            long r4 = 0;
        L12:
            r16.setSelectPrice(r4);
            com.duowan.hiyo.dress.innner.service.c r7 = r12.getKey();
            SelectState r9 = new SelectState();
            r9.setSelected(true);
            Unit r17 = Unit.a;
            CartItem r18 = new CartItem(r7, 0L, r9, r12, r13.n);
            com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a r19 = r13.m;
            if (r19 == null) goto L17;
            r19.a(r18, new b(r14));
            return;
        L17:
            return;
        L11:
            Intrinsics.checkNotNullExpressionValue(r1, "item.priceList.getOrNull(1)?.id ?: 0");
            r4 = r1.longValue();
            goto L12
        L7:
            r1 = null;
            goto L9
        }

        @Override // com.yy.framework.core.ui.dialog.frame.b.a
        public /* bridge */ /* synthetic */ e a() {
            return n();
        }

        @NotNull
        public e n() {
            final e r1 = new e();
            e(-2);
            j(R.style.normal_yydialog);
            d(17);
            Unit r4 = null;
            com.duowan.hiyo.dress.databinding.e r3 = com.duowan.hiyo.dress.databinding.e.c(LayoutInflater.from(this.l), null, false);
            Intrinsics.checkNotNullExpressionValue(r3, "inflate(\n               …, false\n                )");
            final MallItem r6 = ((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getMallItem();
            if (((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getUnlock() == true) goto L5;
            PaletteUnlockBtn r0 = r3.c;
            Intrinsics.checkNotNullExpressionValue(r0, "vb.btnLongBuy");
            k.E(r0);
            PaletteUnlockBtn r2 = r3.d;
            Intrinsics.checkNotNullExpressionValue(r2, "vb.btnShortBuy");
            k.E(r2);
        L22:
            q(r1, r3);
            return r1;
        L5:
            MakeupModuleData r7 = ((p) ServiceManagerProxy.getService(p.class)).a();
            PriceItem r5 = (PriceItem) r.k0(r7.getPaletteInfo().getPriceList(), 0);
            if (r5 == null) goto L8;
            r3.d.r3(r6, r5, this.n);
        L8:
            PriceItem r8 = (PriceItem) r.k0(((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getPriceList(), 1);
            if (r8 == null) goto L11;
            r3.c.r3(r6, r8, this.n);
        L11:
            MallItem r9 = r7.getPaletteInfo().getMallItem();
            if (r9 == null) goto L19;
            RenewInfo r10 = r9.getRenewalInfo();
            if (r10 == null) goto L19;
            Long r11 = r10.renew_id;
            Intrinsics.checkNotNullExpressionValue(r11, "it.renew_id");
            if (r11.longValue() <= 0) goto L18;
            r3.b.setSource(-2);
            DressAutoRenewalView r12 = r3.b;
            MallItem r13 = r7.getPaletteInfo().getMallItem();
            Intrinsics.e(r13);
            r12.C(r13, this.n, true);
        L18:
            r4 = Unit.a;
        L19:
            if (r4 != null) goto L21;
            DressAutoRenewalView r14 = r3.b;
            Intrinsics.checkNotNullExpressionValue(r14, "vb.autoRenewal");
            k.E(r14);
        L21:
            r3.d.setOnClickListener(new c(r6, this, r1));
            r3.c.setOnClickListener(new d(r6, this, r1));
            goto L22
        }

        protected void q(@NotNull e r2, @NotNull com.duowan.hiyo.dress.databinding.e r3) {
            Intrinsics.checkNotNullParameter(r2, "dialog");
            Intrinsics.checkNotNullParameter(r3, "layout");
            super.b(r2, r3);
            e.z(r2, this.m);
        }

        @NotNull
        public final a r(@NotNull com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            this.m = r2;
            return this;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ e b;

        public b(long r1, e r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if ((this.a - SystemClock.elapsedRealtime()) > 0) goto L7;
            ((p) ServiceManagerProxy.getService(p.class)).LL();
            i r0 = e.y(this.b);
            if (r0 == null) goto L15;
            r0.stop();
            return;
        L15:
            return;
        L7:
            com.duowan.hiyo.dress.databinding.e r1 = e.x(this.b);
            if (r1 == null) goto L10;
            YYTextView r2 = r1.g;
        L11:
            if (r2 == null) goto L17;
            r2.setText(s1.d((this.a - SystemClock.elapsedRealtime()) / ((long) 1000)));
            return;
        L17:
            return;
        L10:
            r2 = null;
            goto L11
        }
    }

    public e() {
        super(g.F1);
    }

    private static final void A(Dialog r0, View r1) {
        r0.dismiss();
    }

    private final void B(long r10) {
        long r3 = 1000;
        long r0 = s1.f.a(r10 - (s1.l() / r3));
        if (r0 < 1) goto L11;
        com.duowan.hiyo.dress.databinding.e r11 = h();
        if (r11 == null) goto L7;
        YYTextView r12 = r11.g;
    L8:
        if (r12 == null) goto L20;
        r12.setText(x0.l(R.string.palette_dialog_countdown, new Object[]{Long.valueOf(r0)}));
        return;
    L20:
        return;
    L7:
        r12 = null;
        goto L8
    L11:
        i r1 = this.o;
        if (r1 == null) goto L14;
        r1.stop();
    L14:
        b r13 = new b(SystemClock.elapsedRealtime() + ((r10 - (s1.l() / r3)) * r3), this);
        this.o = u.j(r13, 1000, true);
        r13.run();
        i r14 = this.o;
        if (r14 == null) goto L19;
        r14.start();
        return;
    }

    public static /* synthetic */ void w(Dialog r0, View r1) {
        A(r0, r1);
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.databinding.e x(e r0) {
        return r0.h();
    }

    public static final /* synthetic */ i y(e r0) {
        return r0.o;
    }

    public static final /* synthetic */ void z(e r0, com.duowan.hiyo.dress.innner.business.paint.ui.dialog.a r1) {
        r0.n = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b, com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r6) {
        super.init(r6);
        if (r6 != null) goto L5;
        return;
    L5:
        r6.setCanceledOnTouchOutside(false);
        r6.setCancelable(false);
        com.duowan.hiyo.dress.databinding.e r2 = h();
        if (r2 == null) goto L8;
        r2.f.setOnClickListener(new com.duowan.hiyo.dress.innner.business.paint.ui.dialog.b(r6));
    L8:
        PriceItem r7 = (PriceItem) r.k0(((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getPriceList(), 0);
        if (r7 == null) goto L17;
        List<Long> r8 = r7.flags;
        Intrinsics.checkNotNullExpressionValue(r8, "it.flags");
        Long r9 = (Long) r.k0(r8, 0);
        if (r9 == null) goto L17;
        long r3 = r9.longValue();
        com.duowan.hiyo.dress.databinding.e r10 = h();
        if (r10 == null) goto L17;
        PaletteUnlockBtn r11 = r10.d;
        if (r11 == null) goto L17;
        r11.setLabel(r3);
    L17:
        PriceItem r12 = (PriceItem) r.k0(((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getPriceList(), 1);
        if (r12 == null) goto L26;
        List<Long> r13 = r12.flags;
        Intrinsics.checkNotNullExpressionValue(r13, "it.flags");
        Long r14 = (Long) r.k0(r13, 0);
        if (r14 == null) goto L26;
        long r1 = r14.longValue();
        com.duowan.hiyo.dress.databinding.e r15 = h();
        if (r15 == null) goto L26;
        PaletteUnlockBtn r16 = r15.c;
        if (r16 == null) goto L26;
        r16.setLabel(r1);
    L26:
        B(((p) ServiceManagerProxy.getService(p.class)).a().getPaletteInfo().getExpireTime());
    }

    @Override // com.yy.framework.core.ui.dialog.frame.b
    public void l() {
    }
}
