package com.joyy.hagorpc;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class RPCCallException extends IOException {

    @Nullable
    private final r call;
    private boolean mCanRetry;
    private final int mCode;

    @Nullable
    private final String mReason;

    @Nullable
    private final Map<String, List<String>> mResponseHeader;
    private final boolean mTimeout;

    /* JADX WARN: Multi-variable type inference failed */
    public RPCCallException(@Nullable r r1, boolean r2, boolean r3, @Nullable String r4, int r5, @Nullable Map<String, ? extends List<String>> r6) {
        super(r4);
        this.call = r1;
        this.mReason = r4;
        this.mCode = r5;
        this.mCanRetry = r2;
        this.mTimeout = r3;
        this.mResponseHeader = r6;
    }

    public /* synthetic */ RPCCallException(r r8, boolean r9, boolean r10, String r11, int r12, Map r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 32) == 0) goto L5;
        r13 = null;
    L5:
        this(r8, r9, r10, r11, r12, r13);
    }

    public final boolean canRetry() {
        return this.mCanRetry;
    }

    public final void disableCanRetry$HagoRpc_release() {
        this.mCanRetry = false;
    }

    @Nullable
    public final r getCall() {
        return this.call;
    }

    public final int getCode() {
        return this.mCode;
    }

    @Nullable
    public final Map<String, List<String>> getHeader() {
        return this.mResponseHeader;
    }

    @Nullable
    public final String getReason() {
        return this.mReason;
    }

    public final boolean isTimeout() {
        return this.mTimeout;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "RPCCallException(call=" + this.call + ", mReason=" + this.mReason + ", mCode=" + this.mCode + ", mCanRetry=" + this.mCanRetry + ", mTimeout=" + this.mTimeout + ", mResponseHeader=" + this.mResponseHeader + ')';
    }
}
