package com.facebook.internal;

import com.facebook.LoggingBehavior;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class n0 {

    @NotNull
    public static final a e = null;

    @NotNull
    private static final HashMap<String, String> f = null;

    @NotNull
    private final LoggingBehavior a;

    @NotNull
    private final String b;

    @NotNull
    private StringBuilder c;
    private int d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final synchronized String f(String r8) {
            monitor-enter(this);
            Iterator r0 = n0.a().entrySet().iterator();     // Catch: Throwable -> L10
            String r1 = r8;
        L5:
            if (r0.hasNext() == false) goto L8;
            Map.Entry r9 = (Map.Entry) r0.next();     // Catch: Throwable -> L10
            r1 = kotlin.text.h.J(r1, (String) r9.getKey(), (String) r9.getValue(), false, 4, null);     // Catch: Throwable -> L10
            goto L5
        L8:
            monitor-exit(this);
            return r1;
        L10:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        public final void a(@NotNull LoggingBehavior r3, int r4, @NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, "behavior");
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r6, "string");
            if (com.facebook.w.J(r3) == false) goto L11;
            f(r6);
            if (kotlin.text.h.P(r5, "FacebookSDK.", false, 2, null) == true) goto L8;
            Intrinsics.o("FacebookSDK.", r5);
        L8:
            if (r3 != LoggingBehavior.DEVELOPER_ERRORS) goto L12;
            new Exception().printStackTrace();
            return;
        L12:
            return;
        }

        @JvmStatic
        public final void b(@NotNull LoggingBehavior r2, @NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "behavior");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r4, "string");
            a(r2, 3, r3, r4);
        }

        @JvmStatic
        public final void c(@NotNull LoggingBehavior r2, @NotNull String r3, @NotNull String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r2, "behavior");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r4, "format");
            Intrinsics.checkNotNullParameter(r5, "args");
            if (com.facebook.w.J(r2) == false) goto L6;
            kotlin.jvm.internal.d0 r0 = kotlin.jvm.internal.d0.a;
            Object[] r6 = Arrays.copyOf(r5, r5.length);
            String r7 = String.format(r4, Arrays.copyOf(r6, r6.length));
            Intrinsics.checkNotNullExpressionValue(r7, "java.lang.String.format(format, *args)");
            a(r2, 3, r3, r7);
            return;
        }

        @JvmStatic
        public final synchronized void d(@NotNull String r2) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r2, "accessToken");     // Catch: Throwable -> L8
            com.facebook.w r0 = com.facebook.w.a;     // Catch: Throwable -> L8
            if (com.facebook.w.J(LoggingBehavior.INCLUDE_ACCESS_TOKENS) == true) goto L6;
            e(r2, "ACCESS_TOKEN_REMOVED");     // Catch: Throwable -> L8
        L6:
            monitor-exit(this);
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @JvmStatic
        public final synchronized void e(@NotNull String r2, @NotNull String r3) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r2, "original");     // Catch: Throwable -> L6
            Intrinsics.checkNotNullParameter(r3, "replace");     // Catch: Throwable -> L6
            n0.a().put(r2, r3);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    static {
        e = new a(null);
        f = new HashMap();
    }

    public n0(@NotNull LoggingBehavior r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "behavior");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        this.d = 3;
        this.a = r3;
        this.b = Intrinsics.o("FacebookSDK.", a1.n(r4, RemoteMessageConst.Notification.TAG));
        this.c = new StringBuilder();
    }

    public static final /* synthetic */ HashMap a() {
        return f;
    }

    private final boolean g() {
        com.facebook.w r0 = com.facebook.w.a;
        return com.facebook.w.J(this.a);
    }

    public final void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "string");
        if (g() == false) goto L6;
        this.c.append(r2);
        return;
    }

    public final void c(@NotNull String r3, @NotNull Object... r4) {
        Intrinsics.checkNotNullParameter(r3, "format");
        Intrinsics.checkNotNullParameter(r4, "args");
        if (g() == false) goto L6;
        StringBuilder r0 = this.c;
        kotlin.jvm.internal.d0 r1 = kotlin.jvm.internal.d0.a;
        Object[] r5 = Arrays.copyOf(r4, r4.length);
        String r6 = String.format(r3, Arrays.copyOf(r5, r5.length));
        Intrinsics.checkNotNullExpressionValue(r6, "java.lang.String.format(format, *args)");
        r0.append(r6);
        return;
    }

    public final void d(@NotNull String r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "value");
        c("  %s:\t%s\n", new Object[]{r3, r4});
    }

    public final void e() {
        String r0 = this.c.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "contents.toString()");
        f(r0);
        this.c = new StringBuilder();
    }

    public final void f(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "string");
        e.a(this.a, this.d, this.b, r5);
    }
}
