package com.vungle.ads.internal.util;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class d {

    @NotNull
    public static final a Companion = null;
    private static final long OPERATION_TIMEOUT = 0;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
        OPERATION_TIMEOUT = TimeUnit.SECONDS.toMillis(4);
    }

    public d() {
    }

    public final long getTimeout() {
        if (s.INSTANCE.isMainThread() == true) goto L7;
        return Long.MAX_VALUE;
    L7:
        return OPERATION_TIMEOUT;
    }
}
