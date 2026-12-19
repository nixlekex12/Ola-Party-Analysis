package com.duowan.hiyo.furniture.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.duowan.hiyo.furniture.base.model.FurnitureModuleData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.wallet.base.m;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import java.util.Arrays;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import kotlin.k;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class BuyFurnitureTicketDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.duowan.hiyo.furniture.databinding.a a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;
    private final com.duowan.hiyo.furniture.base.c c;

    @NotNull
    private final FurnitureModuleData d;
    private int f;
    private long g;

    @NotNull
    private volatile String h;
    private final m i;

    @NotNull
    private final j j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public BuyFurnitureTicketDialog(@NotNull final Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        super(r6);
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.furniture.databinding.a r0 = com.duowan.hiyo.furniture.databinding.a.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(context, …reTicketBinding::inflate)");
        this.a = r0;
        com.yy.base.event.kvo.helper.a r2 = new com.yy.base.event.kvo.helper.a(this);
        this.b = r2;
        com.duowan.hiyo.furniture.base.c r3 = (com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.furniture.base.c.class);
        this.c = r3;
        FurnitureModuleData r4 = r3.M();
        this.d = r4;
        this.h = "";
        m r5 = (m) ServiceManagerProxy.getService(m.class);
        this.i = r5;
        this.j = k.b(new BuyFurnitureTicketDialog$textWatcher$2(this, r6));
        setContentView(r0.b());
        N();
        r0.b.addTextChangedListener(L());
        r2.d(r5.Sf());
        r2.d(r4);
        YYTextView r7 = r0.f;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.tvCrystal");
        com.yy.weight.extensions.k.H(r7);
        YYEditText r8 = r0.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.etBuyNum");
        com.yy.weight.extensions.k.H(r8);
        YYTextView r9 = r0.d;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.tvButton");
        com.yy.weight.extensions.k.H(r9);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r10 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r0 = com.duowan.hiyo.furniture.databinding.a.c(r10);
        goto L7
    }

    public static final /* synthetic */ int B(BuyFurnitureTicketDialog r0) {
        return r0.f;
    }

    public static final /* synthetic */ FurnitureModuleData C(BuyFurnitureTicketDialog r0) {
        return r0.d;
    }

    public static final /* synthetic */ String D(BuyFurnitureTicketDialog r0) {
        return r0.h;
    }

    public static final /* synthetic */ m E(BuyFurnitureTicketDialog r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean F(BuyFurnitureTicketDialog r0, CharSequence r1) {
        return r0.U(r1);
    }

    public static final /* synthetic */ void H(BuyFurnitureTicketDialog r0, long r1) {
        r0.W(r1);
    }

    public static final /* synthetic */ void I(BuyFurnitureTicketDialog r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void K(BuyFurnitureTicketDialog r0, String r1) {
        r0.h = r1;
    }

    private final BuyFurnitureTicketDialog$textWatcher$2.a L() {
        return (BuyFurnitureTicketDialog$textWatcher$2.a) this.j.getValue();
    }

    private final void N() {
        this.a.c.setOnClickListener(new com.duowan.hiyo.furniture.dialog.a(this));
        this.a.i.setOnClickListener(new b(this));
        this.a.j.setOnClickListener(new c(this));
        this.a.d.setOnClickListener(new d(this));
    }

    private static final void P(BuyFurnitureTicketDialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.dismiss();
        Message r4 = new Message();
        r4.what = com.yy.appbase.a.a;
        Bundle r5 = new Bundle();
        r5.putBoolean("crystal_tab", true);
        r5.putInt("fromType", 1014);
        r4.setData(r5);
        v.r().v(r4);
        com.duowan.hiyo.furniture.base.common.a.a.f();
    }

    private static final void R(BuyFurnitureTicketDialog r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r8.a.b.removeTextChangedListener(r8.L());
        long r0 = p1.X(r8.a.b.getText().toString());
        if (r0 < r8.d.getFurnitureTicketBuyLeft()) goto L7;
        ToastUtils.q(r8.getContext(), x0.l(R.string.toast_limit_ticket, new Object[]{Long.valueOf(r8.d.getFurnitureTicketBuyLimit())}), 0);
    L5:
        r8.a.b.addTextChangedListener(r8.L());
        return;
    L7:
        String r10 = String.valueOf(Math.min(r8.d.getFurnitureTicketBuyLeft(), ((long) 10) + r0));
        long r2 = r8.d.getFurnitureTicketBuyLeft();
        FurnitureModuleData r3 = r8.d;
        if (r2 <= 0) goto L15;
        if (r0 < r3.getFurnitureTicketBuyLeft()) goto L12;
    L19:
        r8.W(p1.X(r8.a.b.getText().toString()));
        goto L5
    L12:
        if (r10.length() > 4) goto L19;
    L18:
        r8.a.b.setText(r10);
        goto L19
    L15:
        if (r0 >= r3.getFurnitureTicketBuyLimit()) goto L19;
        if (r10.length() > 4) goto L19;
        goto L18
    }

    private static final void S(BuyFurnitureTicketDialog r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        r6.a.b.removeTextChangedListener(r6.L());
        long r0 = p1.X(r6.a.b.getText().toString());
        int r8 = (r6.d.getFurnitureTicketBuyLeft() > 0 ? 1 : (r6.d.getFurnitureTicketBuyLeft() == 0 ? 0 : -1));
        r6.V(r0);
        r6.W(p1.X(r6.a.b.getText().toString()));
        r6.a.b.addTextChangedListener(r6.L());
    }

    private static final void T(final BuyFurnitureTicketDialog r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        long r0 = p1.X(r5.a.b.getText().toString());
        if (r0 <= 0) goto L6;
        r5.dismiss();
    L6:
        if (r0 <= r5.d.getFurnitureTicketBuyLeft()) goto L8;
        d0 r7 = d0.a;
        String r8 = x0.k(R.string.tips_furniture_ticket_but_limit);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_…rniture_ticket_but_limit)");
        String r9 = String.format(r8, Arrays.copyOf(new Object[]{Long.valueOf(r5.d.getFurnitureTicketBuyLimit())}, 1));
        Intrinsics.checkNotNullExpressionValue(r9, "format(format, *args)");
        ToastUtils.q(r5.getContext(), r9, 0);
    L10:
        com.duowan.hiyo.furniture.base.common.a.a.c();
        return;
    L8:
        if (r0 <= 0) goto L10;
        r5.c.Kq(r0, new BuyFurnitureTicketDialog$initClick$4$1(r5), new BuyFurnitureTicketDialog$initClick$4$2(r5));
        goto L10
    }

    private final boolean U(CharSequence r7) {
        if (r7 == null) goto L4;
        String r0 = r7.toString();
    L5:
        long r1 = p1.X(r0);
        if (r1 >= 0) goto L8;
        return false;
    L8:
        if (r1 > this.d.getFurnitureTicketBuyLeft()) goto L17;
        if (r7 == null) goto L11;
        int r8 = r7.length();
    L13:
        if (r8 > 4) goto L18;
        return true;
    L18:
        return false;
    L11:
        r8 = 0;
        goto L13
    L17:
        return false;
    L4:
        r0 = null;
        goto L5
    }

    private final void V(long r4) {
        if (r4 < 10) goto L5;
        this.a.b.setText(String.valueOf(r4 - ((long) 10)));
        return;
    L5:
        this.a.b.setText("0");
    }

    private final void W(long r9) {
        long r10 = r9 * this.d.getFurnitureTicketUnitPrice();
        d0 r0 = d0.a;
        String r1 = x0.k(R.string.button_buy_furniture_ticket);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.button_buy_furniture_ticket)");
        String r11 = String.format(r1, Arrays.copyOf(new Object[]{Long.valueOf(r10)}, 1));
        Intrinsics.checkNotNullExpressionValue(r11, "format(format, *args)");
        int r2 = kotlin.text.h.h0(r11, "[image]", 0, false, 6, null);
        SpannableStringBuilder r3 = new SpannableStringBuilder(r11);
        Drawable r12 = x0.e(R.drawable.icon_me_crystal);
        float r4 = 18;
        r12.setBounds(0, 0, w0.d(r4), w0.d(r4));
        r3.setSpan(new com.yy.weight.span.h(r12, 2, 0.0f), r2, r2 + 7, 1);
        this.a.d.setText(r3);
    }

    private final void Y() {
        long r0 = this.g - this.d.getFurnitureTicketNum();
        if (this.g > 0) goto L5;
    L7:
        this.a.b.setText("10");
        return;
    L5:
        if (r0 <= 0) goto L7;
        String r1 = String.valueOf(Math.min(this.d.getFurnitureTicketBuyLeft(), r0));
        this.a.b.setText(r1);
    }

    private final void Z() {
        long r0 = this.g;
        YYTextView r1 = this.a.g;
        d0 r2 = d0.a;
        if (r0 <= 0) goto L5;
        String r3 = x0.k(R.string.tips_next_lv_ticket);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_next_lv_ticket)");
        String r4 = String.format(r3, Arrays.copyOf(new Object[]{Long.valueOf(this.g)}, 1));
    L6:
        Intrinsics.checkNotNullExpressionValue(r4, "format(format, *args)");
        r1.setText(r4);
        return;
    L5:
        String r5 = x0.k(R.string.tips_furniture_ticket_left);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.tips_furniture_ticket_left)");
        r4 = String.format(r5, Arrays.copyOf(new Object[]{Long.valueOf(this.d.getFurnitureTicketBuyLeft())}, 1));
        goto L6
    }

    public static /* synthetic */ void p(BuyFurnitureTicketDialog r0, View r1) {
        T(r0, r1);
    }

    public static /* synthetic */ void r(BuyFurnitureTicketDialog r0, View r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void s(BuyFurnitureTicketDialog r0, View r1) {
        S(r0, r1);
    }

    public static /* synthetic */ void v(BuyFurnitureTicketDialog r0, View r1) {
        R(r0, r1);
    }

    public static final /* synthetic */ com.duowan.hiyo.furniture.databinding.a z(BuyFurnitureTicketDialog r0) {
        return r0.a;
    }

    public final void X(long r1) {
        this.g = r1;
        Z();
        Y();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.b.a();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.YYDialog.b, android.app.Dialog
    public void show() {
        super.show();
        Window r0 = getWindow();
        Intrinsics.e(r0);
        WindowManager.LayoutParams r1 = r0.getAttributes();
        r1.gravity = 80;
        r1.width = -1;
        r1.height = -2;
        Window r2 = getWindow();
        if (r2 == null) goto L7;
        View r3 = r2.getDecorView();
        if (r3 == null) goto L7;
        r3.setPadding(0, 0, 0, 0);
    L7:
        Window r4 = getWindow();
        if (r4 == null) goto L11;
        r4.setAttributes(r1);
    L11:
        com.duowan.hiyo.furniture.base.common.a.a.d();
    }

    @KvoMethodAnnotation(name = "kvo_crystal_amount", sourceClass = BalanceKvoInfo.class, thread = 1)
    public final void updateBalance(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        BalanceKvoInfo r6 = ((m) ServiceManagerProxy.getService(m.class)).Sf();
        com.yy.base.logger.m.l("BuyFurnitureTicketDialog", "updateBalance:" + r6.getCrystalAmount(), new Object[0]);
        this.a.f.setText(String.valueOf(s0.a.c(r6.getCrystalAmount())));
    }

    @KvoMethodAnnotation(name = "kvo_furniture_ticket_buy_available_num", sourceClass = FurnitureModuleData.class, thread = 1)
    public final void updateLeft(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        Object r6 = r5.o();
        Intrinsics.e(r6);
        long r0 = ((Number) r6).longValue();
        Y();
        this.h = String.valueOf(l.g(r0, 10));
        Z();
    }
}
