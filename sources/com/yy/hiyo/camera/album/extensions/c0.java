package com.yy.hiyo.camera.album.extensions;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.media.MediaMetadataRetriever;
import android.os.StatFs;
import com.yy.base.utils.x1;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c0 {
    public static final boolean A(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        boolean r0 = kotlin.text.h.x(r3, ".jpg", true);
        return kotlin.text.h.x(r3, ".jpeg", true) | r0;
    }

    public static final boolean B(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (y(r1) == false) goto L5;
    L14:
        return true;
    L5:
        if (G(r1) == true) goto L14;
        if (x(r1) == true) goto L14;
        if (C(r1) == true) goto L14;
        if (D(r1) == true) goto L14;
        return false;
    }

    public static final boolean C(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        String[] r0 = com.yy.hiyo.camera.base.ablum.helpers.b.g();
        int r1 = r0.length;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L12;
        if (kotlin.text.h.x(r6, r0[r3], true) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L12:
        return false;
    }

    public static final boolean D(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return kotlin.text.h.x(r2, ".svg", true);
    }

    public static final boolean E(@NotNull String r3, @NotNull Set<String> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "excludedPaths");
        if ((r4 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L6;
        if (kotlin.text.h.N(r3, (String) r5.next(), true) == false) goto L9;
        return true;
    L6:
        return false;
    L5:
        if (r4.isEmpty() == false) goto L7;
        goto L6
    }

    public static final boolean F(@NotNull String r3, @NotNull Set<String> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "includedPaths");
        if ((r4 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L6;
        if (kotlin.text.h.N(r3, (String) r5.next(), true) == false) goto L9;
        return true;
    L6:
        return false;
    L5:
        if (r4.isEmpty() == false) goto L7;
        goto L6
    }

    public static final boolean G(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        String[] r0 = com.yy.hiyo.camera.base.ablum.helpers.b.h();
        int r1 = r0.length;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L12;
        if (kotlin.text.h.x(r6, r0[r3], true) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L12:
        return false;
    }

    public static final boolean H(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (G(r4) == false) goto L5;
    L6:
        return true;
    L5:
        if (kotlin.text.h.P(r(r4), "video", false, 2, null) == true) goto L6;
        return false;
    }

    public static final boolean I(@NotNull String r5, @NotNull Set<String> r6, @NotNull Set<String> r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "excludedPaths");
        Intrinsics.checkNotNullParameter(r7, "includedPaths");
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return false;
    L8:
        File r1 = new File(r5);
        if (r8 == true) goto L14;
        if (r1.isHidden() == false) goto L14;
        return false;
    L14:
        if (r7.contains(r5) == false) goto L16;
        return true;
    L16:
        if (r8 == false) goto L18;
        boolean r3 = false;
    L19:
        if (r8 == true) goto L23;
        if (r3 == false) goto L23;
    L24:
        return false;
    L23:
        if (r6.contains(r5) == true) goto L24;
        if (F(r5, r7) == false) goto L29;
        return true;
    L29:
        if (E(r5, r6) == true) goto L24;
        if (r8 == false) goto L33;
        return true;
    L33:
        if (r1.isDirectory() == true) goto L35;
        return true;
    L35:
        if (Intrinsics.c(r1.getCanonicalFile(), r1.getAbsoluteFile()) == false) goto L48;
        if (r3 == false) goto L38;
    L41:
        boolean r9 = true;
    L42:
        if (r9 == true) goto L44;
        r9 = y.b(r1);
    L44:
        if (r9 == true) goto L24;
        return true;
    L38:
        if (kotlin.text.h.U(r5, "/.", false, 2, null) == true) goto L41;
        r9 = false;
        goto L42
    L48:
        return true;
    L18:
        r3 = new File(r5, ".nomedia").exists();
        goto L19
    L5:
        r0 = false;
        goto L6
    }

    public static final boolean a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return new Regex("[0-9]+").matches(r2);
    }

    public static final boolean b(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return y.b(new File(r1));
    }

    public static final long c(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        StatFs r0 = new StatFs(r5);
        return r0.getBlockSizeLong() * r0.getAvailableBlocksLong();
    }

    @NotNull
    public static final String d(@NotNull String r4, @NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "context");
        if (kotlin.text.h.P(r4, ContextKt.v(r5), false, 2, null) == false) goto L6;
        return ContextKt.v(r5);
    L6:
        if (Context_storageKt.r(r5, r4) == false) goto L9;
        return ContextKt.N(r5);
    L9:
        if (Context_storageKt.q(r5, r4) == true) goto L15;
        return "/";
    L15:
        return ContextKt.F(r5);
    }

    @NotNull
    public static final Bitmap.CompressFormat e(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        String r2 = n(r1).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase()");
        if (Intrinsics.c(r2, "png") == false) goto L6;
        return Bitmap.CompressFormat.PNG;
    L6:
        if (Intrinsics.c(r2, "webp") == false) goto L9;
        return Bitmap.CompressFormat.WEBP;
    L9:
        return Bitmap.CompressFormat.JPEG;
    }

    @NotNull
    public static final String f(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        String r1 = new File(r3).getCanonicalPath();     // Catch: IOException -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "File(this).canonicalPath");     // Catch: IOException -> L5
        String r2 = r1.toLowerCase();     // Catch: IOException -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase()");     // Catch: IOException -> L5
        return r2;
    L5:
        String r4 = r3.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase()");
        return r4;
    }

    @Nullable
    public static final String g(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Integer r2 = j(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return z.d(r2.intValue());
    }

    @Nullable
    public static final String h(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        MediaMetadataRetriever r0 = new MediaMetadataRetriever();     // Catch: Exception -> L5
        r0.setDataSource(r1);     // Catch: Exception -> L5
        return r0.extractMetadata(1);
    L5:
        return null;
    }

    @Nullable
    public static final String i(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        MediaMetadataRetriever r0 = new MediaMetadataRetriever();     // Catch: Exception -> L5
        r0.setDataSource(r1);     // Catch: Exception -> L5
        return r0.extractMetadata(2);
    L5:
        return null;
    }

    @Nullable
    public static final Integer j(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        MediaMetadataRetriever r0 = new MediaMetadataRetriever();     // Catch: Exception -> L5
        r0.setDataSource(r4);     // Catch: Exception -> L5
        return Integer.valueOf((int) (Long.parseLong(r0.extractMetadata(9)) / ((long) 1000)));
    L5:
        return null;
    }

    @NotNull
    public static final String k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        File r0 = new File(r2);
        return r0.getAbsolutePath() + r0.lastModified();
    }

    @NotNull
    public static final com.bumptech.glide.signature.d l(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new com.bumptech.glide.signature.d(k(r1));
    }

    @Nullable
    public static final String m(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        MediaMetadataRetriever r0 = new MediaMetadataRetriever();     // Catch: Exception -> L5
        r0.setDataSource(r1);     // Catch: Exception -> L5
        return r0.extractMetadata(7);
    L5:
        return null;
    }

    @NotNull
    public static final String n(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        String r8 = r7.substring(kotlin.text.h.n0(r7, ".", 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).substring(startIndex)");
        return r8;
    }

    @NotNull
    public static final String o(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        String r8 = r7.substring(kotlin.text.h.n0(r7, "/", 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(r8, "this as java.lang.String).substring(startIndex)");
        return r8;
    }

    @NotNull
    public static final String p(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        if (kotlin.text.h.U(r8, "/", false, 2, null) == true) goto L5;
        return r8;
    L5:
        String r9 = r8.substring(0, kotlin.text.h.h0(r8, "/", 0, false, 6, null));
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String…ing(startIndex, endIndex)");
        return r9 + "/*";
    }

    @Nullable
    public static final Point q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        BitmapFactory.Options r0 = new BitmapFactory.Options();
        r0.inJustDecodeBounds = true;
        x1.e(r2, r0);
        int r3 = r0.outWidth;
        int r1 = r0.outHeight;
        if (r3 <= 0) goto L6;
        if (r1 <= 0) goto L6;
        return new Point(r0.outWidth, r0.outHeight);
    L6:
        return null;
    }

    @NotNull
    public static final String r(@NotNull String r16) {
        Intrinsics.checkNotNullParameter(r16, "<this>");
        HashMap r0 = new HashMap();
        r0.put("323", "text/h323");
        r0.put("3g2", "video/3gpp2");
        r0.put("3gp", "video/3gpp");
        r0.put("3gp2", "video/3gpp2");
        r0.put("3gpp", "video/3gpp");
        r0.put("7z", "application/x-7z-compressed");
        r0.put("aa", "audio/audible");
        r0.put("aac", "audio/aac");
        r0.put("aaf", "application/octet-stream");
        r0.put("aax", "audio/vnd.audible.aax");
        r0.put("ac3", "audio/ac3");
        r0.put("aca", "application/octet-stream");
        r0.put("accda", "application/msaccess.addin");
        r0.put("accdb", "application/msaccess");
        r0.put("accdc", "application/msaccess.cab");
        r0.put("accde", "application/msaccess");
        r0.put("accdr", "application/msaccess.runtime");
        r0.put("accdt", "application/msaccess");
        r0.put("accdw", "application/msaccess.webapplication");
        r0.put("accft", "application/msaccess.ftemplate");
        r0.put("acx", "application/internet-property-stream");
        r0.put("addin", "text/xml");
        r0.put("ade", "application/msaccess");
        r0.put("adobebridge", "application/x-bridge-url");
        r0.put("adp", "application/msaccess");
        r0.put("adt", "audio/vnd.dlna.adts");
        r0.put("adts", "audio/aac");
        r0.put("afm", "application/octet-stream");
        r0.put("ai", "application/postscript");
        r0.put("aif", "audio/aiff");
        r0.put("aifc", "audio/aiff");
        r0.put("aiff", "audio/aiff");
        r0.put("air", "application/vnd.adobe.air-application-installer-package+zip");
        r0.put("amc", "application/mpeg");
        r0.put("anx", "application/annodex");
        r0.put("apk", "application/vnd.android.package-archive");
        r0.put("application", "application/x-ms-application");
        r0.put("art", "image/x-jg");
        r0.put("asa", "application/xml");
        r0.put("asax", "application/xml");
        r0.put("ascx", "application/xml");
        r0.put("asd", "application/octet-stream");
        r0.put("asf", "video/x-ms-asf");
        r0.put("ashx", "application/xml");
        r0.put("asi", "application/octet-stream");
        r0.put("asm", "text/plain");
        r0.put("asmx", "application/xml");
        r0.put("aspx", "application/xml");
        r0.put("asr", "video/x-ms-asf");
        r0.put("asx", "video/x-ms-asf");
        r0.put("atom", "application/atom+xml");
        r0.put("au", "audio/basic");
        r0.put("avi", "video/x-msvideo");
        r0.put("axa", "audio/annodex");
        r0.put("axs", "application/olescript");
        r0.put("axv", "video/annodex");
        r0.put("bas", "text/plain");
        r0.put("bcpio", "application/x-bcpio");
        r0.put("bin", "application/octet-stream");
        r0.put("bmp", "image/bmp");
        r0.put("c", "text/plain");
        r0.put("cab", "application/octet-stream");
        r0.put("caf", "audio/x-caf");
        r0.put("calx", "application/vnd.ms-office.calx");
        r0.put("cat", "application/vnd.ms-pki.seccat");
        r0.put("cc", "text/plain");
        r0.put("cd", "text/plain");
        r0.put("cdda", "audio/aiff");
        r0.put("cdf", "application/x-cdf");
        r0.put("cer", "application/x-x509-ca-cert");
        r0.put("cfg", "text/plain");
        r0.put("chm", "application/octet-stream");
        r0.put("class", "application/x-java-applet");
        r0.put("clp", "application/x-msclip");
        r0.put("cmd", "text/plain");
        r0.put("cmx", "image/x-cmx");
        r0.put("cnf", "text/plain");
        r0.put("cod", "image/cis-cod");
        r0.put("config", "application/xml");
        r0.put("contact", "text/x-ms-contact");
        r0.put("coverage", "application/xml");
        r0.put("cpio", "application/x-cpio");
        r0.put("cpp", "text/plain");
        r0.put("crd", "application/x-mscardfile");
        r0.put("crl", "application/pkix-crl");
        r0.put("crt", "application/x-x509-ca-cert");
        r0.put("cs", "text/plain");
        r0.put("csdproj", "text/plain");
        r0.put("csh", "application/x-csh");
        r0.put("csproj", "text/plain");
        r0.put("css", "text/css");
        r0.put("csv", "text/csv");
        r0.put("cur", "application/octet-stream");
        r0.put("cxx", "text/plain");
        r0.put("dat", "application/octet-stream");
        r0.put("datasource", "application/xml");
        r0.put("dbproj", "text/plain");
        r0.put("dcr", "application/x-director");
        r0.put("def", "text/plain");
        r0.put("deploy", "application/octet-stream");
        r0.put("der", "application/x-x509-ca-cert");
        r0.put("dgml", "application/xml");
        r0.put("dib", "image/bmp");
        r0.put("dif", "video/x-dv");
        r0.put("dir", "application/x-director");
        r0.put("disco", "text/xml");
        r0.put("divx", "video/divx");
        r0.put("dll", "application/x-msdownload");
        r0.put("dll.config", "text/xml");
        r0.put("dlm", "text/dlm");
        r0.put("dng", "image/x-adobe-dng");
        r0.put("doc", "application/msword");
        r0.put("docm", "application/vnd.ms-word.document.macroEnabled.12");
        r0.put("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        r0.put("dot", "application/msword");
        r0.put("dotm", "application/vnd.ms-word.template.macroEnabled.12");
        r0.put("dotx", "application/vnd.openxmlformats-officedocument.wordprocessingml.template");
        r0.put("dsp", "application/octet-stream");
        r0.put("dsw", "text/plain");
        r0.put("dtd", "text/xml");
        r0.put("dtsconfig", "text/xml");
        r0.put("dv", "video/x-dv");
        r0.put("dvi", "application/x-dvi");
        r0.put("dwf", "drawing/x-dwf");
        r0.put("dwp", "application/octet-stream");
        r0.put("dxr", "application/x-director");
        r0.put("eml", "message/rfc822");
        r0.put("emz", "application/octet-stream");
        r0.put("eot", "application/vnd.ms-fontobject");
        r0.put("eps", "application/postscript");
        r0.put("etl", "application/etl");
        r0.put("etx", "text/x-setext");
        r0.put("evy", "application/envoy");
        r0.put("exe", "application/octet-stream");
        r0.put("exe.config", "text/xml");
        r0.put("fdf", "application/vnd.fdf");
        r0.put("fif", "application/fractals");
        r0.put("filters", "application/xml");
        r0.put("fla", "application/octet-stream");
        r0.put("flac", "audio/flac");
        r0.put("flr", "x-world/x-vrml");
        r0.put("flv", "video/x-flv");
        r0.put("fsscript", "application/fsharp-script");
        r0.put("fsx", "application/fsharp-script");
        r0.put("generictest", "application/xml");
        r0.put("gif", "image/gif");
        r0.put("group", "text/x-ms-group");
        r0.put("gsm", "audio/x-gsm");
        r0.put("gtar", "application/x-gtar");
        r0.put("gz", "application/x-gzip");
        r0.put("h", "text/plain");
        r0.put("hdf", "application/x-hdf");
        r0.put("hdml", "text/x-hdml");
        r0.put("hhc", "application/x-oleobject");
        r0.put("hhk", "application/octet-stream");
        r0.put("hhp", "application/octet-stream");
        r0.put("hlp", "application/winhlp");
        r0.put("hpp", "text/plain");
        r0.put("hqx", "application/mac-binhex40");
        r0.put("hta", "application/hta");
        r0.put("htc", "text/x-component");
        r0.put("htm", "text/html");
        r0.put("html", "text/html");
        r0.put("htt", "text/webviewhtml");
        r0.put("hxa", "application/xml");
        r0.put("hxc", "application/xml");
        r0.put("hxd", "application/octet-stream");
        r0.put("hxe", "application/xml");
        r0.put("hxf", "application/xml");
        r0.put("hxh", "application/octet-stream");
        r0.put("hxi", "application/octet-stream");
        r0.put("hxk", "application/xml");
        r0.put("hxq", "application/octet-stream");
        r0.put("hxr", "application/octet-stream");
        r0.put("hxs", "application/octet-stream");
        r0.put("hxt", "text/html");
        r0.put("hxv", "application/xml");
        r0.put("hxw", "application/octet-stream");
        r0.put("hxx", "text/plain");
        r0.put("i", "text/plain");
        r0.put("ico", "image/x-icon");
        r0.put("ics", "text/calendar");
        r0.put("idl", "text/plain");
        r0.put("ief", "image/ief");
        r0.put("iii", "application/x-iphone");
        r0.put("inc", "text/plain");
        r0.put("inf", "application/octet-stream");
        r0.put("ini", "text/plain");
        r0.put("inl", "text/plain");
        r0.put("ins", "application/x-internet-signup");
        r0.put("ipa", "application/x-itunes-ipa");
        r0.put("ipg", "application/x-itunes-ipg");
        r0.put("ipproj", "text/plain");
        r0.put("ipsw", "application/x-itunes-ipsw");
        r0.put("iqy", "text/x-ms-iqy");
        r0.put("isp", "application/x-internet-signup");
        r0.put("ite", "application/x-itunes-ite");
        r0.put("itlp", "application/x-itunes-itlp");
        r0.put("itms", "application/x-itunes-itms");
        r0.put("itpc", "application/x-itunes-itpc");
        r0.put("ivf", "video/x-ivf");
        r0.put("jar", "application/java-archive");
        r0.put("java", "application/octet-stream");
        r0.put("jck", "application/liquidmotion");
        r0.put("jcz", "application/liquidmotion");
        r0.put("jfif", "image/pjpeg");
        r0.put("jnlp", "application/x-java-jnlp-file");
        r0.put("jpb", "application/octet-stream");
        r0.put("jpe", "image/jpeg");
        r0.put("jpeg", "image/jpeg");
        r0.put("jpg", "image/jpeg");
        r0.put("js", "application/javascript");
        r0.put("json", "application/json");
        r0.put("jsx", "text/jscript");
        r0.put("jsxbin", "text/plain");
        r0.put("latex", "application/x-latex");
        r0.put("library-ms", "application/windows-library+xml");
        r0.put("lit", "application/x-ms-reader");
        r0.put("loadtest", "application/xml");
        r0.put("lpk", "application/octet-stream");
        r0.put("lsf", "video/x-la-asf");
        r0.put("lst", "text/plain");
        r0.put("lsx", "video/x-la-asf");
        r0.put("lzh", "application/octet-stream");
        r0.put("m13", "application/x-msmediaview");
        r0.put("m14", "application/x-msmediaview");
        r0.put("m1v", "video/mpeg");
        r0.put("m2t", "video/vnd.dlna.mpeg-tts");
        r0.put("m2ts", "video/vnd.dlna.mpeg-tts");
        r0.put("m2v", "video/mpeg");
        r0.put("m3u", "audio/x-mpegurl");
        r0.put("m3u8", "audio/x-mpegurl");
        r0.put("m4a", "audio/m4a");
        r0.put("m4b", "audio/m4b");
        r0.put("m4p", "audio/m4p");
        r0.put("m4r", "audio/x-m4r");
        r0.put("m4v", "video/x-m4v");
        r0.put("mac", "image/x-macpaint");
        r0.put("mak", "text/plain");
        r0.put("man", "application/x-troff-man");
        r0.put("manifest", "application/x-ms-manifest");
        r0.put("map", "text/plain");
        r0.put("master", "application/xml");
        r0.put("mda", "application/msaccess");
        r0.put("mdb", "application/x-msaccess");
        r0.put("mde", "application/msaccess");
        r0.put("mdp", "application/octet-stream");
        r0.put("me", "application/x-troff-me");
        r0.put("mfp", "application/x-shockwave-flash");
        r0.put("mht", "message/rfc822");
        r0.put("mhtml", "message/rfc822");
        r0.put("mid", "audio/mid");
        r0.put("midi", "audio/mid");
        r0.put("mix", "application/octet-stream");
        r0.put("mk", "text/plain");
        r0.put("mkv", "video/x-matroska");
        r0.put("mmf", "application/x-smaf");
        r0.put("mno", "text/xml");
        r0.put("mny", "application/x-msmoney");
        r0.put("mod", "video/mpeg");
        r0.put("mov", "video/quicktime");
        r0.put("movie", "video/x-sgi-movie");
        r0.put("mp2", "video/mpeg");
        r0.put("mp2v", "video/mpeg");
        r0.put("mp3", "audio/mpeg");
        r0.put("mp4", "video/mp4");
        r0.put("mp4v", "video/mp4");
        r0.put("mpa", "video/mpeg");
        r0.put("mpe", "video/mpeg");
        r0.put("mpeg", "video/mpeg");
        r0.put("mpf", "application/vnd.ms-mediapackage");
        r0.put("mpg", "video/mpeg");
        r0.put("mpp", "application/vnd.ms-project");
        r0.put("mpv2", "video/mpeg");
        r0.put("mqv", "video/quicktime");
        r0.put("ms", "application/x-troff-ms");
        r0.put("msi", "application/octet-stream");
        r0.put("mso", "application/octet-stream");
        r0.put("mts", "video/vnd.dlna.mpeg-tts");
        r0.put("mtx", "application/xml");
        r0.put("mvb", "application/x-msmediaview");
        r0.put("mvc", "application/x-miva-compiled");
        r0.put("mxp", "application/x-mmxp");
        r0.put("nc", "application/x-netcdf");
        r0.put("nsc", "video/x-ms-asf");
        r0.put("nws", "message/rfc822");
        r0.put("ocx", "application/octet-stream");
        r0.put("oda", "application/oda");
        r0.put("odb", "application/vnd.oasis.opendocument.database");
        r0.put("odc", "application/vnd.oasis.opendocument.chart");
        r0.put("odf", "application/vnd.oasis.opendocument.formula");
        r0.put("odg", "application/vnd.oasis.opendocument.graphics");
        r0.put("odh", "text/plain");
        r0.put("odi", "application/vnd.oasis.opendocument.image");
        r0.put("odl", "text/plain");
        r0.put("odm", "application/vnd.oasis.opendocument.text-master");
        r0.put("odp", "application/vnd.oasis.opendocument.presentation");
        r0.put("ods", "application/vnd.oasis.opendocument.spreadsheet");
        r0.put("odt", "application/vnd.oasis.opendocument.text");
        r0.put("oga", "audio/ogg");
        r0.put("ogg", "audio/ogg");
        r0.put("ogv", "video/ogg");
        r0.put("ogx", "application/ogg");
        r0.put("one", "application/onenote");
        r0.put("onea", "application/onenote");
        r0.put("onepkg", "application/onenote");
        r0.put("onetmp", "application/onenote");
        r0.put("onetoc", "application/onenote");
        r0.put("onetoc2", "application/onenote");
        r0.put("opus", "audio/ogg");
        r0.put("orderedtest", "application/xml");
        r0.put("osdx", "application/opensearchdescription+xml");
        r0.put("otf", "application/font-sfnt");
        r0.put("otg", "application/vnd.oasis.opendocument.graphics-template");
        r0.put("oth", "application/vnd.oasis.opendocument.text-web");
        r0.put("otp", "application/vnd.oasis.opendocument.presentation-template");
        r0.put("ots", "application/vnd.oasis.opendocument.spreadsheet-template");
        r0.put("ott", "application/vnd.oasis.opendocument.text-template");
        r0.put("oxt", "application/vnd.openofficeorg.extension");
        r0.put("p10", "application/pkcs10");
        r0.put("p12", "application/x-pkcs12");
        r0.put("p7b", "application/x-pkcs7-certificates");
        r0.put("p7c", "application/pkcs7-mime");
        r0.put("p7m", "application/pkcs7-mime");
        r0.put("p7r", "application/x-pkcs7-certreqresp");
        r0.put("p7s", "application/pkcs7-signature");
        r0.put("pbm", "image/x-portable-bitmap");
        r0.put("pcast", "application/x-podcast");
        r0.put("pct", "image/pict");
        r0.put("pcx", "application/octet-stream");
        r0.put("pcz", "application/octet-stream");
        r0.put("pdf", "application/pdf");
        r0.put("pfb", "application/octet-stream");
        r0.put("pfm", "application/octet-stream");
        r0.put("pfx", "application/x-pkcs12");
        r0.put("pgm", "image/x-portable-graymap");
        r0.put("php", "text/plain");
        r0.put("pic", "image/pict");
        r0.put("pict", "image/pict");
        r0.put("pkgdef", "text/plain");
        r0.put("pkgundef", "text/plain");
        r0.put("pko", "application/vnd.ms-pki.pko");
        r0.put("pls", "audio/scpls");
        r0.put("pma", "application/x-perfmon");
        r0.put("pmc", "application/x-perfmon");
        r0.put("pml", "application/x-perfmon");
        r0.put("pmr", "application/x-perfmon");
        r0.put("pmw", "application/x-perfmon");
        r0.put("png", "image/png");
        r0.put("pnm", "image/x-portable-anymap");
        r0.put("pnt", "image/x-macpaint");
        r0.put("pntg", "image/x-macpaint");
        r0.put("pnz", "image/png");
        r0.put("pot", "application/vnd.ms-powerpoint");
        r0.put("potm", "application/vnd.ms-powerpoint.template.macroEnabled.12");
        r0.put("potx", "application/vnd.openxmlformats-officedocument.presentationml.template");
        r0.put("ppa", "application/vnd.ms-powerpoint");
        r0.put("ppam", "application/vnd.ms-powerpoint.addin.macroEnabled.12");
        r0.put("ppm", "image/x-portable-pixmap");
        r0.put("pps", "application/vnd.ms-powerpoint");
        r0.put("ppsm", "application/vnd.ms-powerpoint.slideshow.macroEnabled.12");
        r0.put("ppsx", "application/vnd.openxmlformats-officedocument.presentationml.slideshow");
        r0.put("ppt", "application/vnd.ms-powerpoint");
        r0.put("pptm", "application/vnd.ms-powerpoint.presentation.macroEnabled.12");
        r0.put("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
        r0.put("prf", "application/pics-rules");
        r0.put("prm", "application/octet-stream");
        r0.put("prx", "application/octet-stream");
        r0.put("ps", "application/postscript");
        r0.put("psc1", "application/PowerShell");
        r0.put("psd", "application/octet-stream");
        r0.put("psess", "application/xml");
        r0.put("psm", "application/octet-stream");
        r0.put("psp", "application/octet-stream");
        r0.put("pub", "application/x-mspublisher");
        r0.put("pwz", "application/vnd.ms-powerpoint");
        r0.put("py", "text/plain");
        r0.put("qht", "text/x-html-insertion");
        r0.put("qhtm", "text/x-html-insertion");
        r0.put("qt", "video/quicktime");
        r0.put("qti", "image/x-quicktime");
        r0.put("qtif", "image/x-quicktime");
        r0.put("qtl", "application/x-quicktimeplayer");
        r0.put("qxd", "application/octet-stream");
        r0.put("ra", "audio/x-pn-realaudio");
        r0.put("ram", "audio/x-pn-realaudio");
        r0.put("rar", "application/x-rar-compressed");
        r0.put("ras", "image/x-cmu-raster");
        r0.put("rat", "application/rat-file");
        r0.put("rb", "text/plain");
        r0.put("rc", "text/plain");
        r0.put("rc2", "text/plain");
        r0.put("rct", "text/plain");
        r0.put("rdlc", "application/xml");
        r0.put("reg", "text/plain");
        r0.put("resx", "application/xml");
        r0.put("rf", "image/vnd.rn-realflash");
        r0.put("rgb", "image/x-rgb");
        r0.put("rgs", "text/plain");
        r0.put("rm", "application/vnd.rn-realmedia");
        r0.put("rmi", "audio/mid");
        r0.put("rmp", "application/vnd.rn-rn_music_package");
        r0.put("roff", "application/x-troff");
        r0.put("rpm", "audio/x-pn-realaudio-plugin");
        r0.put("rqy", "text/x-ms-rqy");
        r0.put("rtf", "application/rtf");
        r0.put("rtx", "text/richtext");
        r0.put("ruleset", "application/xml");
        r0.put("s", "text/plain");
        r0.put("safariextz", "application/x-safari-safariextz");
        r0.put("scd", "application/x-msschedule");
        r0.put("scr", "text/plain");
        r0.put("sct", "text/scriptlet");
        r0.put("sd2", "audio/x-sd2");
        r0.put("sdp", "application/sdp");
        r0.put("sea", "application/octet-stream");
        r0.put("searchConnector-ms", "application/windows-search-connector+xml");
        r0.put("setpay", "application/set-payment-initiation");
        r0.put("setreg", "application/set-registration-initiation");
        r0.put("settings", "application/xml");
        r0.put("sgimb", "application/x-sgimb");
        r0.put("sgml", "text/sgml");
        r0.put("sh", "application/x-sh");
        r0.put("shar", "application/x-shar");
        r0.put("shtml", "text/html");
        r0.put("sit", "application/x-stuffit");
        r0.put("sitemap", "application/xml");
        r0.put("skin", "application/xml");
        r0.put("sldm", "application/vnd.ms-powerpoint.slide.macroEnabled.12");
        r0.put("sldx", "application/vnd.openxmlformats-officedocument.presentationml.slide");
        r0.put("slk", "application/vnd.ms-excel");
        r0.put("sln", "text/plain");
        r0.put("slupkg-ms", "application/x-ms-license");
        r0.put("smd", "audio/x-smd");
        r0.put("smi", "application/octet-stream");
        r0.put("smx", "audio/x-smd");
        r0.put("smz", "audio/x-smd");
        r0.put("snd", "audio/basic");
        r0.put("snippet", "application/xml");
        r0.put("snp", "application/octet-stream");
        r0.put("sol", "text/plain");
        r0.put("sor", "text/plain");
        r0.put("spc", "application/x-pkcs7-certificates");
        r0.put("spl", "application/futuresplash");
        r0.put("spx", "audio/ogg");
        r0.put("src", "application/x-wais-source");
        r0.put("srf", "text/plain");
        r0.put("ssisdeploymentmanifest", "text/xml");
        r0.put("ssm", "application/streamingmedia");
        r0.put("sst", "application/vnd.ms-pki.certstore");
        r0.put("stl", "application/vnd.ms-pki.stl");
        r0.put("sv4cpio", "application/x-sv4cpio");
        r0.put("sv4crc", "application/x-sv4crc");
        r0.put("svc", "application/xml");
        r0.put("svg", "image/svg+xml");
        r0.put("swf", "application/x-shockwave-flash");
        r0.put("t", "application/x-troff");
        r0.put("tar", "application/x-tar");
        r0.put("tcl", "application/x-tcl");
        r0.put("testrunconfig", "application/xml");
        r0.put("testsettings", "application/xml");
        r0.put("tex", "application/x-tex");
        r0.put("texi", "application/x-texinfo");
        r0.put("texinfo", "application/x-texinfo");
        r0.put("tgz", "application/x-compressed");
        r0.put("thmx", "application/vnd.ms-officetheme");
        r0.put("thn", "application/octet-stream");
        r0.put("tif", "image/tiff");
        r0.put("tiff", "image/tiff");
        r0.put("tlh", "text/plain");
        r0.put("tli", "text/plain");
        r0.put("toc", "application/octet-stream");
        r0.put("tr", "application/x-troff");
        r0.put("trm", "application/x-msterminal");
        r0.put("trx", "application/xml");
        r0.put("ts", "video/vnd.dlna.mpeg-tts");
        r0.put("tsv", "text/tab-separated-values");
        r0.put("ttf", "application/font-sfnt");
        r0.put("tts", "video/vnd.dlna.mpeg-tts");
        r0.put("txt", "text/plain");
        r0.put("u32", "application/octet-stream");
        r0.put("uls", "text/iuls");
        r0.put("user", "text/plain");
        r0.put("ustar", "application/x-ustar");
        r0.put("vb", "text/plain");
        r0.put("vbdproj", "text/plain");
        r0.put("vbk", "video/mpeg");
        r0.put("vbproj", "text/plain");
        r0.put("vbs", "text/vbscript");
        r0.put("vcf", "text/x-vcard");
        r0.put("vcproj", "application/xml");
        r0.put("vcs", "text/plain");
        r0.put("vcxproj", "application/xml");
        r0.put("vddproj", "text/plain");
        r0.put("vdp", "text/plain");
        r0.put("vdproj", "text/plain");
        r0.put("vdx", "application/vnd.ms-visio.viewer");
        r0.put("vml", "text/xml");
        r0.put("vscontent", "application/xml");
        r0.put("vsct", "text/xml");
        r0.put("vsd", "application/vnd.visio");
        r0.put("vsi", "application/ms-vsi");
        r0.put("vsix", "application/vsix");
        r0.put("vsixlangpack", "text/xml");
        r0.put("vsixmanifest", "text/xml");
        r0.put("vsmdi", "application/xml");
        r0.put("vspscc", "text/plain");
        r0.put("vss", "application/vnd.visio");
        r0.put("vsscc", "text/plain");
        r0.put("vssettings", "text/xml");
        r0.put("vssscc", "text/plain");
        r0.put("vst", "application/vnd.visio");
        r0.put("vstemplate", "text/xml");
        r0.put("vsto", "application/x-ms-vsto");
        r0.put("vsw", "application/vnd.visio");
        r0.put("vsx", "application/vnd.visio");
        r0.put("vtx", "application/vnd.visio");
        r0.put("wav", "audio/wav");
        r0.put("wave", "audio/wav");
        r0.put("wax", "audio/x-ms-wax");
        r0.put("wbk", "application/msword");
        r0.put("wbmp", "image/vnd.wap.wbmp");
        r0.put("wcm", "application/vnd.ms-works");
        r0.put("wdb", "application/vnd.ms-works");
        r0.put("wdp", "image/vnd.ms-photo");
        r0.put("webarchive", "application/x-safari-webarchive");
        r0.put("webm", "video/webm");
        r0.put("webp", "image/webp");
        r0.put("webtest", "application/xml");
        r0.put("wiq", "application/xml");
        r0.put("wiz", "application/msword");
        r0.put("wks", "application/vnd.ms-works");
        r0.put("wlmp", "application/wlmoviemaker");
        r0.put("wlpginstall", "application/x-wlpg-detect");
        r0.put("wlpginstall3", "application/x-wlpg3-detect");
        r0.put("wm", "video/x-ms-wm");
        r0.put("wma", "audio/x-ms-wma");
        r0.put("wmd", "application/x-ms-wmd");
        r0.put("wmf", "application/x-msmetafile");
        r0.put("wml", "text/vnd.wap.wml");
        r0.put("wmlc", "application/vnd.wap.wmlc");
        r0.put("wmls", "text/vnd.wap.wmlscript");
        r0.put("wmlsc", "application/vnd.wap.wmlscriptc");
        r0.put("wmp", "video/x-ms-wmp");
        r0.put("wmv", "video/x-ms-wmv");
        r0.put("wmx", "video/x-ms-wmx");
        r0.put("wmz", "application/x-ms-wmz");
        r0.put("woff", "application/font-woff");
        r0.put("wpl", "application/vnd.ms-wpl");
        r0.put("wps", "application/vnd.ms-works");
        r0.put("wri", "application/x-mswrite");
        r0.put("wrl", "x-world/x-vrml");
        r0.put("wrz", "x-world/x-vrml");
        r0.put("wsc", "text/scriptlet");
        r0.put("wsdl", "text/xml");
        r0.put("wvx", "video/x-ms-wvx");
        r0.put("x", "application/directx");
        r0.put("xaf", "x-world/x-vrml");
        r0.put("xaml", "application/xaml+xml");
        r0.put("xap", "application/x-silverlight-app");
        r0.put("xbap", "application/x-ms-xbap");
        r0.put("xbm", "image/x-xbitmap");
        r0.put("xdr", "text/plain");
        r0.put("xht", "application/xhtml+xml");
        r0.put("xhtml", "application/xhtml+xml");
        r0.put("xla", "application/vnd.ms-excel");
        r0.put("xlam", "application/vnd.ms-excel.addin.macroEnabled.12");
        r0.put("xlc", "application/vnd.ms-excel");
        r0.put("xld", "application/vnd.ms-excel");
        r0.put("xlk", "application/vnd.ms-excel");
        r0.put("xll", "application/vnd.ms-excel");
        r0.put("xlm", "application/vnd.ms-excel");
        r0.put("xls", "application/vnd.ms-excel");
        r0.put("xlsb", "application/vnd.ms-excel.sheet.binary.macroEnabled.12");
        r0.put("xlsm", "application/vnd.ms-excel.sheet.macroEnabled.12");
        r0.put("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        r0.put("xlt", "application/vnd.ms-excel");
        r0.put("xltm", "application/vnd.ms-excel.template.macroEnabled.12");
        r0.put("xltx", "application/vnd.openxmlformats-officedocument.spreadsheetml.template");
        r0.put("xlw", "application/vnd.ms-excel");
        r0.put("xml", "text/xml");
        r0.put("xmta", "application/xml");
        r0.put("xof", "x-world/x-vrml");
        r0.put("xoml", "text/plain");
        r0.put("xpm", "image/x-xpixmap");
        r0.put("xps", "application/vnd.ms-xpsdocument");
        r0.put("xrm-ms", "text/xml");
        r0.put("xsc", "application/xml");
        r0.put("xsd", "text/xml");
        r0.put("xsf", "text/xml");
        r0.put("xsl", "text/xml");
        r0.put("xslt", "text/xml");
        r0.put("xsn", "application/octet-stream");
        r0.put("xss", "application/xml");
        r0.put("xspf", "application/xspf+xml");
        r0.put("xtp", "application/octet-stream");
        r0.put("xwd", "image/x-xwindowdump");
        r0.put("z", "application/x-compress");
        r0.put("zip", "application/zip");
        String r1 = n(r16).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toLowerCase()");
        String r2 = (String) r0.get(r1);
        if (r2 != null) goto L6;
        return "";
    L6:
        return r2;
    }

    @NotNull
    public static final String s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return kotlin.text.h.A0(r2, '/' + o(r2));
    }

    public static final int t(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        MediaMetadataRetriever r0 = new MediaMetadataRetriever();     // Catch: Exception -> L5
        r0.setDataSource(r1);     // Catch: Exception -> L5
        String r2 = r0.extractMetadata(9);     // Catch: Exception -> L5
        Intrinsics.e(r2);     // Catch: Exception -> L5
        return Math.round(Integer.parseInt(r2) / 1000.0f);
    L5:
        return 0;
    }

    public static final boolean u(@NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        char[] r1 = {'/', '\n', '\r', '\t', 0, '`', '?', '*', '\\', '<', '>', '|', '\"', ':'};
        int r3 = 0;
    L3:
        if (r3 >= 14) goto L8;
        if (kotlin.text.h.T(r7, r1[r3], false, 2, null) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public static final boolean v(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        String[] r0 = com.yy.hiyo.camera.base.ablum.helpers.b.d();
        int r1 = r0.length;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L12;
        if (kotlin.text.h.x(r6, r0[r3], true) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L12:
        return false;
    }

    public static final boolean w(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (v(r4) == false) goto L5;
    L6:
        return true;
    L5:
        if (kotlin.text.h.P(r(r4), "audio", false, 2, null) == true) goto L6;
        return false;
    }

    public static final boolean x(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return kotlin.text.h.x(r2, ".gif", true);
    }

    public static final boolean y(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        String[] r0 = com.yy.hiyo.camera.base.ablum.helpers.b.f();
        int r1 = r0.length;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L12;
        if (kotlin.text.h.x(r6, r0[r3], true) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L12:
        return false;
    }

    public static final boolean z(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        if (y(r4) == false) goto L5;
    L6:
        return true;
    L5:
        if (kotlin.text.h.P(r(r4), "image", false, 2, null) == true) goto L6;
        return false;
    }
}
