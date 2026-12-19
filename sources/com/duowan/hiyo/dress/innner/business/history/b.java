package com.duowan.hiyo.dress.innner.business.history;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import biz.UserInfo;
import com.duowan.hiyo.dress.databinding.x1;
import com.duowan.hiyo.dress.innner.business.mall.widget.DressItemTimeout;
import com.duowan.hiyo.dress.innner.business.shopcart.DressLabelView;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.hiyo.hgimage.HgImageLoader;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.extensions.k;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.IChainSpan;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.ActivityInfo;
import net.ihago.money.api.dressup.DressLog;
import net.ihago.money.api.dressup.DressSale;
import net.ihago.money.api.dressup.ELogType;
import net.ihago.money.api.globalmetadata.Commodity;
import net.ihago.money.api.globalmetadata.CommodityLabel;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.ViewHolder<com.duowan.hiyo.dress.innner.business.history.a> {

    @NotNull
    private final x1 b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ELogType.values().length];
            r0[ELogType.LOG_BUY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[ELogType.LOG_SEND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[ELogType.LOG_RECV.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[ELogType.LOG_EXPIRE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[ELogType.LOG_ACTIVITY.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public b(@NotNull ViewGroup r2, @NotNull x1 r3) {
        Intrinsics.checkNotNullParameter(r2, "parent");
        Intrinsics.checkNotNullParameter(r3, "vb");
        super(r3.b());
        this.b = r3;
        YYTextView r4 = r3.h;
        Intrinsics.checkNotNullExpressionValue(r4, "vb.productNameTv");
        k.R(r4);
        YYTextView r5 = r3.j;
        Intrinsics.checkNotNullExpressionValue(r5, "vb.productPriceTv");
        k.H(r5);
        YYTextView r6 = r3.k;
        Intrinsics.checkNotNullExpressionValue(r6, "vb.productTimeTv");
        k.R(r6);
        YYTextView r7 = r3.f;
        Intrinsics.checkNotNullExpressionValue(r7, "vb.productFromTv");
        k.R(r7);
        YYTextView r8 = r3.b;
        Intrinsics.checkNotNullExpressionValue(r8, "vb.couponsDiscount");
        k.H(r8);
    }

    public /* synthetic */ b(ViewGroup r1, x1 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = x1.c(LayoutInflater.from(r1.getContext()), r1, false);
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…rent,\n        false\n    )");
    L5:
        this(r1, r2);
    }

    private final void s(com.duowan.hiyo.dress.innner.business.history.a r4) {
        DressItemTimeout r0 = this.b.l;
        DressLog r5 = r4.a();
        if (r5 == null) goto L5;
        Long r6 = r5.expire_at;
    L6:
        if (r6 != null) goto L8;
        long r1 = 0;
    L9:
        r0.setExpireTime(r1);
        return;
    L8:
        r1 = r6.longValue();
        goto L9
    L5:
        r6 = null;
        goto L6
    }

    private final void t(com.duowan.hiyo.dress.innner.business.history.a r9) {
        DressLog r10 = r9.a();
        Unit r1 = null;
        if (r10 == null) goto L18;
        DressSale r11 = r10.sale_info;
        if (r11 == null) goto L18;
        Long r2 = r11.stock;
        Intrinsics.checkNotNullExpressionValue(r2, "it.stock");
        if (r2.longValue() > 0) goto L12;
        Long r3 = r11.down_ts;
        Intrinsics.checkNotNullExpressionValue(r3, "it.down_ts");
        if (r3.longValue() > 0) goto L12;
        boolean r4 = false;
    L13:
        if (r4 == true) goto L16;
        r11 = null;
    L16:
        if (r11 == null) goto L18;
        YYTextView r12 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r12, "vb.limitLabel");
        k.Y(r12);
        this.b.d.requestFocus();
        this.b.d.setSelected(true);
        r1 = Unit.a;
    L12:
        r4 = true;
    L18:
        if (r1 != null) goto L21;
        YYTextView r13 = this.b.d;
        Intrinsics.checkNotNullExpressionValue(r13, "vb.limitLabel");
        k.E(r13);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.duowan.hiyo.dress.innner.business.history.a r1) {
        u(r1);
    }

    public void u(@NotNull com.duowan.hiyo.dress.innner.business.history.a r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        CommodityItem r0 = r11.c();
        if (r0 == null) goto L5;
        YYImageView r1 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r1, "vb.productIconIv");
        HgImageLoader.t(r1).l(r0.getIcon()).m();
    L5:
        DressLog r2 = r11.a();
        Long r3 = null;
        if (r2 == null) goto L8;
        Long r4 = r2.price;
    L9:
        if (r4 != null) goto L11;
        long r5 = -1;
    L12:
        DressLog r6 = r11.a();
        if (r6 == null) goto L15;
        Long r7 = r6.discount;
    L16:
        long r8 = 0;
        if (r7 != null) goto L19;
        long r9 = 0;
    L21:
        if (r5 != 0) goto L32;
        if (r9 > 0) goto L32;
        CommodityItem r10 = r11.c();
        if (r10 == null) goto L29;
        Commodity r12 = r10.getCommodity();
        if (r12 == null) goto L29;
        Long r13 = r12.value;
    L30:
        r5 = CommonExtensionsKt.p(r13);
    L29:
        r13 = null;
    L32:
        if (r5 <= 0) goto L34;
    L37:
        YYImageView r14 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r14, "vb.productPriceIcon");
        k.Y(r14);
        YYTextView r15 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r15, "vb.productPriceTv");
        k.Y(r15);
        this.b.j.setText(String.valueOf(r5));
    L38:
        this.b.h.setText(r11.b());
        YYTextView r16 = this.b.k;
        DressLog r17 = r11.a();
        if (r17 == null) goto L43;
        Long r18 = r17.ts;
        if (r18 == null) goto L43;
        String r19 = s1.g(r18.longValue() * ((long) 1000), "year-mon-day hour:min:sec");
    L44:
        r16.setText(r19);
        boolean r20 = true;
        if (r9 <= 0) goto L58;
        YYTextView r21 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r21, "vb.couponsDiscount");
        k.Y(r21);
        DressLog r22 = r11.a();
        if (r22 == null) goto L49;
        Long r23 = r22.discount;
    L50:
        if (r23 == null) goto L53;
        r8 = r23.longValue();
    L53:
        String r24 = String.valueOf(r8);
        YYTextView r25 = this.b.b;
        if (e0.f() == false) goto L56;
        float r26 = 12;
        IChainSpan r27 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append("-").q(R.drawable.icon_currency_crystal, com.yy.weight.span.d.a(w0.d(r26), w0.d(r26)), com.yy.weight.span.c.f()).d().append(r24);
    L57:
        r25.setText(r27.l());
    L59:
        DressLog r28 = r11.a();
        if (r28 == null) goto L62;
        Integer r29 = r28.log_type;
    L64:
        if (r29 != null) goto L66;
        int r30 = 0;
    L67:
        ELogType r31 = ELogType.fromValue(r30);
        if (r31 != null) goto L70;
        int r32 = -1;
    L71:
        if (r32 == 1) goto L124;
        String r33 = "";
        if (r32 != 2) goto L75;
        YYTextView r34 = this.b.f;
        Object[] r35 = new Object[1];
        DressLog r36 = r11.a();
        if (r36 == null) goto L119;
        UserInfo r37 = r36.receiver;
        if (r37 == null) goto L119;
        String r38 = r37.nick;
    L120:
        if (r38 == null) goto L123;
        r33 = r38;
    L123:
        r35[0] = r33;
        String r39 = x0.l(R.string.shopping_history_from_sender, r35);
    L126:
        r34.setText(r39);
    L127:
        DressLabelView r40 = this.b.c;
        CommodityItem r41 = r11.c();
        if (r41 == null) goto L136;
        Commodity r42 = r41.getCommodity();
        if (r42 == null) goto L136;
        List<CommodityLabel> r43 = r42.labels;
        if (r43 == null) goto L136;
        CommodityLabel r44 = (CommodityLabel) r.j0(r43);
        if (r44 == null) goto L136;
        r3 = r44.label_id;
    L136:
        r40.setLabelId(r3);
        t(r11);
        s(r11);
        return;
    L119:
        r38 = null;
        goto L120
    L75:
        if (r32 != 3) goto L77;
        r34 = this.b.f;
        Object[] r45 = new Object[1];
        DressLog r46 = r11.a();
        if (r46 == null) goto L109;
        UserInfo r47 = r46.sender;
        if (r47 == null) goto L109;
        String r48 = r47.nick;
    L110:
        if (r48 == null) goto L113;
        r33 = r48;
    L113:
        r45[0] = r33;
        r39 = x0.l(R.string.shopping_history_from_receiver, r45);
    L109:
        r48 = null;
        goto L110
    L77:
        if (r32 != 4) goto L79;
        r34 = this.b.f;
        int r49 = R.string.shopping_history_from_expired;
    L125:
        r39 = x0.k(r49);
        goto L126
    L79:
        if (r32 == 5) goto L81;
        this.b.f.setText("");
        goto L127
    L81:
        DressLog r50 = r11.a();
        if (r50 == null) goto L93;
        ActivityInfo r51 = r50.activity;
        if (r51 == null) goto L93;
        String r52 = r51.name;
        if (r52 == null) goto L93;
        if (r52.length() <= 0) goto L90;
        boolean r53 = true;
    L91:
        if (r53 != true) goto L93;
    L94:
        r34 = this.b.f;
        if (r20 == false) goto L102;
        DressLog r54 = r11.a();
        if (r54 == null) goto L101;
        ActivityInfo r55 = r54.activity;
        if (r55 == null) goto L101;
        r39 = r55.name;
    L101:
        r39 = null;
        goto L126
    L102:
        r49 = R.string.shopping_history_from_activity;
        goto L125
    L90:
        r53 = false;
    L93:
        r20 = false;
        goto L94
    L124:
        r34 = this.b.f;
        r49 = R.string.shopping_history_from_buy;
        goto L125
    L70:
        r32 = a.a[r31.ordinal()];
        goto L71
    L66:
        r30 = r29.intValue();
        goto L67
    L62:
        r29 = null;
        goto L64
    L56:
        float r56 = 12;
        r27 = ChainSpan.b.c(ChainSpan.h, null, 1, null).append("-").append(r24).d().q(R.drawable.icon_currency_crystal, com.yy.weight.span.d.a(w0.d(r56), w0.d(r56)), com.yy.weight.span.c.f());
        goto L57
    L49:
        r23 = null;
        goto L50
    L58:
        YYTextView r57 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r57, "vb.couponsDiscount");
        k.E(r57);
    L43:
        r19 = null;
        goto L44
    L34:
        if (r9 > 0) goto L37;
        YYImageView r58 = this.b.i;
        Intrinsics.checkNotNullExpressionValue(r58, "vb.productPriceIcon");
        k.E(r58);
        YYTextView r59 = this.b.j;
        Intrinsics.checkNotNullExpressionValue(r59, "vb.productPriceTv");
        k.E(r59);
        goto L38
    L19:
        r9 = r7.longValue();
        goto L21
    L15:
        r7 = null;
        goto L16
    L11:
        r5 = r4.longValue();
        goto L12
    L8:
        r4 = null;
        goto L9
    }
}
