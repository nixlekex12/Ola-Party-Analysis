package com.yy.hiyo.wallet.prop.gift.ui.diy.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.z;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.wallet.databinding.s;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public final class d extends YYConstraintLayout implements g {

    @NotNull
    private final Function0<Unit> d;

    @NotNull
    private final s f;
    private float g;

    public static final class a extends com.yy.appbase.callback.g {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            d.r3(this.a);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ d a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;
        final /* synthetic */ String f;
        final /* synthetic */ String g;

        b(d r1, String r2, com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r3, String r4, String r5, String r6, String r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r3) {
            m.d("DiyGiftEffectView", "download error!", new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r9) {
            if (r9 == null) goto L4;
            d.s3(this.a, r9, this.b, this.c, this.d, this.e, this.f, this.g);
            return;
        L4:
            m.d("DiyGiftEffectView", "download path error!", new Object[0]);
        }
    }

    @JvmOverloads
    public d(@NotNull Context r4, @NotNull Function0<Unit> r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "onFinish");
        super(r4, r6);
        this.d = r5;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        s r9 = s.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…fectViewBinding::inflate)");
        this.f = r9;
        String r10 = ResPersistUtils.h(ResPersistUtils.Dir.GIFT_VIDEO);
        CommonEffectsPlayer r11 = r9.c;
        Intrinsics.checkNotNullExpressionValue(r10, "dir");
        r11.setExtCacheDir(r10);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r12 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r9 = s.b(r12, this);
        goto L7
    }

    public /* synthetic */ d(Context r1, Function0 r2, AttributeSet r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    private final float getLimitNickWidth() {
        float r0 = this.g;
        if (r0 <= 0.0f) goto L6;
        return r0;
    L6:
        if (this.f.d.getWidth() <= 0) goto L8;
        int r1 = this.f.d.getWidth();
    L9:
        float r2 = (w0.k(r1) * 20.0f) / 72.0f;
        this.g = r2;
        return r2;
    L8:
        r1 = a1.f().m();
        goto L9
    }

    public static final /* synthetic */ void r3(d r0) {
        r0.u3();
    }

    public static final /* synthetic */ void s3(d r0, z r1, String r2, com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r3, String r4, String r5, String r6, String r7) {
        r0.v3(r1, r2, r3, r4, r5, r6, r7);
    }

    private final void t3() {
        this.f.c.destroy();
    }

    private final void u3() {
        if (getParent() != null) goto L5;
    L13:
        t3();
        this.d.invoke();
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    private final void v3(z r17, String r18, com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r19, String r20, String r21, String r22, String r23) {
        SVGADynamicEntity r12 = new SVGADynamicEntity();
        float r13 = getLimitNickWidth();
        List<String> r1 = r19.c();
        boolean r2 = false;
        if (r1 == null) goto L38;
        Iterator<T> r14 = r1.iterator();
    L6:
        if (r14.hasNext() == false) goto L38;
        String r3 = (String) r14.next();
        switch(r3.hashCode()) {
            case -771811737: goto L32;
            case 441398776: goto L28;
            case 484598482: goto L24;
            case 965137973: goto L17;
            case 1489548256: goto L11;
            default: goto L6;
        };
    L11:
        if (r3.equals("sent_avatar") == false) goto L6;
        if (TextUtils.isEmpty(r21) == true) goto L6;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        Function1 r6 = null;
        int r7 = 16;
        Object r8 = null;
        String r5 = "sent_avatar";
        String r9 = r21;
    L22:
        com.yy.weight.extensions.b.d(r17, r4, r9, r5, r12, r6, r7, r8);
    L37:
        r2 = true;
        goto L6
    L17:
        if (r3.equals("receive_avatar") == false) goto L6;
        if (TextUtils.isEmpty(r23) == true) goto L6;
        r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        r6 = null;
        r7 = 16;
        r8 = null;
        r5 = "receive_avatar";
        r9 = r23;
        goto L22
    L24:
        if (r3.equals("sent_name") == false) goto L6;
        TextPaint r10 = null;
        String r11 = r19.a();
        Paint.Align r15 = null;
        int r16 = 72;
        Object r110 = null;
        String r24 = "sent_name";
        float r25 = 9.5f;
        String r26 = r20;
    L35:
        float r27 = r13;
    L36:
        com.yy.weight.extensions.b.f(r17, r12, r26, r24, r10, r25, r11, r15, r27, r16, r110);
        goto L37
    L28:
        if (r3.equals("diy_text") == false) goto L6;
        r10 = null;
        r25 = 12.0f;
        r11 = r19.a();
        r15 = null;
        r27 = 0.0f;
        r16 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        r110 = null;
        r24 = "diy_text";
        r17 = r17;
        r12 = r12;
        r26 = r18;
        goto L36
    L32:
        if (r3.equals("receive_name") == false) goto L6;
        r10 = null;
        r11 = r19.a();
        r15 = null;
        r16 = 72;
        r110 = null;
        r25 = 9.5f;
        r24 = "receive_name";
        r26 = r22;
    L38:
        if (r2 == false) goto L40;
        this.f.d.setImageDrawable(new com.opensource.svgaplayer.h(r17, r12));
    L40:
        this.f.d.A();
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.diy.view.g
    public void P0(@NotNull com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r19, @NotNull String r20, @NotNull String r21, @NotNull String r22, @NotNull String r23, @NotNull String r24) {
        Intrinsics.checkNotNullParameter(r19, "resConfig");
        Intrinsics.checkNotNullParameter(r20, "text");
        Intrinsics.checkNotNullParameter(r21, "senderNick");
        Intrinsics.checkNotNullParameter(r22, "senderHeader");
        Intrinsics.checkNotNullParameter(r23, "receiverNick");
        Intrinsics.checkNotNullParameter(r24, "receiverHeader");
        this.f.c.setEffectUrl(r19.f());
        com.yy.appbase.resource.file.e r1 = new com.yy.appbase.resource.file.e(r19.d(), "", null, -1, null, 16, null);
        this.f.d.setCallback(new a(this));
        ResPersistUtils.l(this.f.d, ResPersistUtils.Dir.GIFT_SVGA, r1, new b(this, r20, r19, r21, r22, r23, r24));
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.diy.view.g
    public void k2(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "result");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        this.f.b.lc(r2, r3);
    }
}
