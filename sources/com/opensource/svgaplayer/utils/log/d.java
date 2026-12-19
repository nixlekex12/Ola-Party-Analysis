package com.opensource.svgaplayer.utils.log;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    @JvmStatic
    public static final void a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (e.d() == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(r2, "SVGA") == true) goto L8;
        r2 = "SVGA:" + r2;
    L8:
        b r0 = e.a.a();
        if (r0 == null) goto L12;
        r0.debug(r2, r3);
        return;
    }

    @JvmStatic
    public static final void b(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (e.d() == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(r2, "SVGA") == true) goto L8;
        r2 = "SVGA:" + r2;
    L8:
        b r0 = e.a.a();
        if (r0 == null) goto L12;
        r0.error(r2, r3, null);
        return;
    }

    @JvmStatic
    public static final void c(@NotNull String r2, @NotNull String r3, @NotNull Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r4, "error");
        if (e.d() == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(r2, "SVGA") == true) goto L8;
        r2 = "SVGA:" + r2;
    L8:
        b r0 = e.a.a();
        if (r0 == null) goto L12;
        r0.error(r2, r3, r4);
        return;
    }

    @JvmStatic
    public static final void d(@NotNull String r2, @NotNull Throwable r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "error");
        if (e.d() == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(r2, "SVGA") == true) goto L8;
        r2 = "SVGA:" + r2;
    L8:
        b r0 = e.a.a();
        if (r0 == null) goto L12;
        r0.error(r2, r3.getMessage(), r3);
        return;
    }

    @JvmStatic
    public static final void e(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (e.d() == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(r2, "SVGA") == true) goto L8;
        r2 = "SVGA:" + r2;
    L8:
        b r0 = e.a.a();
        if (r0 == null) goto L12;
        r0.info(r2, r3);
        return;
    }

    @JvmStatic
    public static final void f(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (e.d() == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(r2, "SVGA") == true) goto L8;
        r2 = "SVGA:" + r2;
    L8:
        b r0 = e.a.a();
        if (r0 == null) goto L12;
        r0.verbose(r2, r3);
        return;
    }

    @JvmStatic
    public static final void g(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (e.d() == true) goto L6;
        return;
    L6:
        if (Intrinsics.c(r2, "SVGA") == true) goto L8;
        r2 = "SVGA:" + r2;
    L8:
        b r0 = e.a.a();
        if (r0 == null) goto L12;
        r0.warn(r2, r3);
        return;
    }
}
