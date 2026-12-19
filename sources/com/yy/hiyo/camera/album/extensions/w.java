package com.yy.hiyo.camera.album.extensions;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.ExifInterface;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class w {
    @NotNull
    public static final String a(@NotNull ExifInterface r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        String r0 = r4.getAttribute("Make");
        boolean r1 = true;
        if (r0 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        if (r0.length() <= 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 != true) goto L10;
    L11:
        if (r1 == true) goto L13;
        return "";
    L13:
        return kotlin.text.h.f1(r0 + ' ' + r4.getAttribute("Model")).toString();
    L7:
        r3 = false;
    L10:
        r1 = false;
        goto L11
    }

    @TargetApi(24)
    @NotNull
    public static final String b(@NotNull ExifInterface r3, @NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "context");
        String r0 = r3.getAttribute("DateTimeOriginal");
        if (r0 != null) goto L5;
        r0 = r3.getAttribute("DateTime");
    L5:
        boolean r5 = true;
        if (r0 != null) goto L8;
    L13:
        r5 = false;
    L14:
        if (r5 == true) goto L20;
        return "";
    L20:
        return kotlin.text.h.f1(com.yy.hiyo.camera.base.ablum.extensions.a.a(new SimpleDateFormat("yyyy:MM:dd kk:mm:ss", Locale.ENGLISH).parse(r0).getTime(), r4)).toString();
    L22:
        return "";
    L8:
        if (r0.length() <= 0) goto L10;
        boolean r2 = true;
    L11:
        if (r2 != true) goto L13;
    L10:
        r2 = false;
        goto L11
    }

    @TargetApi(24)
    @NotNull
    public static final String c(@NotNull ExifInterface r13) {
        Intrinsics.checkNotNullParameter(r13, "<this>");
        String r0 = r13.getAttribute("FNumber");
        boolean r2 = false;
        if (r0 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        if (r0.length() <= 0) goto L7;
        boolean r4 = true;
    L8:
        if (r4 != true) goto L10;
        boolean r5 = true;
    L11:
        String r6 = "";
        if (r5 == false) goto L14;
        Intrinsics.checkNotNullExpressionValue(r0, "it");
        r6 = "F/" + kotlin.text.h.h1(kotlin.text.h.h1(r0, new char[]{'0'}), new char[]{'.'}) + "  ";
    L14:
        String r7 = r13.getAttribute("FocalLength");
        if (r7 == null) goto L22;
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        if (r7.length() <= 0) goto L19;
        boolean r1 = true;
    L20:
        if (r1 != true) goto L22;
        boolean r3 = true;
    L23:
        if (r3 == false) goto L25;
        Intrinsics.checkNotNullExpressionValue(r7, "it");
        List r8 = kotlin.text.h.I0(r7, new char[]{'/'}, false, 0, 6, null);
        r6 = r6 + ((Double.parseDouble((String) r8.get(0)) / Double.parseDouble((String) r8.get(1))) + "mm") + "  ";
    L25:
        String r9 = r13.getAttribute("ExposureTime");
        if (r9 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        if (r9.length() <= 0) goto L30;
        boolean r10 = true;
    L31:
        if (r10 != true) goto L33;
        boolean r11 = true;
    L34:
        if (r11 == false) goto L40;
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        float r12 = Float.parseFloat(r9);
        StringBuilder r14 = new StringBuilder();
        r14.append(r6);
        if (r12 <= 1.0f) goto L38;
        StringBuilder r15 = new StringBuilder();
        r15.append(r12);
    L39:
        r15.append("s  ");
        r14.append(r15.toString());
        r6 = r14.toString();
        goto L40
    L38:
        r15 = new StringBuilder();
        r15.append("1/");
        r15.append(Math.round(1 / r12));
    L40:
        String r16 = r13.getAttribute("ISOSpeedRatings");
        if (r16 == null) goto L48;
        Intrinsics.checkNotNullExpressionValue(r16, "it");
        if (r16.length() <= 0) goto L45;
        boolean r17 = true;
    L46:
        if (r17 != true) goto L48;
        r2 = true;
        goto L48
    L45:
        r17 = false;
    L48:
        if (r2 == false) goto L51;
        r6 = r6 + "ISO-" + r16;
    L51:
        return kotlin.text.h.f1(r6).toString();
    L30:
        r10 = false;
    L33:
        r11 = false;
        goto L34
    L19:
        r1 = false;
    L22:
        r3 = false;
        goto L23
    L7:
        r4 = false;
    L10:
        r5 = false;
        goto L11
    }
}
