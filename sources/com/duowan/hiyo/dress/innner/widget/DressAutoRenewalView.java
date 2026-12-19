package com.duowan.hiyo.dress.innner.widget;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.duowan.hiyo.dress.databinding.h;
import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.extension.c;
import com.yy.weight.extensions.k;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.RenewInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressAutoRenewalView extends YYLinearLayout {

    @NotNull
    private final h a;

    @Nullable
    private ItemUiState b;

    @Nullable
    private MallItem c;
    private int d;

    @JvmOverloads
    public DressAutoRenewalView(@NotNull Context r7, @Nullable AttributeSet r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8);
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        h r11 = h.b(r10, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Dre…ewalViewBinding::inflate)");
        this.a = r11;
        setGravity(16);
        k.k(r11.b, 0, new AnonymousClass1(this), 1, null);
        return;
    L5:
        e = move-exception;
        c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r11 = h.b(r12, this);
        goto L7
    }

    private final void B(boolean r2) {
        if (r2 == false) goto L4;
        int r3 = R.drawable.dress_auto_renewal_select;
    L5:
        this.a.b.setSrcAsync(r3);
        return;
    L4:
        r3 = R.drawable.dress_auto_renewal_unselect;
        goto L5
    }

    public static /* synthetic */ void D(DressAutoRenewalView r0, MallItem r1, ItemUiState r2, boolean r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = false;
    L5:
        r0.C(r1, r2, r3);
    }

    private final void E(long r9) {
        String r10 = x0.l(R.string.dress_auto_renewal_off, new Object[]{Long.valueOf(((long) 100) - r9)});
        String r2 = x0.l(R.string.dress_auto_renewal_open_off, new Object[]{r10});
        SpannableStringBuilder r11 = new SpannableStringBuilder(r2);
        Intrinsics.checkNotNullExpressionValue(r2, "text");
        Intrinsics.checkNotNullExpressionValue(r10, "offText");
        int r0 = kotlin.text.h.h0(r2, r10, 0, false, 6, null);
        r11.setSpan(new ForegroundColorSpan(i.e("#FF7800")), r0, r10.length() + r0, 33);
        this.a.c.setText(r11);
    }

    public static final /* synthetic */ ItemUiState r(DressAutoRenewalView r0) {
        return r0.b;
    }

    public static final /* synthetic */ MallItem s(DressAutoRenewalView r0) {
        return r0.c;
    }

    public static final /* synthetic */ void u(DressAutoRenewalView r0, boolean r1) {
        r0.B(r1);
    }

    public final void A(boolean r2) {
        ItemUiState r0 = this.b;
        if (r0 == null) goto L6;
        r0.setOpenAutoRenewal(r2);
    L6:
        B(r2);
    }

    public final void C(@NotNull MallItem r7, @NotNull ItemUiState r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r7, "mallItem");
        Intrinsics.checkNotNullParameter(r8, "itemUiState");
        this.c = r7;
        RenewInfo r10 = r7.getRenewalInfo();
        Long r0 = r10.renew_id;
        Intrinsics.checkNotNullExpressionValue(r0, "data.renew_id");
        if (r0.longValue() > 0) goto L6;
        k.E(this);
        return;
    L6:
        k.Y(this);
        YYImageView r1 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.selectIcon");
        k.Y(r1);
        YYTextView r2 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r2, "vb.tvMsg");
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
        if (r3 == null) goto L27;
        LinearLayout.LayoutParams r4 = (LinearLayout.LayoutParams) r3;
        r4.setMarginStart(0);
        r2.setLayoutParams(r4);
        this.b = r8;
        B(r8.getOpenAutoRenewal());
        this.a.b.setSelected(r8.getOpenAutoRenewal());
        Boolean r11 = r10.first_renew;
        Intrinsics.checkNotNullExpressionValue(r11, "data.first_renew");
        if (r11.booleanValue() == false) goto L14;
        Long r12 = r10.first_discount;
        Intrinsics.checkNotNullExpressionValue(r12, "data.first_discount");
        if (r12.longValue() >= 100) goto L23;
        Long r13 = r10.first_discount;
        Intrinsics.checkNotNullExpressionValue(r13, "data.first_discount");
        E(r13.longValue());
        return;
    L23:
        YYTextView r14 = this.a.c;
        String r15 = x0.k(R.string.dress_auto_renewal_open);
    L24:
        r14.setText(r15);
        return;
    L14:
        Boolean r16 = r10.open;
        Intrinsics.checkNotNullExpressionValue(r16, "data.open");
        if (r16.booleanValue() == false) goto L23;
        if (r9 == false) goto L22;
        YYTextView r17 = this.a.c;
        Intrinsics.checkNotNullExpressionValue(r17, "vb.tvMsg");
        ViewGroup.LayoutParams r18 = r17.getLayoutParams();
        if (r18 == null) goto L21;
        LinearLayout.LayoutParams r19 = (LinearLayout.LayoutParams) r18;
        r19.setMarginStart(w0.d(15));
        r17.setLayoutParams(r19);
        YYImageView r20 = this.a.b;
        Intrinsics.checkNotNullExpressionValue(r20, "vb.selectIcon");
        k.E(r20);
        r14 = this.a.c;
        r15 = x0.k(R.string.dress_auto_renewal_expire);
        goto L24
    L21:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    L22:
        k.E(this);
        return;
    L27:
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    public final int getSource() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setSource(int r1) {
        this.d = r1;
    }

    public final boolean z() {
        if (getVisibility() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        ItemUiState r1 = this.b;
        if (r1 == null) goto L10;
        boolean r2 = r1.getOpenAutoRenewal();
    L11:
        if (r2 == false) goto L13;
        return true;
    L10:
        r2 = false;
    L13:
        return false;
    L5:
        r0 = false;
        goto L6
    }
}
