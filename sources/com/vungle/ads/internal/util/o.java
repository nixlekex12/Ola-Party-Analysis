package com.vungle.ads.internal.util;

import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class o {

    @NotNull
    public static final a Companion = null;
    private static boolean enabled;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public final int d(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            if (o.access$getEnabled$cp() == true) goto L7;
            return -1;
        L7:
            return Log.d(r2, eraseSensitiveData(r3));
        }

        @JvmStatic
        public final int e(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            if (o.access$getEnabled$cp() == true) goto L7;
            return -1;
        L7:
            return Log.e(r2, eraseSensitiveData(r3));
        }

        @JvmStatic
        public final int e(@NotNull String r2, @NotNull String r3, @NotNull Throwable r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r4, "throwable");
            if (o.access$getEnabled$cp() == true) goto L7;
            return -1;
        L7:
            return Log.e(r2, eraseSensitiveData(r3) + "; error: " + r4.getLocalizedMessage());
        }

        public final void enable(boolean r1) {
            o.access$setEnabled$cp(r1);
        }

        @NotNull
        public final String eraseSensitiveData(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "<this>");
            Pattern r0 = Pattern.compile("[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}");
            Intrinsics.checkNotNullExpressionValue(r0, "compile(\"[\\\\d]{1,3}\\\\.[\\…[\\\\d]{1,3}\\\\.[\\\\d]{1,3}\")");
            return new Regex(r0).replace(r3, "xxx.xxx.xxx.xxx");
        }

        @JvmStatic
        public final int i(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            if (o.access$getEnabled$cp() == true) goto L7;
            return -1;
        L7:
            return Log.i(r2, eraseSensitiveData(r3));
        }

        @JvmStatic
        public final int i(@NotNull String r2, @NotNull String r3, @NotNull Throwable r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r4, "throwable");
            if (o.access$getEnabled$cp() == true) goto L7;
            return -1;
        L7:
            return Log.i(r2, eraseSensitiveData(r3) + "; error: " + r4.getLocalizedMessage());
        }

        @JvmStatic
        public final int w(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            if (o.access$getEnabled$cp() == true) goto L7;
            return -1;
        L7:
            return Log.w(r2, eraseSensitiveData(r3));
        }

        @JvmStatic
        public final int w(@NotNull String r2, @NotNull String r3, @NotNull Throwable r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r4, "throwable");
            if (o.access$getEnabled$cp() == true) goto L7;
            return -1;
        L7:
            return Log.w(r2, eraseSensitiveData(r3) + "; error: " + r4.getLocalizedMessage());
        }
    }

    static {
        Companion = new a(null);
    }

    public o() {
    }

    public static final /* synthetic */ boolean access$getEnabled$cp() {
        return enabled;
    }

    public static final /* synthetic */ void access$setEnabled$cp(boolean r0) {
        enabled = r0;
    }

    @JvmStatic
    public static final int d(@NotNull String r1, @NotNull String r2) {
        return Companion.d(r1, r2);
    }

    @JvmStatic
    public static final int e(@NotNull String r1, @NotNull String r2) {
        return Companion.e(r1, r2);
    }

    @JvmStatic
    public static final int e(@NotNull String r1, @NotNull String r2, @NotNull Throwable r3) {
        return Companion.e(r1, r2, r3);
    }

    @JvmStatic
    public static final int i(@NotNull String r1, @NotNull String r2) {
        return Companion.i(r1, r2);
    }

    @JvmStatic
    public static final int i(@NotNull String r1, @NotNull String r2, @NotNull Throwable r3) {
        return Companion.i(r1, r2, r3);
    }

    @JvmStatic
    public static final int w(@NotNull String r1, @NotNull String r2) {
        return Companion.w(r1, r2);
    }

    @JvmStatic
    public static final int w(@NotNull String r1, @NotNull String r2, @NotNull Throwable r3) {
        return Companion.w(r1, r2, r3);
    }
}
