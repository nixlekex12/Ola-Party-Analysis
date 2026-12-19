package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.giftpanel.BlindGiftDesc;
import net.ihago.money.api.giftpanel.EResourceType;
import net.ihago.money.api.giftpanel.ETipStatus;
import net.ihago.money.api.giftpanel.GiftConf;
import net.ihago.money.api.giftpanel.HighlightText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class GiftLightUpDecs extends YYConstraintLayout {

    @NotNull
    public static final b j = null;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;

    @NotNull
    private final com.yy.hiyo.wallet.databinding.z f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private String h;

    @Nullable
    private GiftItemInfo i;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            r2.set(com.yy.appbase.f.a, 0, 0, 0);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ BlindGiftDesc a;
        final /* synthetic */ GiftLightUpDecs b;

        c(BlindGiftDesc r1, GiftLightUpDecs r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r8) {
            if (r8 == null) goto L36;
            ArrayList r0 = new ArrayList();
            List<GiftConf> r1 = this.a.conf;
            if (r1 == null) goto L24;
            Iterator<T> r2 = r1.iterator();
        L7:
            if (r2.hasNext() == false) goto L24;
            GiftConf r3 = (GiftConf) r2.next();
            Iterator<T> r4 = r8.iterator();
        L10:
            if (r4.hasNext() == false) goto L20;
            Object r5 = r4.next();
            int r6 = ((GiftItemInfo) r5).getPropsId();
            Integer r7 = r3.gift.reward_id;
            if (r7 != null) goto L15;
        L17:
            boolean r9 = false;
        L18:
            if (r9 == false) goto L10;
        L21:
            GiftItemInfo r10 = (GiftItemInfo) r5;
            if (r10 == null) goto L7;
            Boolean r11 = r3.light_up;
            Intrinsics.checkNotNullExpressionValue(r11, "conf.light_up");
            r0.add(new com.yy.hiyo.wallet.prop.common.pannel.bean.b(r10, r11.booleanValue()));
            goto L7
        L15:
            if (r6 != r7.intValue()) goto L17;
            r9 = true;
            goto L18
        L20:
            r5 = null;
        L24:
            GiftLightUpDecs.t3(this.b).y(r0);
            GiftLightUpDecs.t3(this.b).notifyDataSetChanged();
            YYRecyclerView r12 = GiftLightUpDecs.u3(this.b).d;
            Intrinsics.checkNotNullExpressionValue(r12, "binding.giftRecy");
            com.yy.weight.extensions.k.Y(r12);
            return;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    static {
        j = new b(null);
    }

    public GiftLightUpDecs(@NotNull Context r5, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        this.d = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.wallet.databinding.z r8 = com.yy.hiyo.wallet.databinding.z.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…htUpDecsBinding::inflate)");
        this.f = r8;
        this.g = kotlin.k.b(GiftLightUpDecs$adapter$2.INSTANCE);
        this.h = "";
        getAdapter().w(com.yy.hiyo.wallet.prop.common.pannel.bean.b.class, com.yy.hiyo.wallet.prop.common.pannel.ui.holder.e.c.a(r5));
        LinearLayoutManager r0 = new LinearLayoutManager(r5, 0, false);
        r8.d.setAdapter(getAdapter());
        GradientLightUpTextView r9 = r8.f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.gradientView");
        FontUtils.FontType r1 = FontUtils.FontType.HagoNumber;
        com.yy.weight.extensions.k.D(r9, r1);
        YYTextView r10 = r8.h;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.progressTv");
        com.yy.weight.extensions.k.D(r10, r1);
        r8.d.setLayoutManager(r0);
        r8.d.addItemDecoration(new a());
        setOnClickListener(new n(this));
        FontUtils.d(r8.i, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r11 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r8 = com.yy.hiyo.wallet.databinding.z.c(r11, this, true);
        goto L7
    }

    private final me.drakeet.multitype.f getAdapter() {
        return (me.drakeet.multitype.f) this.g.getValue();
    }

    public static /* synthetic */ void r3(GiftLightUpDecs r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(GiftLightUpDecs r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L7;
        i0 r10 = (i0) r9.U(i0.class);
        if (r10 == null) goto L7;
        r10.nO(r7.h);
    L7:
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = r7.d;
        if (r1 == null) goto L11;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r1, r7.i, r7.h, 0, 4, null);
        return;
    }

    private final void setGiftLightUpList(BlindGiftDesc r6) {
        RecycleImageView r0 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.leftImg");
        com.yy.weight.extensions.k.E(r0);
        YYTextView r1 = this.f.i;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.tittleTv");
        com.yy.weight.extensions.k.E(r1);
        GradientLightUpTextView r2 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.gradientView");
        com.yy.weight.extensions.k.Y(r2);
        YYTextView r3 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.progressTv");
        com.yy.weight.extensions.k.Y(r3);
        StringBuilder r4 = new StringBuilder();
        r4.append(r6.cur);
        r4.append('/');
        r4.append(r6.total);
        SpannableStringBuilder r5 = new SpannableStringBuilder(r4.toString());
        r5.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#ffc102")), 0, String.valueOf(r6.cur).length(), 17);
        this.f.h.setText(r5);
        com.yy.hiyo.wallet.base.k r7 = (com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class);
        List<GiftConf> r8 = r6.conf;
        if (r8 == null) goto L8;
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L6:
        if (r10.hasNext() == false) goto L9;
        r9.add(((GiftConf) r10.next()).gift.reward_id);
    L9:
        r7.PF(r9, new c(r6, this));
        return;
    L8:
        r9 = null;
        goto L9
    }

    private final void setTipsText(BlindGiftDesc r5) {
        SpannableStringBuilder r0 = new SpannableStringBuilder(r5.tips);
        HighlightText r1 = r5.tips_highlight;
        if (r1 == null) goto L5;
        String r2 = r1.key;
        Intrinsics.checkNotNullExpressionValue(r2, "boxDesc.tips_highlight.key");
        String r3 = r5.tips_highlight.value;
        Intrinsics.checkNotNullExpressionValue(r3, "boxDesc.tips_highlight.value");
        String r6 = r5.tips_highlight.color;
        Intrinsics.checkNotNullExpressionValue(r6, "boxDesc.tips_highlight.color");
        v3(r2, r3, r6, r0);
    L5:
        this.f.i.setText(r0);
        this.f.i.setSelected(true);
        RecycleImageView r7 = this.f.g;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.leftImg");
        com.yy.weight.extensions.k.Y(r7);
        YYTextView r8 = this.f.i;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.tittleTv");
        com.yy.weight.extensions.k.Y(r8);
        GradientLightUpTextView r9 = this.f.f;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.gradientView");
        com.yy.weight.extensions.k.E(r9);
        YYTextView r10 = this.f.h;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.progressTv");
        com.yy.weight.extensions.k.E(r10);
        YYRecyclerView r11 = this.f.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.giftRecy");
        com.yy.weight.extensions.k.J(r11);
        RecycleImageView r12 = this.f.g;
        GiftItemInfo r4 = this.i;
        if (r4 == null) goto L8;
        String r13 = r4.getStaticIcon();
    L9:
        float r14 = 50;
        com.yy.base.imageloader.g.D(r12, r13, w0.d(r14), w0.d(r14), R.drawable.icon_gift_default);
        return;
    L8:
        r13 = null;
        goto L9
    }

    public static final /* synthetic */ me.drakeet.multitype.f t3(GiftLightUpDecs r0) {
        return r0.getAdapter();
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.databinding.z u3(GiftLightUpDecs r0) {
        return r0.f;
    }

    private final void v3(String r8, String r9, String r10, SpannableStringBuilder r11) {
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r9) == true) goto L13;
        String r1 = r11.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "spannableString.toString()");
        int r0 = kotlin.text.h.h0(r1, r8, 0, false, 6, null);
        if (r0 >= 0) goto L10;
        return;
    L10:
        r11.replace(r0, r8.length() + r0, r9);
        r11.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e(r10)), r0, r9.length() + r0, 17);
        return;
    }

    private final void w3(int r4) {
        com.yy.hiyo.wallet.prop.common.pannel.x r5 = this.d;
        if (r5 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r5, 0, 0, 2, null);
    L5:
        setVisibility(0);
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getMGiftDecsCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void y3(@NotNull GiftItemInfo r9, @NotNull BlindGiftDesc r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r9, "giftItemInfo");
        Intrinsics.checkNotNullParameter(r10, "boxDesc");
        Intrinsics.checkNotNullParameter(r11, "jumpUrl");
        this.h = r11;
        this.i = r9;
        w3(r9.getPropsId());
        Integer r0 = r10.bg_url_type;
        int r1 = EResourceType.RT_SVGA.getValue();
        if (r0 != null) goto L6;
    L10:
        int r2 = a1.f().m();
        YYSvgaImageView r3 = this.f.c;
        String r4 = r10.bg_url;
        com.yy.base.imageloader.g.C(r3, r4, r2, (int) (((double) r2) * 0.2d));
    L11:
        Integer r5 = r10.tip_status;
        int r6 = ETipStatus.TS_FIRST.getValue();
        if (r5 != null) goto L15;
    L17:
        setTipsText(r10);
    L18:
        com.yy.hiyo.wallet.prop.common.pannel.x r7 = this.d;
        if (r7 == null) goto L22;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r7, r9, r11, 0, 4, null);
        return;
    L22:
        return;
    L15:
        if (r5.intValue() != r6) goto L17;
        setGiftLightUpList(r10);
        goto L18
    L6:
        if (r0.intValue() != r1) goto L10;
        String r8 = r10.bg_url;
        Intrinsics.checkNotNullExpressionValue(r8, "boxDesc.bg_url");
        if (kotlin.text.h.y(r8, ".svga", false, 2, null) == false) goto L10;
        com.yy.framework.core.ui.svga.i.m(this.f.c, r10.bg_url, true);
        goto L11
    }
}
