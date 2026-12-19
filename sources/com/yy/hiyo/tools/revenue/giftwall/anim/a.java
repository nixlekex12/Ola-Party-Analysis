package com.yy.hiyo.tools.revenue.giftwall.anim;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.FrameLayout;
import biz.UserInfo;
import com.bumptech.glide.load.DataSource;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.h;
import com.opensource.svgaplayer.z;
import com.yy.appbase.f;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.utils.a1;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import net.ihago.money.api.giftwall.GiftWallNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends YYSvgaImageView {

    @NotNull
    public static final C2371a H = null;

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.giftwall.anim.a$a, reason: collision with other inner class name */
    public static final class C2371a {
        private C2371a() {
        }

        public /* synthetic */ C2371a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements g.d {
        final /* synthetic */ SVGADynamicEntity a;
        final /* synthetic */ String b;

        b(SVGADynamicEntity r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.a.n(r3, this.b);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public static final class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ Ref$ObjectRef<UserInfo> a;
        final /* synthetic */ Ref$ObjectRef<UserInfo> b;
        final /* synthetic */ Ref$ObjectRef<String> c;
        final /* synthetic */ a d;
        final /* synthetic */ com.yy.base.callback.a<Boolean> e;

        c(Ref$ObjectRef<UserInfo> r1, Ref$ObjectRef<UserInfo> r2, Ref$ObjectRef<String> r3, a r4, com.yy.base.callback.a<Boolean> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            m.l("GiftWallPresenter", "faild load", new Object[0]);
            this.e.onResponse(Boolean.TRUE);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@NotNull z r6) {
            Intrinsics.checkNotNullParameter(r6, "svgaVideoEntity");
            SVGADynamicEntity r0 = new SVGADynamicEntity();
            UserInfo r1 = this.a.element;
            if (r1 == null) goto L5;
            a.W(this.d, r0, r1, "giver_nickname", "giver_profile");
        L5:
            UserInfo r2 = this.b.element;
            if (r2 == null) goto L8;
            a.W(this.d, r0, r2, "recipient_nickname", "recipient_profile");
        L8:
            String r3 = this.c.element;
            if (r3 == null) goto L11;
            a.X(this.d, r3, "giftimage", r0);
        L11:
            h r4 = new h(r6, r0);
            this.d.setImageDrawable(r4);
            this.d.A();
        }
    }

    public static final class d extends com.yy.appbase.callback.g {
        final /* synthetic */ com.yy.base.callback.a<Boolean> a;

        d(com.yy.base.callback.a<Boolean> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            m.l("GiftWallPresenter", "finish show", new Object[0]);
            this.a.onResponse(Boolean.TRUE);
        }
    }

    static {
        H = new C2371a(null);
    }

    public a(@Nullable Context r1) {
        super(r1);
    }

    public static final /* synthetic */ void W(a r0, SVGADynamicEntity r1, UserInfo r2, String r3, String r4) {
        r0.a0(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void X(a r0, String r1, String r2, SVGADynamicEntity r3) {
        r0.b0(r1, r2, r3);
    }

    private final void Z(SVGADynamicEntity r14, String r15, String r16) {
        CharSequence r4 = TextUtils.ellipsize(r16, getNormalTextPaint(), w0.d(40.0f), TextUtils.TruncateAt.END);
        r14.q(new StaticLayout(r4, 0, r4.length(), getNormalTextPaint(), 0, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false), r15);
    }

    private final void a0(SVGADynamicEntity r3, UserInfo r4, String r5, String r6) {
        String r0 = r4.nick;
        Intrinsics.checkNotNullExpressionValue(r0, "bean.nick");
        Z(r3, r5, r0);
        String r7 = r4.avatar;
        Intrinsics.checkNotNullExpressionValue(r7, "bean.avatar");
        b0(r7, r6, r3);
    }

    private final void b0(String r3, String r4, SVGADynamicEntity r5) {
        Context r0 = getContext();
        b r1 = new b(r5, r4);
        int r6 = f.k;
        g.I(r0, r3, r1, r6, r6);
    }

    private final TextPaint getNormalTextPaint() {
        TextPaint r0 = new TextPaint();
        r0.setTextSize(20.0f);
        r0.setColor(i.e("#ffffff"));
        return r0;
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, biz.UserInfo] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, biz.UserInfo] */
    public final void c0(@NotNull GiftWallNotify r11, @NotNull com.yy.base.callback.a<Boolean> r12) {
        Intrinsics.checkNotNullParameter(r11, "bean");
        Intrinsics.checkNotNullParameter(r12, "callback");
        String r0 = r11.gw_svga.svga_url;
        Ref$ObjectRef r2 = new Ref$ObjectRef();
        r2.element = r11.gw_svga.send_info;
        Ref$ObjectRef r3 = new Ref$ObjectRef();
        r3.element = r11.gw_svga.recv_info;
        Ref$ObjectRef r4 = new Ref$ObjectRef();
        r4.element = r11.gw_svga.static_icon;
        m.l("GiftWallPresenter", "showSvga " + r0, new Object[0]);
        setLoops(1);
        int r13 = a1.f().m();
        int r1 = a1.f().e();
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(r13, r13);
        r5.topMargin = (int) (((double) Math.abs(r1 - r13)) * 0.5d);
        setLayoutParams(r5);
        com.yy.framework.core.ui.svga.i.l(this, r0, new c(r2, r3, r4, this, r12));
        setCallback(new d(r12));
    }
}
