package com.yy.appbase.http.wrap;

import androidx.privacysandbox.ads.adservices.adselection.b;
import com.hiyo.grace.v1;
import com.yy.hiyo.proto.callback.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpRequestExtParams {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final HttpRequestExtParams DEFAULT_INSTANCE = null;
    private final long cacheEffectiveTime;
    private final boolean needToken;

    @Nullable
    private final v1 retryStrategy;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final HttpRequestExtParams getDEFAULT_INSTANCE() {
            return HttpRequestExtParams.access$getDEFAULT_INSTANCE$cp();
        }
    }

    static {
        Companion = new Companion(null);
        DEFAULT_INSTANCE = new HttpRequestExtParams(false, 0, null, 7, null);
    }

    public HttpRequestExtParams() {
        this(false, 0, null, 7, null);
    }

    public HttpRequestExtParams(boolean r1, long r2, @Nullable v1 r4) {
        this.needToken = r1;
        this.cacheEffectiveTime = r2;
        this.retryStrategy = r4;
    }

    public /* synthetic */ HttpRequestExtParams(boolean r1, long r2, v1 r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = c.a();
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = null;
    L11:
        this(r1, r2, r4);
    }

    public static final /* synthetic */ HttpRequestExtParams access$getDEFAULT_INSTANCE$cp() {
        return DEFAULT_INSTANCE;
    }

    public static /* synthetic */ HttpRequestExtParams copy$default(HttpRequestExtParams r0, boolean r1, long r2, v1 r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.needToken;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.cacheEffectiveTime;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r4 = r0.retryStrategy;
    L12:
        return r0.copy(r1, r2, r4);
    }

    public final boolean component1() {
        return this.needToken;
    }

    public final long component2() {
        return this.cacheEffectiveTime;
    }

    @Nullable
    public final v1 component3() {
        return this.retryStrategy;
    }

    @NotNull
    public final HttpRequestExtParams copy(boolean r2, long r3, @Nullable v1 r5) {
        return new HttpRequestExtParams(r2, r3, r5);
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof HttpRequestExtParams) == true) goto L8;
        return false;
    L8:
        HttpRequestExtParams r9 = (HttpRequestExtParams) r8;
        if (this.needToken == r9.needToken) goto L12;
        return false;
    L12:
        if (this.cacheEffectiveTime == r9.cacheEffectiveTime) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.retryStrategy, r9.retryStrategy) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public final long getCacheEffectiveTime() {
        return this.cacheEffectiveTime;
    }

    public final boolean getNeedToken() {
        return this.needToken;
    }

    @Nullable
    public final v1 getRetryStrategy() {
        return this.retryStrategy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean r0 = this.needToken;
        ?? r1 = r0;
        if (r0 == false) goto L5;
        r1 = 1;
    L5:
        int r2 = ((r1 * 31) + b.a(this.cacheEffectiveTime)) * 31;
        v1 r3 = this.retryStrategy;
        if (r3 != null) goto L8;
        int r4 = 0;
    L10:
        return r2 + r4;
    L8:
        r4 = r3.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "HttpRequestExtParams(needToken=" + this.needToken + ", cacheEffectiveTime=" + this.cacheEffectiveTime + ", retryStrategy=" + this.retryStrategy + ')';
    }
}
