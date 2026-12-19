package com.hiyo.hgimage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.s;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.glide.DecodeException;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ImageCore implements com.hiyo.hgimage.api.d {

    @NotNull
    public static final ImageCore a = null;

    static {
        a = new ImageCore();
    }

    private ImageCore() {
    }

    private static final void A(Context r1) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        com.bumptech.glide.c.d(r1).b();
    }

    private static final void B(Context r1) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        a.g(r1);
    }

    private final void C(Context r4) {
        com.bumptech.glide.c.d(r4).c();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.hiyo.hgimage.glide.j r0 = RuntimeContextKt.e();
        if (r0 == null) goto L11;
        r0.error("HGImageLoader", "", e);
        return;
    }

    private final void D(Runnable r5, ImageData<?> r6) {
        if (r6.x() != 0) goto L5;
        return;
    L5:
        long r0 = 0;
        if (r6.x() != 1) goto L9;
        r0 = 500;
    L11:
        RuntimeContextKt.d().b(r0, r5);
        return;
    L9:
        if (r6.x() <= 1) goto L11;
        r0 = 1000;
        goto L11
    }

    private final <T> com.bumptech.glide.h<T> E(ImageData<T> r4) {
        if ((r4 instanceof com.hiyo.hgimage.api.b) == false) goto L7;
        com.bumptech.glide.h r0 = com.bumptech.glide.c.x(r4.f()).j();
    L5:
        com.bumptech.glide.h r1 = r0.I0(r4.s());
        Intrinsics.checkNotNullExpressionValue(r1, "{\n                Glide.….loadModel)\n            }");
        com.bumptech.glide.h<T> r5 = r1.r0(new ImageCore$generateGlideBuilder$1$1(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "T> generateGlideBuilder(…         }\n            })");
        return r5;
    L7:
        if ((r4 instanceof com.hiyo.hgimage.api.a) == false) goto L9;
        r0 = com.bumptech.glide.c.x(r4.f()).f();
        goto L5
    L9:
        r0 = com.bumptech.glide.c.x(r4.f()).l();
        goto L5
    }

    private final ImageData<?> F(ImageView r2) {
        Object r3 = r2.getTag(R.id.hg_image_data_id);
        if ((r3 instanceof ImageData) == true) goto L7;
        return null;
    L7:
        return (ImageData) r3;
    }

    private final <T> void G(ImageData<?> r4, com.bumptech.glide.h<T> r5) {
        if (r4.F() == false) goto L6;
        r5.Z(Integer.MIN_VALUE, Integer.MIN_VALUE);
        return;
    L6:
        if (r4.J() == true) goto L8;
        return;
    L8:
        if (e.a.d(r4.G(), r4.o()) == false) goto L13;
        r5.Z(r4.G(), r4.o());
        return;
    }

    private final boolean H(Exception r5) {
        if (r5 == null) goto L5;
        String r6 = r5.toString();
        if (r6 == null) goto L5;
    L7:
        if (TextUtils.isEmpty(r6) == false) goto L9;
        return false;
    L9:
        if (kotlin.text.h.U(r6, "Problem decoding into existing bitmap", false, 2, null) == false) goto L13;
        return true;
    L13:
        return false;
    L5:
        r6 = "";
        goto L7
    }

    private static final void I(ImageData r3) {
        Intrinsics.checkNotNullParameter(r3, "$imageData");
        ImageView r0 = r3.B();
        if (r0 == null) goto L5;
        a.U(r0, r3);
    L5:
        L(a, r3, null, 2, null);
    }

    private static final void J(ImageData r2, Function1 r3) {
        Intrinsics.checkNotNullParameter(r2, "$imageData");
        ImageView r0 = r2.B();
        if (r0 == null) goto L5;
        a.U(r0, r2);
    L5:
        a.K(r2, r3);
    }

    private final <T> void K(final ImageData<T> r2, final Function1<? super com.bumptech.glide.request.target.k<T>, Unit> r3) {
        T(new j(r2, r3));
    }

    static /* synthetic */ void L(ImageCore r0, ImageData r1, Function1 r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.K(r1, r2);
    }

    private static final void M(ImageData r6, Function1 r7) {
        Intrinsics.checkNotNullParameter(r6, "$data");
        Context r0 = r6.f();
        if ((r0 instanceof Activity) == true) goto L5;
    L10:
        ImageView r1 = r6.B();
        if (r1 == null) goto L21;
        ImageCore r3 = a;
        ImageData<?> r4 = r3.F(r1);
        if (r4 != null) goto L15;
    L20:
        Context r5 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "iv.context");
        r3.a(r5, r1);
        goto L21
    L15:
        if (Intrinsics.c(r4, r6) == true) goto L20;
        com.hiyo.hgimage.glide.j r8 = RuntimeContextKt.e();
        if (r8 == null) goto L73;
        r8.debug("HGImageLoader", "loadImage Fail,imageData has change");
        return;
    L73:
        return;
    L21:
        Object r2 = r6.s();
        if (r6.E() == true) goto L24;
    L61:
        com.hiyo.hgimage.glide.j r9 = RuntimeContextKt.e();
        if (r9 == null) goto L64;
        r9.debug("HGImageLoader", "start load " + r2);
    L64:
        ImageCore r10 = a;
        com.bumptech.glide.h r11 = r10.E(r6);
        r10.x(r0, r11, r6);
        if (r6.B() == null) goto L67;
        ImageView r12 = r6.B();
        Intrinsics.e(r12);
        Object r13 = r11.D0(r12);
        String r14 = "{\n                reques…a.target!!)\n            }";
    L68:
        Intrinsics.checkNotNullExpressionValue(r13, r14);
        if (r7 == null) goto L76;
        r7.invoke(r13);
        return;
    L76:
        return;
    L67:
        r13 = r11.P0();
        r14 = "{\n                reques…er.submit()\n            }";
        goto L68
    L24:
        if ((r2 instanceof String) == false) goto L61;
        if ((r6 instanceof com.hiyo.hgimage.api.b) == false) goto L44;
        a r15 = b.a();
        if (r15 == null) goto L61;
        c r16 = r15.g();
        if (r16 == null) goto L61;
        Drawable r17 = r16.c((String) r2);
        if (r17 == null) goto L61;
        com.hiyo.hgimage.glide.j r18 = RuntimeContextKt.e();
        if (r18 == null) goto L36;
        r18.debug("HGImageLoader", "loadDrawable from cache: " + r2);
    L36:
        ImageView r19 = r6.B();
        if (r19 == null) goto L39;
        r19.setImageDrawable(r17);
    L39:
        com.hiyo.hgimage.api.g<Drawable> r20 = ((com.hiyo.hgimage.api.b) r6).r();
        if (r20 == null) goto L74;
        r20.onResourceReady(r17, true, DataSource.MEMORY_CACHE);
        return;
    L74:
        return;
    L44:
        if ((r6 instanceof com.hiyo.hgimage.api.a) == false) goto L61;
        a r21 = b.a();
        if (r21 == null) goto L61;
        c r22 = r21.g();
        if (r22 == null) goto L61;
        Bitmap r23 = r22.d((String) r2);
        if (r23 == null) goto L61;
        com.hiyo.hgimage.glide.j r24 = RuntimeContextKt.e();
        if (r24 == null) goto L54;
        r24.debug("HGImageLoader", "loadBitmap from cache: " + r2);
    L54:
        ImageView r25 = r6.B();
        if (r25 == null) goto L57;
        r25.setImageBitmap(r23);
    L57:
        com.hiyo.hgimage.api.g<Bitmap> r26 = ((com.hiyo.hgimage.api.a) r6).r();
        if (r26 == null) goto L75;
        r26.onResourceReady(r23, true, DataSource.MEMORY_CACHE);
        return;
    L75:
        return;
    L5:
        if (((Activity) r0).isDestroyed() == false) goto L10;
        com.hiyo.hgimage.glide.j r27 = RuntimeContextKt.e();
        if (r27 == null) goto L72;
        r27.info("HGImageLoader", "loadBitmap fail context is destroyed");
        return;
    }

    private static final void N(com.bumptech.glide.h r1) {
        Intrinsics.checkNotNullParameter(r1, "$requestBuilder");
        r1.N0();
    }

    private final void O(ImageData<?> r5, GlideException r6) {
        if (r5.s() == null) goto L18;
        com.hiyo.hgimage.glide.j r0 = RuntimeContextKt.e();
        if (r0 == null) goto L11;
        StringBuilder r2 = new StringBuilder();
        r2.append("loadImage error retry:");
        r2.append(r5.x());
        r2.append(' ');
        r2.append(r5.s());
        r2.append(" error: ");
        if (r6 == null) goto L9;
        String r7 = r6.getMessage();
    L10:
        r2.append(r7);
        r0.error("HGImageLoader", r2.toString(), r6);
        goto L11
    L9:
        r7 = null;
    L11:
        if (r6 == null) goto L24;
        Iterator<Throwable> r8 = r6.getRootCauses().iterator();
    L14:
        if (r8.hasNext() == false) goto L25;
        Throwable r9 = r8.next();
        com.hiyo.hgimage.glide.j r1 = RuntimeContextKt.e();
        if (r1 == null) goto L14;
        r1.error("HGImageLoader", "Caused by", r9);
        goto L14
    L25:
        return;
    L24:
        return;
    }

    private final void P(ImageData<?> r3, Exception r4) {
        a r0 = b.a();
        if (r0 == null) goto L8;
        com.hiyo.hgimage.glide.monitor.a r1 = r0.h();
        if (r1 == null) goto L9;
        r1.a(r3.q(), V(r3.s()), r4);
        return;
    L9:
        return;
    }

    private final void Q(ImageData<?> r5) {
        a r0 = b.a();
        if (r0 == null) goto L8;
        com.hiyo.hgimage.glide.monitor.a r1 = r0.h();
        if (r1 == null) goto L9;
        r1.c(r5.q(), V(r5.s()), r5.G(), r5.o());
        return;
    L9:
        return;
    }

    private final void R(ImageData<?> r9, Object r10, boolean r11, DataSource r12, s r13) {
        a r0 = b.a();
        if (r0 == null) goto L8;
        com.hiyo.hgimage.glide.monitor.a r1 = r0.h();
        if (r1 == null) goto L9;
        r1.b(r9.q(), V(r9.s()), r11, r12, r13, r10);
        return;
    L9:
        return;
    }

    private final void S(ImageData<?> r5, GlideException r6, Function1<? super ImageData<?>, Unit> r7) {
        boolean r0 = !H(r6);
        a r1 = b.a();
        if (r1 == null) goto L7;
        com.hiyo.hgimage.glide.j r2 = r1.logger();
        if (r2 == null) goto L7;
        r2.error("HGImageLoader", "retryLoad url:" + r5.s() + " back url:" + r5.d(), r6);
    L7:
        r5.g0(!r0);
        r5.e0(r5.x() + 1);
        r7.invoke(r5);
    }

    private final void T(Runnable r4) {
        if (Intrinsics.c(Looper.getMainLooper(), Looper.myLooper()) == false) goto L5;
        r4.run();
        return;
    L5:
        RuntimeContextKt.d().b(0, r4);
    }

    private final String V(Object r2) {
        if ((r2 instanceof String) == false) goto L6;
        return (String) r2;
    L6:
        if ((r2 instanceof File) == false) goto L9;
        String r3 = ((File) r2).getName();
        Intrinsics.checkNotNullExpressionValue(r3, "loadModel.name");
        return r3;
    L9:
        if ((r2 instanceof Bitmap) == false) goto L12;
        return "local bitmap";
    L12:
        if ((r2 instanceof byte[]) == false) goto L14;
        return "local bytes";
    L14:
        return "";
    }

    public static /* synthetic */ void l(ImageData r0, Function1 r1) {
        M(r0, r1);
    }

    public static /* synthetic */ void m(Context r0) {
        B(r0);
    }

    public static /* synthetic */ void n(ImageData r0) {
        I(r0);
    }

    public static /* synthetic */ void o(ImageData r0, Function1 r1) {
        J(r0, r1);
    }

    public static /* synthetic */ void p(Context r0) {
        A(r0);
    }

    public static /* synthetic */ void q(com.bumptech.glide.h r0) {
        N(r0);
    }

    public static final /* synthetic */ boolean r(ImageCore r0, Context r1, ImageData r2, GlideException r3) {
        return r0.y(r1, r2, r3);
    }

    public static final /* synthetic */ void s(ImageCore r0, Runnable r1, ImageData r2) {
        r0.D(r1, r2);
    }

    public static final /* synthetic */ void t(ImageCore r0, ImageData r1, GlideException r2) {
        r0.O(r1, r2);
    }

    public static final /* synthetic */ void u(ImageCore r0, ImageData r1, Exception r2) {
        r0.P(r1, r2);
    }

    public static final /* synthetic */ void v(ImageCore r0, ImageData r1, Object r2, boolean r3, DataSource r4, s r5) {
        r0.R(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ void w(ImageCore r0, ImageData r1, GlideException r2, Function1 r3) {
        r0.S(r1, r2, r3);
    }

    private final <T> com.bumptech.glide.h<T> x(Context r6, com.bumptech.glide.h<T> r7, ImageData<?> r8) {
        z(r8);
        if (r8.D() != null) goto L5;
    L27:
        List<com.bumptech.glide.load.resource.bitmap.e> r9 = r8.p();
        if ((!r9.isEmpty()) == false) goto L36;
        if (r9.size() <= 1) goto L33;
        r7.l0(new com.bumptech.glide.load.d(r9));
        goto L36
    L33:
        if (r9.size() != 1) goto L36;
        r7.l0(r9.get(0));
    L36:
        if (r8.z() == false) goto L38;
        com.bumptech.glide.load.engine.h r10 = com.bumptech.glide.load.engine.h.b;
    L39:
        r7.h(r10);
        if (r8.A() == false) goto L43;
        r7.k0(true);
    L43:
        if (r8.u() == null) goto L46;
        r7.b0(r8.u());
    L49:
        if (r8.l() == null) goto L52;
        r7.k(r8.l());
    L54:
        ImageCore r11 = a;
        r11.G(r8, r7);
        if (r8.y() > 0.0f) goto L57;
    L59:
        r7.m(r8.i());
        if (r8.g() == true) goto L62;
    L68:
        r7.c0(com.hiyo.hgimage.api.h.a(r8.t()));
        r11.Q(r8);
        return r7;
    L62:
        if ((r8 instanceof com.hiyo.hgimage.api.b) == false) goto L66;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable>");
        com.bumptech.glide.j<?, ? super T> r0 = com.bumptech.glide.load.resource.drawable.c.k(new com.bumptech.glide.request.transition.c.a(r8.h()).b(true).a());
    L64:
        r7.S0(r0);
        goto L68
    L66:
        if ((r8 instanceof com.hiyo.hgimage.api.a) == false) goto L68;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.bumptech.glide.RequestBuilder<android.graphics.Bitmap>");
        r0 = com.bumptech.glide.load.resource.bitmap.f.i(new com.bumptech.glide.request.transition.c.a(r8.h()).b(true).a());
        goto L64
    L57:
        if (r8.y() >= 1.0f) goto L59;
        r7.j0(r8.y());
        goto L59
    L52:
        if (r8.m() == (-1)) goto L54;
        r7.j(r8.m());
        goto L54
    L46:
        if (r8.v() == (-1)) goto L49;
        r7.a0(r8.v());
        goto L49
    L38:
        r10 = com.bumptech.glide.load.engine.h.e;
        goto L39
    L5:
        if (Intrinsics.c(r8.D(), r8.s()) == true) goto L27;
        com.hiyo.hgimage.glide.j r1 = RuntimeContextKt.e();
        if (r1 == null) goto L9;
        r1.debug("HGImageLoader", "buildRequest thumbnail: " + r8.D());
    L9:
        com.bumptech.glide.h<Drawable> r12 = com.bumptech.glide.c.x(r6).v(r8.D());
        com.bumptech.glide.load.resource.bitmap.e[] r2 = r8.C();
        if (r2 != null) goto L12;
    L18:
        boolean r3 = true;
    L19:
        if (r3 == false) goto L21;
    L26:
        com.bumptech.glide.request.a r13 = r12.Y(Integer.MIN_VALUE);
        Intrinsics.f(r13, "null cannot be cast to non-null type com.bumptech.glide.RequestBuilder<T of com.hiyo.hgimage.ImageCore.buildRequest$lambda$12>");
        r7.R0((com.bumptech.glide.h) r13);
        goto L27
    L21:
        if (r2.length <= 1) goto L24;
        r12.l0(new com.bumptech.glide.load.d((com.bumptech.glide.load.i[]) Arrays.copyOf(r2, r2.length)));
        goto L26
    L24:
        if (r2.length != 1) goto L26;
        r12.l0(r2[0]);
        goto L26
    L12:
        if (r2.length != 0) goto L14;
        boolean r4 = true;
    L15:
        if (r4 == true) goto L18;
        r3 = false;
        goto L19
    L14:
        r4 = false;
        goto L15
    }

    private final boolean y(Context r18, ImageData<?> r19, GlideException r20) {
        if (r18 != null) goto L9;
        com.hiyo.hgimage.glide.j r5 = RuntimeContextKt.e();
        if (r5 == null) goto L7;
        com.hiyo.hgimage.glide.j.a.a(r5, "HGImageLoader", "checkCanRetry fail, imageview context is null", null, 4, null);
    L7:
        return false;
    L9:
        if ((r18 instanceof Activity) == false) goto L17;
        if (((Activity) r18).isDestroyed() == false) goto L17;
        com.hiyo.hgimage.glide.j r6 = RuntimeContextKt.e();
        if (r6 == null) goto L15;
        com.hiyo.hgimage.glide.j.a.a(r6, "HGImageLoader", "checkCanRetry fail, context is destroy", null, 4, null);
    L15:
        return false;
    L17:
        if (r19 == null) goto L19;
        Object r7 = r19.s();
    L21:
        if ((r7 instanceof String) == true) goto L23;
        return false;
    L23:
        Object r8 = r19.s();
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlin.String");
        String r9 = (String) r8;
        if (r20 == null) goto L27;
        String r10 = r20.toString();
        if (r10 == null) goto L27;
    L29:
        if (kotlin.text.h.U(r10, "setDataSource failed: status = 0x80000000", false, 2, null) == false) goto L37;
        if (kotlin.text.h.P(r9, "http", false, 2, null) == false) goto L37;
        com.hiyo.hgimage.glide.j r11 = RuntimeContextKt.e();
        if (r11 == null) goto L35;
        r11.error("HGImageLoader", "deleteExceptionCacheFile loadImage error:" + r9, r20);
    L35:
        com.bumptech.glide.c.x(r18);
        com.bumptech.glide.load.model.g r12 = new com.bumptech.glide.load.model.g(r9);
        com.bumptech.glide.signature.c r13 = com.bumptech.glide.signature.c.c();
        Intrinsics.checkNotNullExpressionValue(r13, "obtain()");
        b(r18, new com.hiyo.hgimage.glide.b(r12, r13));
    L37:
        if (e.b(r18) == true) goto L43;
        com.hiyo.hgimage.glide.j r14 = RuntimeContextKt.e();
        if (r14 == null) goto L41;
        com.hiyo.hgimage.glide.j.a.a(r14, "HGImageLoader", "loadImage Network not Available!", null, 4, null);
    L41:
        return false;
    L43:
        if (kotlin.text.h.U(r10, "404", false, 2, null) == false) goto L45;
        return false;
    L45:
        if (r20 == null) goto L56;
        List<Throwable> r15 = r20.getRootCauses();
        if (r15 == null) goto L56;
        Iterator<T> r16 = r15.iterator();
    L50:
        if (r16.hasNext() == false) goto L56;
        if ((((Throwable) r16.next()) instanceof DecodeException) == false) goto L50;
        r19.Y(r19.d());
        return true;
    L56:
        if (H(r20) == false) goto L72;
        int r2 = r19.x();
        a r3 = b.a();
        if (r3 == null) goto L60;
        int r4 = r3.k();
    L61:
        if (r2 < r4) goto L63;
        return false;
    L63:
        if (TextUtils.isEmpty(r9) == false) goto L65;
        return false;
    L65:
        if (kotlin.text.h.P(r9, "http", false, 2, null) == false) goto L75;
        return true;
    L75:
        return false;
    L60:
        r4 = 1;
        goto L61
    L72:
        return false;
    L27:
        r10 = "";
        goto L29
    L19:
        r7 = null;
        goto L21
    }

    private final void z(ImageData<?> r5) {
        Object r0 = r5.s();
        boolean r2 = true;
        if (r5.c() == false) goto L7;
        ArrayList r1 = new ArrayList();
    L5:
        r5.W(r1);
    L16:
        Object r3 = r5.D();
        if ((r3 instanceof String) == false) goto L27;
        a r4 = b.a();
        if (r4 != null) goto L21;
    L23:
        r2 = false;
    L24:
        if (r2 == false) goto L28;
        r5.i0(new com.bumptech.glide.load.resource.bitmap.e[0]);
        return;
    L28:
        return;
    L21:
        if (r4.m((String) r3) != true) goto L23;
    L27:
        return;
    L7:
        if ((r0 instanceof String) == false) goto L16;
        a r6 = b.a();
        if (r6 != null) goto L11;
    L13:
        boolean r7 = false;
    L14:
        if (r7 == false) goto L16;
        r1 = new ArrayList();
        goto L5
    L11:
        if (r6.m((String) r0) != true) goto L13;
        r7 = true;
        goto L14
    }

    public final void U(@NotNull ImageView r2, @NotNull ImageData<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "imageView");
        Intrinsics.checkNotNullParameter(r3, "imageData");
        r2.setTag(R.id.hg_image_data_id, r3);
    }

    @Override // com.hiyo.hgimage.api.d
    public void a(@NotNull Context r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if ((r2 instanceof Activity) == false) goto L8;
        if (((Activity) r2).isDestroyed() == false) goto L8;
        return;
    L8:
        if ((r3 instanceof View) == false) goto L11;
        com.bumptech.glide.c.x(r2).n((View) r3);
        return;
    L11:
        if ((r3 instanceof com.bumptech.glide.request.target.k) == false) goto L15;
        com.bumptech.glide.c.x(r2).o((com.bumptech.glide.request.target.k) r3);
        return;
    }

    @Override // com.hiyo.hgimage.api.d
    public void b(@NotNull final Context r7, @Nullable com.bumptech.glide.load.c r8) {
        Intrinsics.checkNotNullParameter(r7, "context");
        com.hiyo.hgimage.glide.m.a.b(RuntimeContextKt.d(), 0, new l(r7), 1, null);
    }

    @Override // com.hiyo.hgimage.api.d
    public void c(@NotNull Context r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        com.bumptech.glide.i r4 = com.bumptech.glide.c.x(r2);
        if (r3 == false) goto L5;
        r4.C();
        return;
    L5:
        r4.B();
    }

    @Override // com.hiyo.hgimage.api.d
    public void d(@NotNull Context r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        com.bumptech.glide.i r4 = com.bumptech.glide.c.x(r2);
        if (r3 == false) goto L5;
        r4.A();
        return;
    L5:
        r4.z();
    }

    @Override // com.hiyo.hgimage.api.d
    @NotNull
    public <T> com.hiyo.hgimage.preload.b<T> e(@NotNull ImageData<T> r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        Context r0 = r6.f();
        Object r1 = r6.s();
        if (r1 == null) goto L5;
        com.hiyo.hgimage.glide.j r2 = RuntimeContextKt.e();
        if (r2 == null) goto L9;
        r2.debug("HGImageLoader", "preload url: $" + r1 + " , width: " + r6.G() + ", height: " + r6.o());
    L9:
        com.hiyo.hgimage.preload.e r3 = new com.hiyo.hgimage.preload.e(r6.r());
        final com.bumptech.glide.h<T> r4 = E(r6).r0(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "generateGlideBuilder(dat…Listener(preloadListener)");
        x(r0, r4, r6);
        com.bumptech.glide.request.target.k<T> r5 = r4.N0();
        Intrinsics.checkNotNullExpressionValue(r5, "requestBuilder.preload()");
        com.hiyo.hgimage.preload.c<T> r7 = new com.hiyo.hgimage.preload.c(r5, r1);
        r3.a(r7);
        RuntimeContextKt.d().b(0, new k(r4));
        return r7;
    L5:
        return new com.hiyo.hgimage.preload.a(null);
    }

    @Override // com.hiyo.hgimage.api.d
    @Nullable
    public <T> T f(@NotNull ImageData<T> r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        Context r2 = r7.f();     // Catch: Exception -> L16
        if ((r2 instanceof Activity) == true) goto L6;
    L11:
        com.hiyo.hgimage.glide.j r3 = RuntimeContextKt.e();     // Catch: Exception -> L16
        if (r3 == null) goto L14;
        r3.debug("HGImageLoader", "start sync load " + r7.s());     // Catch: Exception -> L16
    L14:
        com.bumptech.glide.h<T> r4 = E(r7);     // Catch: Exception -> L16
        x(r2, r4, r7);     // Catch: Exception -> L16
        return r4.P0().get();
    L6:
        if (((Activity) r2).isDestroyed() == false) goto L11;
        com.hiyo.hgimage.glide.j r8 = RuntimeContextKt.e();     // Catch: Exception -> L16
        if (r8 == null) goto L10;
        r8.info("HGImageLoader", "loadBitmap fail context is destroyed");     // Catch: Exception -> L16
    L10:
        return null;
    L16:
        e = move-exception;
        com.hiyo.hgimage.glide.j r5 = RuntimeContextKt.e();
        if (r5 == null) goto L20;
        r5.error("HGImageLoader", "downloadImageFile error", e);
    L20:
        return null;
    }

    @Override // com.hiyo.hgimage.api.d
    public void g(@NotNull final Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        if (e.a.a() == false) goto L5;
        C(r8);
        return;
    L5:
        com.hiyo.hgimage.glide.m.a.a(RuntimeContextKt.d(), 0, new h(r8), 1, null);
    }

    @Override // com.hiyo.hgimage.api.d
    public <T> void h(@NotNull final ImageData<T> r2, @Nullable final Function1<? super com.bumptech.glide.request.target.k<T>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "imageData");
        T(new i(r2, r3));
    }

    @Override // com.hiyo.hgimage.api.d
    public void i(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        com.bumptech.glide.c.d(r2).u(r3);
    }

    @Override // com.hiyo.hgimage.api.d
    @Nullable
    public File j(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return com.bumptech.glide.c.k(r2);
    }

    @Override // com.hiyo.hgimage.api.d
    public <T> void k(@NotNull final ImageData<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "imageData");
        T(new g(r2));
    }
}
