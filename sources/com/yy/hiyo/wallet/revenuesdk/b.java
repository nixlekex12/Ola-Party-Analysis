package com.yy.hiyo.wallet.revenuesdk;

import android.annotation.SuppressLint;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ClassComment"})
public final class b extends com.yy.mobile.framework.revenuesdk.baseapi.reporter.c {

    @NotNull
    public static final a f = null;

    @NotNull
    private final Map<String, Float> d;

    @NotNull
    private final AtomicBoolean e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "appId");
        Intrinsics.checkNotNullParameter(r3, "appName");
        super(r3, 1.0f, new com.yy.hiyo.wallet.revenuesdk.a(r2));
        this.d = new LinkedHashMap();
        this.e = new AtomicBoolean(false);
    }
}
