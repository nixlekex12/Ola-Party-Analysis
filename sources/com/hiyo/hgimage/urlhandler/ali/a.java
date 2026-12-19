package com.hiyo.hgimage.urlhandler.ali;

import android.net.Uri;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.api.ImgTransformFormat;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.hiyo.hgimage.glide.j;
import com.hiyo.hgimage.oss.NotSupportParams;
import com.hiyo.hgimage.oss.OssCircleParamProcessor;
import com.hiyo.hgimage.oss.OssCropParamProcessor;
import com.hiyo.hgimage.oss.OssQualityParamProcessor;
import com.hiyo.hgimage.oss.OssResizeParamProcessor;
import com.hiyo.hgimage.urlhandler.c;
import com.hiyo.hgimage.urlhandler.d;
import com.hiyo.hgimage.urlhandler.format.b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlin.o;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a implements c {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final ArrayList<b> d;

    public a() {
        this.a = "?x-oss-process=image";
        this.b = "x-oss-process";
        this.c = "HGImageLoader";
        ArrayList<b> r0 = new ArrayList();
        r0.add(new com.hiyo.hgimage.urlhandler.format.c());
        r0.add(new com.hiyo.hgimage.urlhandler.format.a());
        this.d = r0;
    }

    private final void c(Uri r8, d r9) {
        String r1 = r8.getQueryParameter(this.b);
        if (r1 == null) goto L29;
        Iterator r10 = h.J0(r1, new String[]{"/"}, false, 0, 6, null).iterator();
    L6:
        if (r10.hasNext() == false) goto L37;
        String r0 = (String) r10.next();
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L27
        OssResizeParamProcessor.a r3 = OssResizeParamProcessor.c;     // Catch: Throwable -> L27
        if (r3.b(r0) == false) goto L12;
        com.hiyo.hgimage.oss.a r4 = r3.c(r0);     // Catch: Throwable -> L27
    L11:
        d.c(r9, r4, false, 2, null);     // Catch: Throwable -> L27
    L25:
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L27
        goto L6
    L12:
        OssCircleParamProcessor.a r5 = OssCircleParamProcessor.b;     // Catch: Throwable -> L27
        if (r5.b(r0) == false) goto L15;
        r4 = r5.c(r0);     // Catch: Throwable -> L27
        goto L11
    L15:
        OssCropParamProcessor.a r6 = OssCropParamProcessor.b;     // Catch: Throwable -> L27
        if (r6.b(r0) == false) goto L18;
        r4 = r6.c(r0);     // Catch: Throwable -> L27
        goto L11
    L18:
        OssQualityParamProcessor.a r7 = OssQualityParamProcessor.b;     // Catch: Throwable -> L27
        if (r7.b(r0) == false) goto L21;
        r4 = r7.c(r0);     // Catch: Throwable -> L27
        goto L11
    L21:
        com.hiyo.hgimage.oss.b.a r11 = com.hiyo.hgimage.oss.b.a;     // Catch: Throwable -> L27
        if (r11.a(r0) == false) goto L24;
        r4 = r11.b();     // Catch: Throwable -> L27
        goto L11
    L24:
        d.c(r9, new NotSupportParams(r0), false, 2, null);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        Result.a r12 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        goto L6
    L37:
        return;
    }

    private final String d(Uri.Builder r4, d r5, ImgTransformFormat r6, ImageData<?> r7) {
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        b r1 = (b) r0.next();
        if (r1.a(r6) == false) goto L4;
        r1.b(r5, r7, r4);
        goto L4
    L8:
        String r8 = r4.build().toString();
        Intrinsics.checkNotNullExpressionValue(r8, "newUrlBuilder.build().toString()");
        return r8;
    }

    private final String e(String r8) {
        int r0 = h.n0(r8, this.a, 0, false, 6, null);
        if (r0 <= 0) goto L9;
        int r1 = h.h0(r8, this.a, 0, false, 6, null);
        if (r1 == r0) goto L10;
        if (r1 <= 0) goto L11;
        String r2 = r8.substring(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).substring(startIndex)");
        StringBuilder r3 = new StringBuilder();
        String r9 = r8.substring(0, r1);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String…ing(startIndex, endIndex)");
        r3.append(r9);
        r3.append(r2);
        return r3.toString();
    L11:
        return r8;
    L10:
        return r8;
    L9:
        return r8;
    }

    private final String f(String r9) {
        if (h.P(r9, "null", false, 2, null) == false) goto L5;
        return "";
    L5:
        if (h.P(r9, this.a, false, 2, null) == false) goto L7;
        return "";
    L7:
        if (h.P(r9, '/' + this.a, false, 2, null) == true) goto L17;
        int r0 = h.h0(r9, this.a, 0, false, 6, null);
        if (r0 <= 0) goto L15;
        String r10 = r9.substring(0, r0);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String…ing(startIndex, endIndex)");
        return r10;
    L15:
        return r9;
    L17:
        return "";
    }

    @Override // com.hiyo.hgimage.urlhandler.c
    @Nullable
    public Pair<Integer, Integer> a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        d r0 = new d();     // Catch: Exception -> L9
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "parse(url)");     // Catch: Exception -> L9
        c(r4, r0);     // Catch: Exception -> L9
        com.hiyo.hgimage.oss.a r5 = r0.e(OssResizeParamProcessor.class);     // Catch: Exception -> L9
        if (r5 == null) goto L7;
        OssResizeParamProcessor r1 = (OssResizeParamProcessor) r5;     // Catch: Exception -> L9
        return o.a(Integer.valueOf(((OssResizeParamProcessor) r5).d()), Integer.valueOf(((OssResizeParamProcessor) r5).c()));
    L7:
        return null;
    L12:
        return null;
    }

    @Override // com.hiyo.hgimage.urlhandler.c
    @Nullable
    public String b(@NotNull ImageData<?> r10, @NotNull ImgTransformFormat r11) {
        Intrinsics.checkNotNullParameter(r10, "imageData");
        Intrinsics.checkNotNullParameter(r11, "formatInfo");
        Object r0 = r10.s();
        if ((r0 instanceof String) == true) goto L5;
        return null;
    L5:
        String r1 = (String) r0;
        if (r1.length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        return r1;
    L12:
        if (h.P(r1, "http", false, 2, null) == false) goto L14;
        String r3 = e(r1);     // Catch: Exception -> L47
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L47
        if (r11 == ImgTransformFormat.ORIGIN) goto L18;
        d r5 = new d();     // Catch: Exception -> L47
        Intrinsics.checkNotNullExpressionValue(r4, "uri");     // Catch: Exception -> L47
        c(r4, r5);     // Catch: Exception -> L47
        if (r10.G() <= 0) goto L26;
        if (r10.o() <= 0) goto L26;
        OssResizeParamProcessor r6 = new OssResizeParamProcessor(r10.G(), r10.o());     // Catch: Exception -> L47
    L24:
        r5.a(r6, false);     // Catch: Exception -> L47
    L37:
        if (r11 != ImgTransformFormat.WEBP) goto L39;
    L40:
        d.c(r5, new com.hiyo.hgimage.oss.b(), false, 2, null);     // Catch: Exception -> L47
    L41:
        Iterator<T> r7 = r10.w().iterator();     // Catch: Exception -> L47
    L43:
        if (r7.hasNext() == false) goto L45;
        d.c(r5, (com.hiyo.hgimage.oss.a) r7.next(), false, 2, null);     // Catch: Exception -> L47
        goto L43
    L45:
        Uri.Builder r8 = new Uri.Builder().scheme(r4.getScheme()).path(r4.getPath()).authority(r4.getAuthority());     // Catch: Exception -> L47
        Intrinsics.checkNotNullExpressionValue(r8, "newUrlBuilder");     // Catch: Exception -> L47
        return d(r8, r5, r11, r10);
    L39:
        if (r11 != ImgTransformFormat.HEIF) goto L41;
    L26:
        if (r10.j() == true) goto L32;
        if (r10.o() != Integer.MIN_VALUE) goto L32;
        if (r10.G() <= 0) goto L32;
    L35:
        r6 = new OssResizeParamProcessor(r10.G(), r10.o());     // Catch: Exception -> L47
    L32:
        if (r10.G() != Integer.MIN_VALUE) goto L37;
        if (r10.o() <= 0) goto L37;
    L18:
        return f(r3);
    L47:
        e = move-exception;
        j r12 = RuntimeContextKt.e();
        if (r12 == null) goto L51;
        r12.error(this.c, "getRealRequestUrl error", e);
    L51:
        return r1;
    L14:
        return f(r1);
    L8:
        r2 = false;
        goto L9
    }
}
