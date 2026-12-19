package com.yy.hiyo.channel.component.bigface.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.privilegemall.EPriceOption;
import net.ihago.money.api.privilegemall.PriceGear;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f extends BaseItemBinder.ViewHolder<com.yy.hiyo.bigface.base.data.bean.b> {

    @NotNull
    public static final a u = null;

    @Nullable
    private final com.yy.hiyo.channel.component.bigface.b b;

    @NotNull
    private final RoundImageView c;

    @NotNull
    private final RoundImageView d;

    @NotNull
    private final RoundImageView f;

    @NotNull
    private final RoundImageView g;

    @NotNull
    private final YYImageView h;

    @NotNull
    private final YYTextView i;

    @NotNull
    private final View j;

    @NotNull
    private final YYTextView k;

    @NotNull
    private final View l;

    @NotNull
    private final YYImageView m;

    @NotNull
    private final YYTextView n;

    @NotNull
    private final YYTextView o;

    @NotNull
    private final YYTextView p;

    @NotNull
    private final YYTextView q;

    @NotNull
    private final EmojiBuyBtn r;

    @NotNull
    private final EmojiBuyBtn s;

    @NotNull
    private final EmojiBuyBtn t;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bigface.view.f$a$a, reason: collision with other inner class name */
        public static final class C1256a extends BaseItemBinder<com.yy.hiyo.bigface.base.data.bean.b, f> {
            final /* synthetic */ com.yy.hiyo.channel.component.bigface.b b;

            C1256a(com.yy.hiyo.channel.component.bigface.b r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected f q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_emoji_suit_purchase_view, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new f(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.bigface.base.data.bean.b, f> a(@Nullable com.yy.hiyo.channel.component.bigface.b r2) {
            return new C1256a(r2);
        }
    }

    static {
        u = new a(null);
    }

    public f(@NotNull View r6, @Nullable com.yy.hiyo.channel.component.bigface.b r7) {
        Intrinsics.checkNotNullParameter(r6, "itemView");
        super(r6);
        this.b = r7;
        r6.setBackgroundColor(-1);
        View r8 = r6.findViewById(R.id.emojiItem1);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.emojiItem1)");
        this.c = (RoundImageView) r8;
        View r9 = r6.findViewById(R.id.emojiItem2);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.emojiItem2)");
        this.d = (RoundImageView) r9;
        View r10 = r6.findViewById(R.id.emojiItem3);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.emojiItem3)");
        this.f = (RoundImageView) r10;
        View r11 = r6.findViewById(R.id.emojiItem4);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.emojiItem4)");
        this.g = (RoundImageView) r11;
        View r12 = r6.findViewById(R.id.emojiTagImg);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.emojiTagImg)");
        this.h = (YYImageView) r12;
        View r13 = r6.findViewById(R.id.tittleTv);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.tittleTv)");
        YYTextView r14 = (YYTextView) r13;
        this.i = r14;
        View r0 = r6.findViewById(R.id.btnBgView);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.btnBgView)");
        this.j = r0;
        View r1 = r6.findViewById(R.id.productPriceTv);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.productPriceTv)");
        this.k = (YYTextView) r1;
        View r2 = r6.findViewById(R.id.divideLine);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.divideLine)");
        this.l = r2;
        View r3 = r6.findViewById(R.id.emojiDiamondImg);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.emojiDiamondImg)");
        this.m = (YYImageView) r3;
        View r4 = r6.findViewById(R.id.discountPriceTv);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.discountPriceTv)");
        YYTextView r5 = (YYTextView) r4;
        this.n = r5;
        View r15 = r6.findViewById(R.id.discountExpirationTv);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.discountExpirationTv)");
        this.o = (YYTextView) r15;
        View r16 = r6.findViewById(R.id.tagTv);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.tagTv)");
        YYTextView r17 = (YYTextView) r16;
        this.p = r17;
        View r18 = r6.findViewById(R.id.freeTv);
        Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.id.freeTv)");
        this.q = (YYTextView) r18;
        View r19 = r6.findViewById(R.id.emojiBuyBtn1);
        Intrinsics.checkNotNullExpressionValue(r19, "itemView.findViewById(R.id.emojiBuyBtn1)");
        this.r = (EmojiBuyBtn) r19;
        View r20 = r6.findViewById(R.id.emojiBuyBtn2);
        Intrinsics.checkNotNullExpressionValue(r20, "itemView.findViewById(R.id.emojiBuyBtn2)");
        this.s = (EmojiBuyBtn) r20;
        View r21 = r6.findViewById(R.id.emojiBuyBtn3);
        Intrinsics.checkNotNullExpressionValue(r21, "itemView.findViewById(R.id.emojiBuyBtn3)");
        this.t = (EmojiBuyBtn) r21;
        r0.setOnClickListener(new c(this));
        FontUtils.FontType r22 = FontUtils.FontType.ROBOTO_MEDIUM;
        FontUtils.d(r14, FontUtils.b(r22));
        FontUtils.d(r5, FontUtils.b(r22));
        FontUtils.d(r17, FontUtils.b(FontUtils.FontType.HagoNumber));
    }

    private static final boolean A(f r1, FaceDbBean r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        com.yy.hiyo.channel.component.bigface.b r4 = r1.b;
        if (r4 == null) goto L7;
        r4.x4(r3, r2);
        return true;
    L7:
        return true;
    }

    private final void B(EmojiBuyBtn r2, final PriceGear r3) {
        r2.setVisibility(0);
        r2.setOnClickListener(new e(this, r3));
        r2.setData(r3);
    }

    private static final void C(f r1, PriceGear r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$priceGear");
        com.yy.hiyo.channel.component.bigface.b r4 = r1.b;
        if (r4 == null) goto L6;
        Integer r5 = r2.id;
        Intrinsics.checkNotNullExpressionValue(r5, "priceGear.id");
        r4.fb(r5.intValue(), r1.getData().b(), r1.getData().f());
        return;
    }

    private final void D(com.yy.hiyo.bigface.base.data.bean.b r15) {
        Iterator<T> r16 = r15.d().iterator();
        int r0 = 0;
        long r2 = -1;
        int r1 = 0;
    L4:
        if (r16.hasNext() == false) goto L20;
        Object r4 = r16.next();
        int r7 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        PriceGear r5 = (PriceGear) r4;
        long r8 = r5.amount.longValue();
        Integer r10 = r5.real_price;
        Intrinsics.checkNotNullExpressionValue(r10, "priceGear.real_price");
        if ((r8 / r10.longValue()) <= r2) goto L11;
        long r3 = r5.amount.longValue();
        Integer r6 = r5.real_price;
        Intrinsics.checkNotNullExpressionValue(r6, "priceGear.real_price");
        r2 = r3 / r6.longValue();
        r0 = r1;
    L11:
        if (r1 == 0) goto L17;
        if (r1 == 1) goto L16;
        if (r1 != 2) goto L19;
        EmojiBuyBtn r9 = this.t;
    L18:
        B(r9, r5);
    L19:
        r1 = r7;
        goto L4
    L16:
        r9 = this.s;
        goto L18
    L17:
        r9 = this.r;
        goto L18
    L20:
        if (r0 == 0) goto L26;
        if (r0 == 1) goto L25;
        if (r0 != 2) goto L32;
        EmojiBuyBtn r17 = this.t;
    L27:
        r17.r3();
        return;
    L32:
        return;
    L25:
        r17 = this.s;
        goto L27
    L26:
        r17 = this.r;
        goto L27
    }

    public static /* synthetic */ boolean s(f r0, FaceDbBean r1, View r2) {
        return A(r0, r1, r2);
    }

    public static /* synthetic */ void t(f r0, PriceGear r1, View r2) {
        C(r0, r1, r2);
    }

    public static /* synthetic */ void u(f r0, View r1) {
        v(r0, r1);
    }

    private static final void v(f r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.bigface.base.data.bean.b r4 = r2.getData();
        if (r4 == null) goto L12;
        List<PriceGear> r5 = r4.d();
        if (r5 == null) goto L13;
        PriceGear r6 = (PriceGear) r.j0(r5);
        if (r6 == null) goto L14;
        com.yy.hiyo.channel.component.bigface.b r0 = r2.b;
        if (r0 == null) goto L15;
        Integer r7 = r6.id;
        Intrinsics.checkNotNullExpressionValue(r7, "it.id");
        r0.fb(r7.intValue(), r2.getData().b(), r2.getData().f());
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void x(com.yy.hiyo.bigface.base.data.bean.b r7) {
        this.j.setVisibility(0);
        this.q.setVisibility(8);
        this.h.setVisibility(0);
        this.p.setVisibility(0);
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        this.m.setVisibility(0);
        this.n.setVisibility(0);
        this.o.setVisibility(0);
        PriceGear r8 = (PriceGear) r.j0(r7.d());
        if (r8 == null) goto L6;
        this.k.setText(String.valueOf(r8.price));
        this.n.setText(String.valueOf(r8.real_price));
        YYTextView r0 = this.o;
        com.yy.hiyo.channel.component.bigface.a r2 = com.yy.hiyo.channel.component.bigface.a.a;
        Long r3 = r8.amount;
        Intrinsics.checkNotNullExpressionValue(r3, "it.amount");
        r0.setText(r2.a(r3.longValue()));
        YYTextView r1 = this.p;
        int r4 = r8.real_price.intValue() * 100;
        Integer r9 = r8.price;
        Intrinsics.checkNotNullExpressionValue(r9, "it.price");
        r1.setText(x0.l(R.string.short_tips_x_off, new Object[]{Integer.valueOf(r4 / r9.intValue())}));
        return;
    }

    private final void y(com.yy.hiyo.bigface.base.data.bean.b r5) {
        this.j.setVisibility(0);
        this.q.setVisibility(0);
        this.h.setVisibility(0);
        this.p.setVisibility(0);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.m.setVisibility(4);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        PriceGear r6 = (PriceGear) r.j0(r5.d());
        if (r6 == null) goto L6;
        YYTextView r0 = this.p;
        com.yy.hiyo.channel.component.bigface.a r1 = com.yy.hiyo.channel.component.bigface.a.a;
        Long r7 = r6.amount;
        Intrinsics.checkNotNullExpressionValue(r7, "it.amount");
        r0.setText(r1.a(r7.longValue()));
        return;
    }

    private final void z(RoundImageView r5, final FaceDbBean r6) {
        r5.setVisibility(0);
        com.yy.base.imageloader.g.R(r5, r6.getThumbnail() + x1.v(w0.d(50.0f), w0.d(50.0f), true), R.drawable.icon_default_big_face);
        r5.setOnLongClickListener(new d(this, r6));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.bigface.base.data.bean.b r1) {
        w(r1);
    }

    public void w(@NotNull com.yy.hiyo.bigface.base.data.bean.b r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        this.r.setVisibility(8);
        this.s.setVisibility(8);
        this.t.setVisibility(8);
        this.j.setVisibility(4);
        this.h.setVisibility(8);
        this.p.setVisibility(8);
        this.i.setText(r6.c());
        Iterator<T> r0 = r6.a().iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L23;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        r.v();
    L8:
        FaceDbBean r4 = (FaceDbBean) r2;
        if (r1 != 0) goto L11;
        RoundImageView r5 = this.c;
    L21:
        z(r5, r4);
    L22:
        r1 = r3;
        goto L4
    L11:
        if (r1 != 1) goto L13;
        r5 = this.d;
        goto L21
    L13:
        if (r1 != 2) goto L15;
        r5 = this.f;
        goto L21
    L15:
        if (r1 != 3) goto L22;
        r5 = this.g;
        goto L21
    L23:
        int r7 = r6.e();
        if (r7 != EPriceOption.EPriceTypeNormal.getValue()) goto L27;
        D(r6);
        return;
    L27:
        if (r7 != EPriceOption.EPriceTypeFree.getValue()) goto L30;
        y(r6);
        return;
    L30:
        if (r7 != EPriceOption.EPriceTypeDiscount.getValue()) goto L38;
        x(r6);
        return;
    }
}
