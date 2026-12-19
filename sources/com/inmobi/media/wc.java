package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.tradplus.ads.inmobix.BuildConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class wc {

    @NotNull
    public static final wc a = null;

    @Nullable
    public static String b = null;

    @Nullable
    public static String c = "dir";

    static {
        a = new wc();
    }

    public wc() {
    }

    @NotNull
    public static final String a() {
        String r0 = "pr-SAND-" + BuildConfig.NETWORK_VERSION + "-20240719";
        if (TextUtils.isEmpty("") == false) goto L5;
        return r0;
    L5:
        return r0 + "-";
    }

    public static final void a(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        c = r1;
        return;
    }

    @JvmStatic
    public static /* synthetic */ void b() {
    }

    public static final void b(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == true) goto L6;
        b = r1;
        return;
    }

    @JvmStatic
    @VisibleForTesting
    @NotNull
    public static final String c() {
        return BuildConfig.NETWORK_VERSION;
    }

    @Nullable
    public static final String d() {
        return c;
    }

    @JvmStatic
    public static /* synthetic */ void e() {
    }

    @Nullable
    public static final String f() {
        return b;
    }

    @JvmStatic
    public static /* synthetic */ void g() {
    }

    @Nullable
    public final String a(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        return t6.b.a(r3, "sdk_version_store").a(HianalyticsBaseData.SDK_VERSION, null);
    }

    public final void a(@NotNull Context r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        t6.b.a(r3, "sdk_version_store").b(HianalyticsBaseData.SDK_VERSION, r4);
    }

    public final void a(@NotNull Context r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        t6.b.a(r3, "sdk_version_store").b("db_deletion_failed", r4);
    }

    public final boolean b(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        return t6.b.a(r3, "sdk_version_store").a("db_deletion_failed", false);
    }
}
