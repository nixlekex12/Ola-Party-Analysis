package com.vungle.ads.internal.network;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class d<T> {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private final T body;

    @Nullable
    private final ResponseBody errorBody;

    @NotNull
    private final Response rawResponse;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final <T> d<T> error(@Nullable ResponseBody r3, @NotNull Response r4) {
            Intrinsics.checkNotNullParameter(r4, "rawResponse");
            if ((!r4.isSuccessful()) == false) goto L7;
            DefaultConstructorMarker r1 = null;
            return new d(r4, r1, r3, r1);
        L7:
            throw new IllegalArgumentException("rawResponse should not be successful response".toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final <T> d<T> success(@Nullable T r3, @NotNull Response r4) {
            Intrinsics.checkNotNullParameter(r4, "rawResponse");
            if (r4.isSuccessful() == false) goto L7;
            return new d(r4, r3, null, 0 == true ? 1 : 0);
        L7:
            throw new IllegalArgumentException("rawResponse must be successful response".toString());
        }
    }

    static {
        Companion = new a(null);
    }

    private d(Response r1, T r2, ResponseBody r3) {
        this.rawResponse = r1;
        this.body = r2;
        this.errorBody = r3;
    }

    public /* synthetic */ d(Response r1, Object r2, ResponseBody r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    @Nullable
    public final T body() {
        return this.body;
    }

    public final int code() {
        return this.rawResponse.code();
    }

    @Nullable
    public final ResponseBody errorBody() {
        return this.errorBody;
    }

    @NotNull
    public final Headers headers() {
        return this.rawResponse.headers();
    }

    public final boolean isSuccessful() {
        return this.rawResponse.isSuccessful();
    }

    @NotNull
    public final String message() {
        return this.rawResponse.message();
    }

    @NotNull
    public final Response raw() {
        return this.rawResponse;
    }

    @NotNull
    public String toString() {
        return this.rawResponse.toString();
    }
}
