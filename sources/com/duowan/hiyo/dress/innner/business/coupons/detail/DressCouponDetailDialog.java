package com.duowan.hiyo.dress.innner.business.coupons.detail;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.hiido.c;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class DressCouponDetailDialog implements f {

    @NotNull
    private final DressCouponItem a;

    @NotNull
    private final CharSequence b;

    @Nullable
    private Function0<Unit> c;

    @Nullable
    private Dialog d;

    @Nullable
    private TextView f;

    @Nullable
    private RecyclerView g;

    @Nullable
    private TextView h;

    @Nullable
    private View i;

    @NotNull
    private final j j;

    public DressCouponDetailDialog(@NotNull DressCouponItem r2, @NotNull CharSequence r3) {
        Intrinsics.checkNotNullParameter(r2, "item");
        Intrinsics.checkNotNullParameter(r3, "desc");
        this.a = r2;
        this.b = r3;
        this.j = k.b(DressCouponDetailDialog$adapter$2.INSTANCE);
    }

    public static /* synthetic */ void a(DressCouponDetailDialog r0, DialogInterface r1) {
        c(r0, r1);
    }

    private final me.drakeet.multitype.f b() {
        return (me.drakeet.multitype.f) this.j.getValue();
    }

    private static final void c(DressCouponDetailDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.c;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private final void e() {
        List<CommodityItem> r0 = this.a.getLimitGoods();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.a.getHasLimitCommodity() == true) goto L8;
    L23:
        TextView r1 = this.f;
        if (r1 == null) goto L26;
        com.yy.weight.extensions.k.E(r1);
    L26:
        RecyclerView r2 = this.g;
        if (r2 == null) goto L31;
        com.yy.weight.extensions.k.E(r2);
        return;
    L31:
        return;
    L8:
        if (r0.isEmpty() == true) goto L23;
        TextView r3 = this.f;
        if (r3 == null) goto L12;
        com.yy.weight.extensions.k.Y(r3);
    L12:
        RecyclerView r4 = this.g;
        if (r4 == null) goto L15;
        com.yy.weight.extensions.k.Y(r4);
    L15:
        RecyclerView r5 = this.g;
        if (r5 == null) goto L22;
        r5.setAdapter(b());
        if (r0.size() <= 3) goto L20;
        RecyclerView.m r6 = new GridLayoutManager(r5.getContext(), 2, 0, false);
    L21:
        r5.setLayoutManager(r6);
        goto L22
    L20:
        r6 = new LinearLayoutManager(r5.getContext(), 0, false);
    L22:
        CommonExtensionsKt.s(b(), CommodityItem.class, DressCouponDetailDialog$showLimitGoods$2.INSTANCE);
        b().y(r0);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    public final void d(@Nullable Function0<Unit> r1) {
        this.c = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.v1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        this.d = r9;
        r9.setCancelable(true);
        r9.setCanceledOnTouchOutside(true);
        r9.setContentView(R.layout.layout_dress_coupon_detail_dialog);
        this.f = (TextView) r9.findViewById(R.id.limitGoodsTitle);
        this.g = (RecyclerView) r9.findViewById(R.id.limitGoodsRecycler);
        this.h = (TextView) r9.findViewById(R.id.ruleDesc);
        this.i = r9.findViewById(R.id.btnClose);
        r9.setOnDismissListener(new a(this));
        View r2 = this.i;
        if (r2 == null) goto L7;
        com.yy.weight.extensions.k.k(r2, 0, new AnonymousClass3(r9), 1, null);
    L7:
        String r10 = x0.l(R.string.dress_coupon_detail_rule, new Object[]{this.b});
        TextView r0 = this.h;
        if (r0 == null) goto L11;
        r0.setText(r10);
    L11:
        e();
        c.a.p(this.a.getKey().b());
    }
}
