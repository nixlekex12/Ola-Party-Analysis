package com.hiyo.networkokhttp;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import okhttp3.Call;
import okhttp3.Route;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class k {

    @NotNull
    public static final k a = null;

    static {
        a = new k();
    }

    private k() {
    }

    @JvmStatic
    @Nullable
    public static final String a(@Nullable Call r2) {
        if ((r2 instanceof RealCall) == true) goto L14;
        return null;
    L14:
        RealConnection r3 = ((RealCall) r2).getConnection();     // Catch: Throwable -> L13
        if (r3 == null) goto L8;
        Route r4 = r3.route();     // Catch: Throwable -> L13
    L9:
        if (r4 == null) goto L12;
        return r4.socketAddress().getAddress().getHostAddress();
    L8:
        r4 = null;
    L12:
        return null;
    }
}
