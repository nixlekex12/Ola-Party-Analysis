package com.platform.riskcontrol.sdk.core.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class a {

    @NotNull
    public static final C0605a a = null;

    /* JADX INFO: renamed from: com.platform.riskcontrol.sdk.core.utils.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0605a {
        private C0605a() {
        }

        public /* synthetic */ C0605a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @Nullable
        public final synchronized String a(@NotNull Context r4) {
            monitor-enter(this);
            Intrinsics.checkNotNullParameter(r4, "context");     // Catch: Throwable -> L10
            String r0 = "";
            String r5 = r4.getPackageManager().getPackageInfo(r4.getPackageName(), 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L6 Throwable -> L10
            Intrinsics.checkNotNullExpressionValue(r5, "context.packageManager\n                    .getPackageInfo(context.packageName, 0).versionName");     // Catch: PackageManager.NameNotFoundException -> L6 Throwable -> L10
            r0 = r5;
        L8:
            monitor-exit(this);
            return r0;
        L6:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L10
        L10:
            th = move-exception;
            throw th;
        }
    }

    static {
        a = new C0605a(null);
    }

    @JvmStatic
    @Nullable
    public static final synchronized String a(@NotNull Context r2) {
        monitor-enter(a.class);
        String r3 = a.a(r2);     // Catch: Throwable -> L7
        monitor-exit(a.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
