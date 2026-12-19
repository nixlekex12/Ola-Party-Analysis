package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.weight.image.CircleImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.floatingmsg.BgColorDirection;
import net.ihago.money.api.giftguide.Resource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class s0 extends d {

    @NotNull
    private final YYSvgaImageView A;

    @NotNull
    private final com.yy.hiyo.tools.revenue.databinding.l B;

    @NotNull
    private final YYTextView y;

    @NotNull
    private final YYTextView z;

    @SourceDebugExtension
    public static final class a implements com.yy.hiyo.wallet.base.revenue.gift.event.e<GiftItemInfo> {
        final /* synthetic */ s0 a;

        a(s0 r1) {
            this.a = r1;
        }

        public void a(@Nullable GiftItemInfo r4) {
            CircleImageView r0 = s0.S3(this.a).f;
            if (r4 == null) goto L5;
            String r5 = r4.getStaticIcon();
        L6:
            if (r5 != null) goto L8;
            r5 = "";
        L8:
            float r1 = 50;
            com.yy.base.imageloader.g.C(r0, r5, com.yy.base.utils.w0.d(r1), com.yy.base.utils.w0.d(r1));
            return;
        L5:
            r5 = null;
            goto L6
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(GiftItemInfo r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ s0 a;

        b(s0 r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r2) {
            RecycleImageView r3 = s0.S3(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.bgImg");
            com.yy.weight.extensions.k.E(r3);
            com.yy.weight.extensions.k.Y(s0.T3(this.a));
            s0.T3(this.a).A();
        }
    }

    public s0(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r5, @NotNull com.yy.appbase.roomfloat.a r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "msgInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4, r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.tools.revenue.databinding.l r10 = com.yy.hiyo.tools.revenue.databinding.l.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Flo…gaBgViewBinding::inflate)");
        this.B = r10;
        setLlContainer(r10.d);
        YYTextView r11 = r10.g;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.tvBtn");
        this.y = r11;
        YYTextView r12 = r10.h;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvContent");
        this.z = r12;
        YYSvgaImageView r13 = r10.c;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.bgSvga");
        this.A = r13;
        FontUtils.FontType r0 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r12, FontUtils.b(r0));
        FontUtils.d(r11, FontUtils.b(r0));
        com.yy.weight.extensions.k.E(r13);
        RecycleImageView r14 = r10.b;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.bgImg");
        com.yy.weight.extensions.k.Y(r14);
        V3();
        ViewGroup r15 = getLlContainer();
        if (r15 == null) goto L10;
        r15.setOnClickListener(new q0());
    L10:
        r11.setOnClickListener(new r0(this));
        setMDuration(getFloatMsgInfo().f());
        L3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r16 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r16, "from(context)");
        r10 = com.yy.hiyo.tools.revenue.databinding.l.b(r16, this);
        goto L7
    }

    public static /* synthetic */ void O3(s0 r0, View r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void P3(View r0) {
        Q3(r0);
    }

    private static final void Q3(View r0) {
    }

    private static final void R3(s0 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.getMUiCallback().z9(r3.getFloatMsgInfo());
        com.yy.hiyo.channel.cbase.channelhiido.a r5 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r0 = r3.getFloatMsgInfo().u();
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        String r2 = r3.getFloatMsgInfo().t();
        if (r2 == null) goto L9;
        r1 = r2;
    L9:
        r5.Z(r0, r1);
        r3.exit();
    }

    public static final /* synthetic */ com.yy.hiyo.tools.revenue.databinding.l S3(s0 r0) {
        return r0.B;
    }

    public static final /* synthetic */ YYSvgaImageView T3(s0 r0) {
        return r0.A;
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void J3() {
        this.A.I();
    }

    public final void V3() {
        GradientDrawable r0 = com.yy.base.utils.p.b(com.yy.appbase.f.E);
        List<String> r1 = getFloatMsgInfo().b();
        if (r1 == null) goto L5;
        int r2 = r1.size();
    L6:
        String r3 = null;
        boolean r4 = true;
        if (r2 <= 1) goto L26;
        List<String> r5 = getFloatMsgInfo().b();
        Intrinsics.e(r5);
        int[] r6 = new int[r5.size()];
        List<String> r7 = getFloatMsgInfo().b();
        if (r7 == null) goto L21;
        Iterator<T> r8 = r7.iterator();
        int r9 = 0;
    L12:
        if (r8.hasNext() == false) goto L21;
        Object r10 = r8.next();
        int r11 = r9 + 1;
        if (r9 >= 0) goto L16;
        kotlin.collections.r.v();
    L16:
        String r12 = (String) r10;
        List<String> r13 = getFloatMsgInfo().b();
        if (r13 == null) goto L19;
        String r14 = r13.get(r9);
    L20:
        r6[r9] = com.yy.base.utils.i.f(r14, -1);
        r9 = r11;
        goto L12
    L19:
        r14 = null;
    L21:
        r0.setColors(r6);
        if (getFloatMsgInfo().c() != BgColorDirection.BgColorDirectionUpDown) goto L24;
        GradientDrawable.Orientation r15 = GradientDrawable.Orientation.TOP_BOTTOM;
    L25:
        r0.setOrientation(r15);
    L44:
        this.y.setBackground(r0);
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).K6((int) getFloatMsgInfo().p(), new a(this));
        if ((getFloatMsgInfo() instanceof com.yy.hiyo.channel.anchorfansclub.floatmsg.f) == false) goto L51;
        YYSvgaImageView r16 = this.A;
        com.yy.appbase.roomfloat.a r17 = getFloatMsgInfo();
        Intrinsics.f(r17, "null cannot be cast to non-null type com.yy.hiyo.channel.anchorfansclub.floatmsg.SvgaBgFloatMsg");
        Resource r18 = ((com.yy.hiyo.channel.anchorfansclub.floatmsg.f) r17).c0();
        if (r18 == null) goto L49;
        r3 = r18.res_value;
    L49:
        com.yy.framework.core.ui.svga.i.l(r16, r3, new b(this));
    L51:
        if (TextUtils.isEmpty(getFloatMsgInfo().d()) == true) goto L53;
        w3(this.z, "#333333");
        this.z.setVisibility(0);
    L53:
        String r19 = getFloatMsgInfo().e();
        if (r19 != null) goto L56;
    L59:
        YYTextView r20 = this.y;
        if (r4 == false) goto L62;
        r20.setVisibility(8);
        return;
    L62:
        r20.setText(getFloatMsgInfo().e());
        this.y.setVisibility(0);
        return;
    L56:
        if (r19.length() == 0) goto L59;
        r4 = false;
        goto L59
    L24:
        r15 = GradientDrawable.Orientation.LEFT_RIGHT;
        goto L25
    L26:
        List<String> r21 = getFloatMsgInfo().b();
        if (r21 != null) goto L29;
    L32:
        boolean r22 = true;
    L33:
        String r23 = "#ffef16";
        if (r22 == false) goto L37;
        int r24 = com.yy.base.utils.i.e("#ffef16");
    L36:
        r0.setColor(r24);
        goto L44
    L37:
        List<String> r25 = getFloatMsgInfo().b();
        if (r25 == null) goto L43;
        String r26 = (String) kotlin.collections.r.h0(r25);
        if (r26 == null) goto L43;
        r23 = r26;
    L43:
        r24 = com.yy.base.utils.i.f(r23, -4330);
        goto L36
    L29:
        if (r21.isEmpty() == true) goto L32;
        r22 = false;
        goto L33
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void u3() {
        this.A.I();
    }
}
