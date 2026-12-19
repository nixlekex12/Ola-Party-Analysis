package com.inmobi.media;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class p7 {

    @NotNull
    public static final p7 a = null;
    public static byte b;
    public static boolean c;

    static {
        a = new p7();
    }

    public p7() {
    }

    @JvmStatic
    public static final void a(byte r0) {
        b = r0;
    }

    @JvmStatic
    public static final void a(byte r3, @NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        if (c == false) goto L6;
        System.out.println(r5);
    L6:
        if (r3 != 1) goto L12;
        byte r6 = b;
        if (2 == r6) goto L11;
        if (1 == r6) goto L11;
        if (3 == r6) goto L11;
        return;
    L11:
        Intrinsics.e(r5);
        Log.e("[InMobi]", r5);
        return;
    L12:
        if (r3 != 2) goto L17;
        byte r7 = b;
        if (2 == r7) goto L16;
        if (3 == r7) goto L16;
        return;
    L16:
        Intrinsics.e(r5);
        return;
    L17:
        if (r3 != 3) goto L26;
        Intrinsics.e(r5);
        if (r5.length() <= 4000) goto L27;
        a.b(r4, r5);
        return;
    L27:
        return;
    }

    @JvmStatic
    public static final void a(byte r1, @Nullable String r2, @Nullable String r3, @Nullable Throwable r4) {
        if (c == false) goto L6;
        System.out.println(r3);
    L6:
        if (r1 != 1) goto L14;
        byte r5 = b;
        if (2 == r5) goto L12;
        if (1 == r5) goto L12;
        if (3 == r5) goto L12;
        return;
    L12:
        Log.e("[InMobi]", r3, r4);
        return;
    }

    @JvmStatic
    public static final void a(@NotNull String r1, @Nullable String r2) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.TAG);
        a((byte) 3, r1, r2);
    }

    @JvmStatic
    public static final void a(@Nullable String r1, @Nullable String r2, @Nullable Throwable r3) {
        a((byte) 3, r1, r2, r3);
    }

    @JvmStatic
    @VisibleForTesting
    public static final void a(boolean r0) {
        c = r0;
    }

    public final void b(String r3, String r4) {
        if (r4.length() <= 4000) goto L6;
        String r5 = r4.substring(4000);
        Intrinsics.checkNotNullExpressionValue(r5, "(this as java.lang.String).substring(startIndex)");
        b(r3, r5);
        return;
    }
}
