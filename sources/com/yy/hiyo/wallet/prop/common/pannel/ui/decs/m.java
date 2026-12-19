package com.yy.hiyo.wallet.prop.common.pannel.ui.decs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.c0;
import com.yy.pushsvc.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.act.api.luckygift.GetPeriodPoolInfoRes;
import net.ihago.money.api.giftpanel.Element;
import net.ihago.money.api.giftpanel.ElementType;
import net.ihago.money.api.giftpanel.GetGiftDescriptionRes;
import net.ihago.money.api.giftpanel.GiftDescWithComponent;
import net.ihago.money.api.giftpanel.GiftDescription;
import net.ihago.money.api.giftpanel.HighlightText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class m extends YYConstraintLayout {

    @NotNull
    public static final a j = null;

    @Nullable
    private final com.yy.hiyo.wallet.prop.common.pannel.x d;
    private int f;

    @Nullable
    private Runnable g;
    private boolean h;

    @NotNull
    private final c0 i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.base.imageloader.g.d {
        final /* synthetic */ m a;
        final /* synthetic */ SpannableStringBuilder b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ com.yy.base.callback.a<SpannableStringBuilder> e;

        b(m r1, SpannableStringBuilder r2, int r3, int r4, com.yy.base.callback.a<SpannableStringBuilder> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r9) {
            Intrinsics.checkNotNullParameter(r9, "e");
            m.z3(this.a, null, this.b, this.c, this.d, R.drawable.icon_diamond, this.e);
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r9) {
            Intrinsics.checkNotNullParameter(r9, "bitmap");
            m.z3(this.a, r9, this.b, this.c, this.d, R.drawable.icon_diamond, this.e);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<GetPeriodPoolInfoRes> {
        final /* synthetic */ m g;

        c(m r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPeriodPoolInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
            m.v3(this.g).p.setVisibility(8);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPeriodPoolInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetPeriodPoolInfoRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            if (q(r3) == false) goto L5;
            m.y3(this.g, r2);
            return;
        L5:
            m.v3(this.g).p.setVisibility(8);
        }
    }

    public static final class d implements Runnable {
        final /* synthetic */ m a;

        d(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.w3(this.a) > 0) goto L5;
            m.v3(this.a).r.setVisibility(8);
            return;
        L5:
            m r0 = this.a;
            m.B3(r0, m.w3(r0) - 1);
            m r1 = this.a;
            m.C3(r1, m.w3(r1));
            com.yy.base.taskexecutor.u.X(this, 990);
        }
    }

    static {
        j = new a(null);
    }

    public m(@NotNull Context r4, @Nullable com.yy.hiyo.wallet.prop.common.pannel.x r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.d = r5;
        LayoutInflater r1 = LayoutInflater.from(r4);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        c0 r6 = c0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(context, …anelDescBinding::inflate)");
        this.i = r6;
        GradientTextView r7 = r6.f;
        FontUtils.FontType r0 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r7, FontUtils.b(r0));
        FontUtils.d(r6.k, FontUtils.b(r0));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r4, e);
        LayoutInflater r8 = LayoutInflater.from(r4);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r6 = c0.c(r8, this, true);
        goto L7
    }

    public static final /* synthetic */ void B3(m r0, int r1) {
        r0.f = r1;
    }

    public static final /* synthetic */ void C3(m r0, int r1) {
        r0.d4(r1);
    }

    private final void D3(GiftDescription r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r9.right_text) == true) goto L35;
        SpannableStringBuilder r0 = new SpannableStringBuilder(r9.right_text);
        List<HighlightText> r1 = r9.right_highlights;
        boolean r2 = true;
        if (r1 == null) goto L19;
        if (r1 != null) goto L10;
    L13:
        boolean r3 = true;
    L14:
        if (r3 == true) goto L19;
        Iterator<HighlightText> r4 = r9.right_highlights.iterator();
    L17:
        if (r4.hasNext() == false) goto L19;
        HighlightText r5 = r4.next();
        String r6 = r5.key;
        Intrinsics.checkNotNullExpressionValue(r6, "textHighLight.key");
        String r7 = r5.value;
        Intrinsics.checkNotNullExpressionValue(r7, "textHighLight.value");
        String r8 = r5.color;
        Intrinsics.checkNotNullExpressionValue(r8, "textHighLight.color");
        P3(r6, r7, r8, r0);
        goto L17
    L10:
        if (r1.isEmpty() == true) goto L13;
        r3 = false;
    L19:
        Map<String, String> r10 = r9.right_pics;
        if (r10 != null) goto L22;
    L25:
        if (r2 == false) goto L30;
        Iterator r11 = new HashMap(r9.right_pics).entrySet().iterator();
    L28:
        if (r11.hasNext() == false) goto L30;
        Map.Entry r12 = (Map.Entry) r11.next();
        String r13 = (String) r12.getKey();
        String r14 = (String) r12.getValue();
        YYTextView r15 = this.i.p;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.tvPoolSize");
        N3(r13, r0, r14, r15);
    L30:
        this.i.p.setText(r0);
        this.i.p.setVisibility(0);
        return;
    L22:
        if (r10.isEmpty() == true) goto L25;
        r2 = false;
        goto L25
    }

    private final void H3() {
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = this.d;
        if (r0 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r0, 8, 0, 2, null);
    L5:
        this.i.d.setVisibility(8);
    }

    private final void J3() {
        this.i.b.setVisibility(8);
        this.i.f.setVisibility(8);
        this.i.k.setVisibility(4);
        this.i.n.setVisibility(8);
        this.i.g.setVisibility(8);
        this.i.s.setVisibility(8);
        this.i.r.setVisibility(8);
        this.f = 0;
        Runnable r0 = this.g;
        if (r0 == null) goto L5;
        com.yy.base.taskexecutor.u.Y(r0);
    L5:
        this.g = null;
    }

    private final void K3(GetPeriodPoolInfoRes r15) {
        Long r16 = r15.amount;
        Intrinsics.checkNotNullExpressionValue(r16, "amount");
        String r17 = p1.t(r16.longValue(), 1);
        if (e0.f() == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append(r17);
        r17 = " >";
    L6:
        r0.append(r17);
        String r18 = r0.toString();
        String r1 = x0.k(R.string.tips_lucky_gift_pool_size);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.tips_lucky_gift_pool_size)");
        String r6 = kotlin.text.h.J(r1, "【奖池数】", r18, false, 4, null);
        int r2 = kotlin.text.h.h0(r6, r18, 0, false, 6, null);
        final SpannableStringBuilder r3 = new SpannableStringBuilder(r6);
        r3.setSpan(new ForegroundColorSpan(com.yy.base.utils.i.e("#ffc102")), r2, r18.length() + r2, 33);
        int r10 = kotlin.text.h.h0(r6, "【钻石icon】", 0, false, 6, null);
        Q3(null, r3, r10, r10 + 8, R.drawable.icon_diamond, new l(this, r3));
        return;
    L5:
        r0 = new StringBuilder();
        r0.append("< ");
        goto L6
    }

    private static final void L3(m r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$spannableString");
        r0.i.p.setText(r1);
    }

    private final void M3(SpannableStringBuilder r9, int r10, int r11, String r12, com.yy.base.callback.a<SpannableStringBuilder> r13) {
        Context r0 = getContext();
        StringBuilder r1 = new StringBuilder();
        r1.append(r12);
        int r14 = com.yy.appbase.f.e;
        r1.append(x1.v(r14, r14, false));
        String r15 = r1.toString();
        b r7 = new b(this, r9, r10, r11, r13);
        int r16 = com.yy.appbase.f.u;
        com.yy.base.imageloader.g.I(r0, r15, r7, r16, r16);
    }

    private final void N3(String r14, final SpannableStringBuilder r15, String r16, final TextView r17) {
        if (TextUtils.isEmpty(r14) == false) goto L5;
        return;
    L5:
        String r1 = r15.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "spannableString.toString()");
        int r9 = kotlin.text.h.h0(r1, r14, 0, false, 6, null);
        if (r9 >= 0) goto L8;
        return;
    L8:
        M3(r15, r9, r9 + r14.length(), r16, new k(r17, r15));
    }

    private static final void O3(TextView r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        Intrinsics.checkNotNullParameter(r0, "$textView");
        Intrinsics.checkNotNullParameter(r1, "$spannableString");
        r0.setText(r1);
    }

    private final void P3(String r8, String r9, String r10, SpannableStringBuilder r11) {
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

    private final void Q3(Bitmap r3, SpannableStringBuilder r4, int r5, int r6, int r7, com.yy.base.callback.a<SpannableStringBuilder> r8) {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        if (r3 == null) goto L7;
        Drawable r9 = new BitmapDrawable(this.i.l.getResources(), r3);
    L8:
        int r10 = com.yy.appbase.f.u;
        r9.setBounds(0, 0, r10, r10);
        r4.setSpan(new com.yy.weight.span.h(r9, 2, 0.0f), r5, r6, 1);
        r8.onResponse(r4);
        return;
    L7:
        r9 = x0.e(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "{\n            ResourceUt…iconResourceId)\n        }");
        goto L8
    }

    private final void R3(int r4) {
        com.yy.base.logger.m.l("GiftDecsView", "show", new Object[0]);
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = this.d;
        if (r0 == null) goto L5;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.a(r0, 0, 0, 2, null);
    L5:
        this.i.d.setVisibility(0);
    }

    private final void S3(GiftItemInfo r3) {
        this.i.p.setVisibility(0);
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = this.d;
        if (r0 == null) goto L6;
        r0.h(r3.getPropsId(), new c(this));
        return;
    }

    private final void T3(GiftDescWithComponent r13) {
        this.i.p.setVisibility(8);
        this.i.h.setVisibility(8);
        if (r13 != null) goto L5;
        return;
    L5:
        c4(r13);
        net.ihago.money.api.giftpanel.Context r0 = r13.right;
        boolean r3 = true;
        if (r0 == null) goto L36;
        Integer r1 = r0.type;
        int r7 = ElementType.Text.getValue();
        if (r1 == null) goto L36;
        if (r1.intValue() != r7) goto L36;
        List<Element> r2 = r13.right.elements;
        if (r2 != null) goto L15;
    L18:
        boolean r4 = true;
    L19:
        if (r4 == true) goto L36;
        SpannableStringBuilder r5 = new SpannableStringBuilder(r13.right.context);
        Iterator<Element> r8 = r13.right.elements.iterator();
    L22:
        if (r8.hasNext() == false) goto L35;
        Element r9 = r8.next();
        Integer r10 = r9.type;
        int r11 = ElementType.Text.getValue();
        if (r10 == null) goto L29;
        if (r10.intValue() != r11) goto L29;
        String r12 = r9.key;
        Intrinsics.checkNotNullExpressionValue(r12, "textHighLight.key");
        String r14 = r9.value;
        Intrinsics.checkNotNullExpressionValue(r14, "textHighLight.value");
        String r15 = r9.color;
        Intrinsics.checkNotNullExpressionValue(r15, "textHighLight.color");
        P3(r12, r14, r15, r5);
    L29:
        Integer r16 = r9.type;
        int r17 = ElementType.Img.getValue();
        if (r16 == null) goto L22;
        if (r16.intValue() != r17) goto L22;
        String r18 = r9.key;
        Intrinsics.checkNotNullExpressionValue(r18, "textHighLight.key");
        String r19 = r9.value;
        Intrinsics.checkNotNullExpressionValue(r19, "textHighLight.value");
        TextView r110 = this.i.l;
        Intrinsics.checkNotNullExpressionValue(r110, "binding.tvDesc");
        N3(r18, r5, r19, r110);
        goto L22
    L35:
        setDecsTv(r5);
    L37:
        net.ihago.money.api.giftpanel.Context r6 = r13.left;
        if (r6 == null) goto L73;
        Integer r20 = r6.type;
        int r21 = ElementType.Text.getValue();
        if (r20 != null) goto L43;
    L67:
        Integer r22 = r13.left.type;
        int r23 = ElementType.Img.getValue();
        if (r22 != null) goto L71;
        return;
    L71:
        if (r22.intValue() != r23) goto L99;
        RecycleImageView r24 = this.i.g;
        StringBuilder r25 = new StringBuilder();
        r25.append(r13.left.context);
        int r111 = com.yy.appbase.f.e;
        r25.append(x1.v(r111, r111, false));
        com.yy.base.imageloader.g.Q(r24, r25.toString());
        this.i.g.setVisibility(0);
    L74:
        this.i.n.setVisibility(8);
        return;
    L99:
        return;
    L43:
        if (r20.intValue() != r21) goto L67;
        List<Element> r26 = r13.left.elements;
        if (r26 != null) goto L47;
    L50:
        if (r3 == true) goto L67;
        SpannableStringBuilder r27 = new SpannableStringBuilder(r13.left.context);
        Iterator<Element> r112 = r13.left.elements.iterator();
    L53:
        if (r112.hasNext() == false) goto L66;
        Element r28 = r112.next();
        Integer r29 = r28.type;
        int r30 = ElementType.Text.getValue();
        if (r29 == null) goto L60;
        if (r29.intValue() != r30) goto L60;
        String r31 = r28.key;
        Intrinsics.checkNotNullExpressionValue(r31, "textHighLight.key");
        String r32 = r28.value;
        Intrinsics.checkNotNullExpressionValue(r32, "textHighLight.value");
        String r33 = r28.color;
        Intrinsics.checkNotNullExpressionValue(r33, "textHighLight.color");
        P3(r31, r32, r33, r27);
    L60:
        Integer r34 = r28.type;
        int r35 = ElementType.Img.getValue();
        if (r34 == null) goto L53;
        if (r34.intValue() != r35) goto L53;
        String r36 = r28.key;
        Intrinsics.checkNotNullExpressionValue(r36, "textHighLight.key");
        String r37 = r28.value;
        Intrinsics.checkNotNullExpressionValue(r37, "textHighLight.value");
        TextView r38 = this.i.n;
        Intrinsics.checkNotNullExpressionValue(r38, "binding.tvLeft");
        N3(r36, r27, r37, r38);
        goto L53
    L66:
        this.i.n.setText(r27);
        this.i.n.setVisibility(0);
        this.i.g.setVisibility(8);
        return;
    L47:
        if (r26.isEmpty() == true) goto L50;
        r3 = false;
        goto L50
    L73:
        this.i.g.setVisibility(8);
        goto L74
    L15:
        if (r2.isEmpty() == true) goto L18;
        r4 = false;
    L36:
        this.i.l.setVisibility(8);
        goto L37
    }

    private static final void W3(GetGiftDescriptionRes r7, m r8, GiftItemInfo r9, View r10) {
        Intrinsics.checkNotNullParameter(r7, "$message");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$giftItemInfo");
        com.yy.appbase.service.c0 r11 = ServiceManagerProxy.d();
        Intrinsics.e(r11);
        ((i0) r11.U(i0.class)).nO(r7.jump_url);
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = r8.d;
        if (r1 == null) goto L6;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r1, r9, r7.jump_url, 0, 4, null);
        return;
    }

    private static final void Y3(String r6, m r7, GiftItemInfo r8, View r9) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$giftItemInfo");
        com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();
        Intrinsics.e(r10);
        ((i0) r10.U(i0.class)).nO(r6);
        com.yy.hiyo.wallet.prop.common.pannel.x r0 = r7.d;
        if (r0 == null) goto L6;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.b(r0, r8, r6, 0, 4, null);
        return;
    }

    private final void a4(int r3) {
        this.f = r3;
        Runnable r0 = this.g;
        if (r0 != null) goto L5;
        this.g = new d(this);
    L6:
        d4(r3);
        com.yy.base.taskexecutor.u.X(this.g, 990);
        return;
    L5:
        com.yy.base.taskexecutor.u.Y(r0);
        goto L6
    }

    private final void c4(GiftDescWithComponent r5) {
        if (TextUtils.isEmpty(r5.right_component_pic) == true) goto L21;
        this.i.b.setVisibility(0);
        this.i.r.setVisibility(8);
        com.yy.base.imageloader.g.Q(this.i.b, r5.right_component_pic);
        if (TextUtils.isEmpty(r5.right_component_text) == true) goto L8;
        this.i.s.setVisibility(0);
        this.i.s.setText(r5.right_component_text);
    L8:
        if (r5.context_extend.containsKey("diamond") == false) goto L13;
        String r6 = r5.context_extend.get("diamond");
        if (TextUtils.isEmpty(r6) == true) goto L28;
        this.i.k.setVisibility(0);
        this.i.k.setText(r6);
        return;
    L28:
        return;
    L13:
        if (r5.context_extend.containsKey(CrashHianalyticsData.TIME) == false) goto L30;
        String r7 = r5.context_extend.get(CrashHianalyticsData.TIME);
        if (TextUtils.isEmpty(r7) == true) goto L31;
        Intrinsics.e(r7);     // Catch: Exception -> L18
        int r8 = Integer.parseInt(r7);     // Catch: Exception -> L18
    L19:
        if (r8 <= 0) goto L32;
        this.i.k.setVisibility(4);
        this.i.r.setVisibility(0);
        a4(r8);
        return;
    L32:
        return;
    L18:
        com.yy.base.logger.m.d("GiftDecsView", "KEY_DIAMOND get Value error", new Object[0]);
        r8 = 0;
        goto L19
    L31:
        return;
    L30:
        return;
    L21:
        this.f = 0;
        Runnable r9 = this.g;
        if (r9 == null) goto L24;
        com.yy.base.taskexecutor.u.Y(r9);
    L24:
        this.g = null;
        this.i.b.setVisibility(8);
        this.i.k.setVisibility(4);
        this.i.s.setVisibility(8);
        this.i.r.setVisibility(8);
    }

    @SuppressLint({"SetTextI18n"})
    private final void d4(int r7) {
        if (r7 > 0) goto L4;
        return;
    L4:
        if (this.h == false) goto L21;
        int r0 = r7 / BuildConfig.VERSION_CODE;
        int r8 = r7 - (r0 * BuildConfig.VERSION_CODE);
        int r1 = r8 / 60;
        int r9 = r8 - (r1 * 60);
        YYTextView r4 = this.i.m;
        if (r0 >= 10) goto L9;
        StringBuilder r5 = new StringBuilder();
        r5.append('0');
        r5.append(r0);
        String r2 = r5.toString();
    L10:
        r4.setText(r2);
        YYTextView r3 = this.i.o;
        if (r1 >= 10) goto L13;
        StringBuilder r6 = new StringBuilder();
        r6.append('0');
        r6.append(r1);
        String r10 = r6.toString();
    L14:
        r3.setText(r10);
        YYTextView r11 = this.i.q;
        if (r9 >= 10) goto L17;
        StringBuilder r12 = new StringBuilder();
        r12.append('0');
        r12.append(r9);
        String r13 = r12.toString();
    L18:
        r11.setText(r13);
        return;
    L17:
        r13 = String.valueOf(r9);
        goto L18
    L13:
        r10 = String.valueOf(r1);
        goto L14
    L9:
        r2 = String.valueOf(r0);
        goto L10
    }

    public static /* synthetic */ void r3(String r0, m r1, GiftItemInfo r2, View r3) {
        Y3(r0, r1, r2, r3);
    }

    public static /* synthetic */ void s3(TextView r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        O3(r0, r1, r2);
    }

    private final void setDecsTv(CharSequence r2) {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        this.i.l.setText(r2);
        this.i.l.setVisibility(0);
        this.i.l.setSelected(true);
    }

    private final void setJumpText(String r3) {
        this.i.p.setText(r3 + " >");
    }

    public static /* synthetic */ void t3(m r0, SpannableStringBuilder r1, SpannableStringBuilder r2) {
        L3(r0, r1, r2);
    }

    public static /* synthetic */ void u3(GetGiftDescriptionRes r0, m r1, GiftItemInfo r2, View r3) {
        W3(r0, r1, r2, r3);
    }

    public static final /* synthetic */ c0 v3(m r0) {
        return r0.i;
    }

    public static final /* synthetic */ int w3(m r0) {
        return r0.f;
    }

    public static final /* synthetic */ void y3(m r0, GetPeriodPoolInfoRes r1) {
        r0.K3(r1);
    }

    public static final /* synthetic */ void z3(m r0, Bitmap r1, SpannableStringBuilder r2, int r3, int r4, int r5, com.yy.base.callback.a r6) {
        r0.Q3(r1, r2, r3, r4, r5, r6);
    }

    public final void V3(@NotNull final GetGiftDescriptionRes r9, @NotNull final GiftItemInfo r10) {
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r10, "giftItemInfo");
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        R3(r10.getPropsId());
        Integer r0 = r9.gift_panel_type;
        if (r0 != null) goto L9;
    L11:
        Integer r1 = r9.gift_panel_type;
        if (r1 != null) goto L15;
    L17:
        this.i.d.setOnClickListener(new i(r9, this, r10));
        com.yy.hiyo.wallet.prop.common.pannel.x r2 = this.d;
        if (r2 == null) goto L21;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r2, r10, r9.description.jump_url, 0, 4, null);
        return;
    L21:
        return;
    L15:
        if (r1.intValue() != 1) goto L17;
        J3();
        D3(r9.description);
        String r3 = r9.description.left_text;
        Intrinsics.checkNotNullExpressionValue(r3, "message.description.left_text");
        setDecsTv(r3);
        goto L17
    L9:
        if (r0.intValue() != 2) goto L11;
        T3(r9.component);
        goto L17
    }

    public final void X3(@NotNull final GiftItemInfo r10) {
        Intrinsics.checkNotNullParameter(r10, "giftItemInfo");
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        String r0 = r10.getSelectHint();
        final String r7 = r10.getClickJumpLink();
        if (TextUtils.isEmpty(r0) == true) goto L44;
        com.yy.hiyo.wallet.prop.common.pannel.x r1 = this.d;
        if (r1 != null) goto L10;
    L12:
        boolean r2 = false;
    L13:
        if (r2 == false) goto L44;
        R3(r10.getPropsId());
        Intrinsics.checkNotNullExpressionValue(r0, "desc");
        setDecsTv(r0);
        com.yy.hiyo.wallet.prop.common.pannel.x r3 = this.d;
        if (r3 == null) goto L18;
        com.yy.hiyo.wallet.prop.common.pannel.x.a.c(r3, r10, r7, 0, 4, null);
    L18:
        if (TextUtils.isEmpty(r7) == false) goto L21;
        r7 = r10.getSkipUrl();
    L21:
        if (TextUtils.isEmpty(r7) == true) goto L23;
        YYConstraintLayout r4 = this.i.d;
        View.OnClickListener r5 = new j(r7, this, r10);
    L24:
        r4.setOnClickListener(r5);
        if (this.i.d.getVisibility() != 0) goto L32;
        if (r10.getType() != 16) goto L32;
        if (r10.getPropsId() == 18021206) goto L32;
        S3(r10);
    L39:
        J3();
        if (r10.getType() != 23) goto L42;
        com.yy.base.imageloader.g.Q(this.i.g, r10.getStaticIcon());
        this.i.g.setVisibility(0);
        this.i.c.setBackgroundResource(R.drawable.shape_bg_cp_gift_desc);
        this.i.h.setVisibility(0);
        return;
    L42:
        this.i.h.setVisibility(8);
        this.i.g.setVisibility(8);
        this.i.c.setBackgroundResource(R.drawable.shape_bg_gift_desc);
        return;
    L32:
        if (this.i.d.getVisibility() == 0) goto L34;
    L38:
        this.i.p.setVisibility(8);
        goto L39
    L34:
        if (TextUtils.isEmpty(r10.getClickJumpText()) == true) goto L38;
        if (r10.getType() == 23) goto L38;
        this.i.p.setVisibility(0);
        String r6 = r10.getClickJumpText();
        Intrinsics.checkNotNullExpressionValue(r6, "giftItemInfo.clickJumpText");
        setJumpText(r6);
        goto L39
    L23:
        r4 = this.i.d;
        r5 = null;
        goto L24
    L10:
        if (r1.d() != r10.getPropsId()) goto L12;
        r2 = true;
    L44:
        H3();
    }

    @Nullable
    public final com.yy.hiyo.wallet.prop.common.pannel.x getCallback() {
        return this.d;
    }

    public final int getDecsVisibility() {
        return this.i.d.getVisibility();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h = true;
        if (this.f > 0) goto L5;
        return;
    L5:
        if (this.i.r.getVisibility() != 0) goto L9;
        d4(this.f);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h = false;
    }
}
