package com.duowan.hiyo.dress.innner.business.coupons.select;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressCouponSelectDialog implements f {

    @NotNull
    private final DressCouponSelectData a;
    private final int b;

    @Nullable
    private Function1<? super d, Unit> c;

    @Nullable
    private RecyclerView d;

    @Nullable
    private ViewGroup f;

    @NotNull
    private me.drakeet.multitype.f g;

    @Nullable
    private d h;

    @NotNull
    private final Function1<d, Unit> i;

    public DressCouponSelectDialog(@NotNull DressCouponSelectData r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "cartData");
        this.a = r2;
        this.b = r3;
        this.g = new me.drakeet.multitype.f();
        this.i = new DressCouponSelectDialog$holderListener$1(this);
    }

    public static /* synthetic */ void a(DressCouponSelectDialog r0, DialogInterface r1) {
        h(r0, r1);
    }

    public static final /* synthetic */ void b(DressCouponSelectDialog r0, d r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ DressCouponSelectData c(DressCouponSelectDialog r0) {
        return r0.a;
    }

    public static final /* synthetic */ Function1 d(DressCouponSelectDialog r0) {
        return r0.i;
    }

    public static final /* synthetic */ d e(DressCouponSelectDialog r0) {
        return r0.h;
    }

    public static final /* synthetic */ int f(DressCouponSelectDialog r0) {
        return r0.b;
    }

    private final void g(d r5) {
        if ((r5 instanceof b) == false) goto L8;
        if (((b) r5).d() == true) goto L8;
        return;
    L8:
        if (r5.a().getSelected() == false) goto L10;
        return;
    L10:
        Iterator<T> r0 = this.a.getShowItems().iterator();
    L12:
        if (r0.hasNext() == false) goto L16;
        d r1 = (d) r0.next();
        if (r1.a().getSelected() == false) goto L12;
        r1.a().setSelected(false);
        goto L12
    L16:
        r5.a().setSelected(true);
        if ((r5 instanceof b) == false) goto L20;
        com.duowan.hiyo.dress.innner.business.hiido.c.a.s(((b) r5).b().getKey().b(), this.b);
    L22:
        this.h = r5;
        return;
    L20:
        if ((r5 instanceof c) == false) goto L22;
        com.duowan.hiyo.dress.innner.business.hiido.c.a.n(0, this.b);
        goto L22
    }

    private static final void h(DressCouponSelectDialog r0, DialogInterface r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function1<? super d, Unit> r2 = r0.c;
        if (r2 == null) goto L6;
        r2.invoke(r0.h);
        return;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.w1;
    }

    public final void i(@Nullable Function1<? super d, Unit> r1) {
        this.c = r1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        r10.setCancelable(true);
        r10.setCanceledOnTouchOutside(true);
        r10.setContentView(R.layout.layout_dress_coupon_select_dialog);
        Window r1 = r10.getWindow();
        Intrinsics.e(r1);
        WindowManager.LayoutParams r2 = r1.getAttributes();
        r2.width = -1;
        r2.height = -1;
        r2.windowAnimations = 0;
        Window r3 = r10.getWindow();
        if (r3 == null) goto L9;
        View r4 = r3.getDecorView();
        if (r4 == null) goto L9;
        r4.setPadding(0, 0, 0, 0);
    L9:
        Window r5 = r10.getWindow();
        if (r5 == null) goto L13;
        r5.setAttributes(r2);
    L13:
        r10.setOnDismissListener(new a(this));
        this.d = (RecyclerView) r10.findViewById(R.id.recyclerView);
        this.f = (ViewGroup) r10.findViewById(R.id.rootView);
        k.k(r10.findViewById(R.id.blankArea), 0, new AnonymousClass3(r10), 1, null);
        k.k(r10.findViewById(R.id.okBtn), 0, new AnonymousClass4(this, r10), 1, null);
        ((TextView) r10.findViewById(R.id.couponsCount)).setText(x0.l(R.string.dress_coupon_cart_count, new Object[]{Integer.valueOf(this.a.getCoupons().size())}));
        RecyclerView r11 = this.d;
        if (r11 == null) goto L16;
        float r6 = 10;
        r11.addItemDecoration(new com.yy.appbase.ui.widget.recycler.b(w0.d(r6), w0.d(r6), w0.d(75)));
    L16:
        RecyclerView r12 = this.d;
        if (r12 == null) goto L20;
        r12.setAdapter(this.g);
    L20:
        CommonExtensionsKt.s(this.g, b.class, new AnonymousClass5(this));
        CommonExtensionsKt.s(this.g, c.class, new AnonymousClass6(this));
        d r13 = this.a.getSelectItem();
        if (r13 == null) goto L23;
        g(r13);
    L23:
        this.g.y(this.a.getShowItems());
        com.duowan.hiyo.dress.innner.business.hiido.c r14 = com.duowan.hiyo.dress.innner.business.hiido.c.a;
        List<d> r7 = this.a.getShowItems();
        ArrayList r8 = new ArrayList();
        Iterator<T> r9 = r7.iterator();
    L25:
        if (r9.hasNext() == false) goto L29;
        Object r15 = r9.next();
        if ((r15 instanceof b) == false) goto L25;
        r8.add(r15);
        goto L25
    L29:
        ArrayList r16 = new ArrayList(r.w(r8, 10));
        Iterator r0 = r8.iterator();
    L31:
        if (r0.hasNext() == false) goto L33;
        r16.add(((b) r0.next()).b());
        goto L31
    L33:
        r14.l(r16, this.b);
    }
}
