package com.yy.appbase.http;

import com.hiyo.grace.Grace;
import com.hiyo.grace.Request;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AppRetryStrategy extends com.hiyo.grace.components.b {

    @NotNull
    public static final Companion Companion = null;
    private final boolean enableRetry;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public AppRetryStrategy() {
        this.enableRetry = d1.g("grace_enable_retry", true);
    }

    @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
    public boolean enableRetry(@NotNull Grace r5, long r6, @Nullable Throwable r8, @Nullable Request.c r9) {
        Intrinsics.checkNotNullParameter(r5, "grace");
        if ((r8 instanceof NullPointerException) == false) goto L7;
        m.c("RetryStrategy", "enableRetry", r8, new Object[0]);
        return false;
    L7:
        if (this.enableRetry == true) goto L9;
        return false;
    L9:
        if (r9 == null) goto L19;
        List<Integer> r0 = GraceConfigManager.INSTANCE.disableRetryGroupConfig();
        boolean r2 = true;
        if (r0 != null) goto L13;
    L15:
        r2 = false;
    L16:
        if (r2 == false) goto L19;
        return false;
    L13:
        if (r0.contains(Integer.valueOf(r9.group())) != true) goto L15;
    L19:
        return super.enableRetry(r5, r6, r8, r9);
    }

    @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
    @Nullable
    public String getBackUpUrl(@Nullable String r2, @Nullable Request.c r3) {
        if (r3 == BizScenc.HTTP_SERVICE) goto L9;
        if (r3 == BizScenc.HTTP_RPC) goto L9;
        return null;
    L9:
        return UriProvider.t(r2);
    }

    @Override // com.hiyo.grace.components.b, com.hiyo.grace.v1
    public int retryTimes() {
        return d1.l("grace_error_retry_times", 1);
    }
}
