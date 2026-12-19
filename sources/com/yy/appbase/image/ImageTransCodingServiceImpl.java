package com.yy.appbase.image;

import android.net.Uri;
import android.os.Build;
import android.widget.ImageView;
import com.hiyo.grace.Grace;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.hiyo.grace.t0;
import com.hiyo.grace.u;
import com.hiyo.hgimage.HGImageModuleDef;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.ImageResizeConfig;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.api.ImgTransformFormat;
import com.hiyo.hgimage.q;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GrowthConfig;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class ImageTransCodingServiceImpl implements q {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;
    private boolean d;

    public ImageTransCodingServiceImpl() {
        this.a = kotlin.k.b(ImageTransCodingServiceImpl$mUseWebpFlag$2.INSTANCE);
        this.b = kotlin.k.b(ImageTransCodingServiceImpl$deviceName$2.INSTANCE);
        this.c = kotlin.k.b(ImageTransCodingServiceImpl$heifTestFlag$2.INSTANCE);
        this.d = true;
    }

    private final boolean c(ImageView r2) {
        if (i() == true) goto L5;
        return true;
    L5:
        if ((r2 instanceof RecycleImageView) == true) goto L7;
        return true;
    L7:
        if (((RecycleImageView) r2).h() == true) goto L13;
        return false;
    L13:
        return true;
    }

    private final boolean d(String r5, ImageData<?> r6) {
        if (j() == true) goto L5;
        return false;
    L5:
        int r0 = r6.o();
        if (1 > r0) goto L9;
        if (r0 >= 65) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == true) goto L36;
        int r7 = r6.G();
        if (1 > r7) goto L15;
        if (r7 >= 65) goto L15;
        boolean r8 = true;
    L16:
        if (r8 == true) goto L36;
        if (com.yy.base.utils.g.e() == false) goto L29;
        if (g() != 0) goto L24;
        return false;
    L24:
        if (g() == 1) goto L32;
        if (com.yy.base.g.e != 1) goto L32;
        return false;
    L32:
        if ((o.o(r5) | o.q(r5)) == true) goto L35;
        return false;
    L35:
        return l(r5);
    L29:
        if (com.yy.base.g.e != 1) goto L32;
        return false;
    L15:
        r8 = false;
    L36:
        return false;
    L9:
        r1 = false;
        goto L10
    }

    private final boolean e(String r2) {
        if (o.o(r2) == false) goto L5;
        return true;
    L5:
        if (o.q(r2) == false) goto L7;
        return true;
    L7:
        if (o.l(r2) == true) goto L14;
        return false;
    L14:
        return true;
    }

    private final String f() {
        return (String) this.b.getValue();
    }

    private final int g() {
        return ((Number) this.c.getValue()).intValue();
    }

    private final String h(String r6) {
        Grace r1 = com.yy.base.okhttp.g.r();     // Catch: Exception -> L11
        t0 r2 = r1.E();     // Catch: Exception -> L11
        if (r2 == null) goto L8;
        u r3 = r1.k();     // Catch: Exception -> L11
        BizScenc r4 = BizScenc.IMAGELOADER;     // Catch: Exception -> L11
        Intrinsics.e(r6);     // Catch: Exception -> L11
        t0.b r7 = r2.e(r3, r4, r6, "");     // Catch: Exception -> L11
        if (r7 == null) goto L8;
        String r8 = r7.b();     // Catch: Exception -> L11
    L9:
        return Uri.parse(r8).getHost();
    L8:
        r8 = null;
    L11:
        return null;
    }

    private final boolean i() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    private final boolean j() {
        if (this.d == true) goto L5;
    L7:
        return false;
    L5:
        if (HgImageLoader.b(HGImageModuleDef.HEIF) == false) goto L7;
        return true;
    }

    private final boolean k(String r7) {
        if (r7 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        return false;
    L12:
        if (kotlin.text.h.P(r7, "http://o-", false, 2, null) == false) goto L14;
    L21:
        boolean r3 = true;
    L22:
        if (r3 == true) goto L24;
    L26:
        if (r3 == true) goto L28;
    L30:
        if (r3 == true) goto L32;
    L34:
        if (r3 == true) goto L36;
    L38:
        if (r3 == true) goto L40;
    L42:
        if (r3 == true) goto L44;
    L46:
        if (r3 == false) goto L51;
        if (kotlin.text.h.U(r7, "olaparty.com", false, 2, null) == false) goto L51;
        return true;
    L51:
        if (kotlin.text.h.P(r7, "http://kaixindou.kaixindou.net/", false, 2, null) == false) goto L53;
    L60:
        boolean r4 = true;
    L61:
        if (r4 == false) goto L63;
        return true;
    L63:
        if (r3 == true) goto L65;
    L67:
        return false;
    L65:
        if (t1.i(r7) == false) goto L67;
        return true;
    L53:
        if (kotlin.text.h.P(r7, "https://kaixindou.kaixindou.net/", false, 2, null) == true) goto L60;
        if (kotlin.text.h.P(r7, "http://kaixindou-yd.kaixindou.net/", false, 2, null) == true) goto L60;
        if (kotlin.text.h.P(r7, "https://kaixindou-yd.kaixindou.net/", false, 2, null) == true) goto L60;
        r4 = false;
        goto L61
    L44:
        if (kotlin.text.h.U(r7, ".duowan.com", false, 2, null) == false) goto L46;
        return true;
    L40:
        if (kotlin.text.h.U(r7, ".vparty.net", false, 2, null) == false) goto L42;
        return true;
    L36:
        if (kotlin.text.h.U(r7, ".olaparty.com", false, 2, null) == false) goto L38;
        return true;
    L32:
        if (kotlin.text.h.U(r7, ".moschat.com", false, 2, null) == false) goto L34;
        return true;
    L28:
        if (kotlin.text.h.U(r7, ".bolohi.net", false, 2, null) == false) goto L30;
        return true;
    L24:
        if (kotlin.text.h.U(r7, ".ihago.net", false, 2, null) == false) goto L26;
        return true;
    L14:
        if (kotlin.text.h.P(r7, "https://o-", false, 2, null) == true) goto L21;
        if (kotlin.text.h.P(r7, "https://ovo.o", false, 2, null) == true) goto L21;
        if (kotlin.text.h.P(r7, "http://ovo.o", false, 2, null) == true) goto L21;
        r3 = false;
        goto L22
    L5:
        if (r7.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final boolean l(String r8) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH);
        if ((r0 instanceof GrowthConfig) == false) goto L5;
        GrowthConfig r1 = (GrowthConfig) r0;
    L6:
        if (r1 == null) goto L8;
        GrowthConfig.ImageLoaderConfig r2 = r1.b;
    L10:
        if (r2 == null) goto L58;
        int r3 = Build.VERSION.SDK_INT;
        GrowthConfig.ImageLoaderConfig r4 = r1.b;
        Intrinsics.e(r4);
        if (r3 >= r4.minSdkVersion) goto L15;
        this.d = false;
        return false;
    L15:
        GrowthConfig.ImageLoaderConfig r5 = r1.b;
        Intrinsics.e(r5);
        GrowthConfig.ImageLoaderConfig.a r6 = r5.heif;
        if (r6 == null) goto L58;
        if (r6.a == true) goto L20;
        return false;
    L20:
        List<String> r7 = r6.d;
        if (r7 != null) goto L23;
    L25:
        boolean r9 = false;
    L26:
        if (r9 == false) goto L29;
        this.d = false;
        return false;
    L29:
        List<String> r10 = r6.b;
        if (r10 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue(r10, "blackList");
        Iterator<T> r11 = r10.iterator();
    L33:
        if (r11.hasNext() == false) goto L42;
        String r12 = (String) r11.next();
        if (r8 == null) goto L39;
        Intrinsics.checkNotNullExpressionValue(r12, "u");
        if (kotlin.text.h.U(r8, r12, false, 2, null) != true) goto L39;
        boolean r13 = true;
    L40:
        if (r13 == false) goto L33;
        return false;
    L39:
        r13 = false;
    L42:
        List<Long> r14 = r6.e;
        if (r14 != null) goto L45;
    L47:
        boolean r15 = false;
    L48:
        if (r15 == false) goto L50;
        return false;
    L50:
        String r16 = h(r8);
        List<String> r17 = r6.c;
        if (r17 == null) goto L58;
        Intrinsics.checkNotNullExpressionValue(r17, "supportHost");
        Iterator<T> r18 = r17.iterator();
    L54:
        if (r18.hasNext() == false) goto L58;
        if (((String) r18.next()).equals(r16) == false) goto L54;
        return true;
    L45:
        if (r14.contains(Long.valueOf(com.yy.appbase.account.b.n())) != true) goto L47;
        r15 = true;
        goto L48
    L23:
        if (r7.contains(f()) != true) goto L25;
        r9 = true;
    L58:
        return false;
    L8:
        r2 = null;
        goto L10
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.hiyo.hgimage.q
    @Nullable
    public ImageResizeConfig a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH);
        if ((r0 instanceof GrowthConfig) == false) goto L5;
        GrowthConfig r1 = (GrowthConfig) r0;
    L6:
        if (r1 == null) goto L11;
        GrowthConfig.ImageResizeConfig r2 = r1.c;
        if (r2 == null) goto L11;
        return new ImageResizeConfig(r2.enable, r2.levelList);
    L11:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.hiyo.hgimage.q
    @NotNull
    public ImgTransformFormat b(@NotNull ImageData<?> r6) {
        Intrinsics.checkNotNullParameter(r6, "imageData");
        Object r0 = r6.s();
        if ((r0 instanceof String) == false) goto L5;
        String r1 = (String) r0;
        if (kotlin.text.h.P(r1, "http", false, 2, null) == false) goto L9;
        ImageView r2 = r6.B();
        if (o.r(r1) == false) goto L15;
        return ImgTransformFormat.ORIGIN;
    L15:
        if ((p1.E(r1) | (!k(r1))) == true) goto L17;
        ImgTransformFormat r3 = r6.n();
        if (r3 == null) goto L22;
        return r3;
    L22:
        if (c(r2) == true) goto L26;
        return ImgTransformFormat.RESIZE_ONLY;
    L26:
        if (d(r1, r6) == false) goto L30;
        return ImgTransformFormat.HEIF;
    L30:
        if (e(r1) == false) goto L34;
        return ImgTransformFormat.WEBP;
    L34:
        return ImgTransformFormat.RESIZE_ONLY;
    L17:
        return ImgTransformFormat.ORIGIN;
    L9:
        return ImgTransformFormat.ORIGIN;
    L5:
        return ImgTransformFormat.ORIGIN;
    }
}
