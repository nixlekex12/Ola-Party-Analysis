package com.vungle.ads.internal.network;

import androidx.annotation.VisibleForTesting;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.network.converters.JsonConverter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.z;
import kotlinx.serialization.json.m;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class VungleApiImpl implements VungleApi {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final kotlinx.serialization.json.a json = null;

    @Nullable
    private String appId;

    @NotNull
    private final com.vungle.ads.internal.network.converters.b emptyResponseConverter;

    @NotNull
    private final Call.Factory okHttpClient;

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
        json = m.b(null, VungleApiImpl$Companion$json$1.INSTANCE, 1, null);
    }

    public VungleApiImpl(@NotNull Call.Factory r2) {
        Intrinsics.checkNotNullParameter(r2, "okHttpClient");
        this.okHttpClient = r2;
        this.emptyResponseConverter = new com.vungle.ads.internal.network.converters.b();
    }

    private final Request.Builder defaultBuilder(String r2, String r3) {
        Request.Builder r4 = new Request.Builder().url(r3).addHeader("User-Agent", r2).addHeader("Vungle-Version", "7.1.0").addHeader("Content-Type", "application/json");
        String r5 = this.appId;
        if (r5 == null) goto L5;
        r4.addHeader("X-Vungle-App-Id", r5);
    L5:
        return r4;
    }

    private final Request.Builder defaultProtoBufBuilder(String r2, String r3) {
        Request.Builder r4 = new Request.Builder().url(r3).addHeader("User-Agent", r2).addHeader("Vungle-Version", "7.1.0").addHeader("Content-Type", "application/x-protobuf");
        String r5 = this.appId;
        if (r5 == null) goto L5;
        r4.addHeader("X-Vungle-App-Id", r5);
    L5:
        return r4;
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @Nullable
    public com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.a> ads(@NotNull String r12, @NotNull String r13, @NotNull com.vungle.ads.internal.model.d r14) {
        Intrinsics.checkNotNullParameter(r12, "ua");
        Intrinsics.checkNotNullParameter(r13, "path");
        Intrinsics.checkNotNullParameter(r14, "body");
        kotlinx.serialization.json.a r1 = json;     // Catch: Exception -> L5
        kotlinx.serialization.c<Object> r2 = kotlinx.serialization.h.b(r1.a(), z.m(com.vungle.ads.internal.model.d.class));     // Catch: Exception -> L5
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L5
        return new c(this.okHttpClient.newCall(defaultBuilder(r12, r13).post(RequestBody.Companion.create(r1.c(r2, r14), null)).build()), new JsonConverter(z.m(com.vungle.ads.internal.model.a.class)));
    L5:
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 101, "Error with url: " + r13, null, null, null, 28, null);
        return null;
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @Nullable
    public com.vungle.ads.internal.network.a<com.vungle.ads.internal.model.f> config(@NotNull String r5, @NotNull String r6, @NotNull com.vungle.ads.internal.model.d r7) {
        Intrinsics.checkNotNullParameter(r5, "ua");
        Intrinsics.checkNotNullParameter(r6, "path");
        Intrinsics.checkNotNullParameter(r7, "body");
        kotlinx.serialization.json.a r1 = json;     // Catch: Exception -> L6
        kotlinx.serialization.c<Object> r2 = kotlinx.serialization.h.b(r1.a(), z.m(com.vungle.ads.internal.model.d.class));     // Catch: Exception -> L6
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L6
        String r8 = r1.c(r2, r7);     // Catch: Exception -> L6
        Request r9 = defaultBuilder(r5, r6).post(RequestBody.Companion.create(r8, null)).build();     // Catch: Exception -> L6
        return new c(this.okHttpClient.newCall(r9), new JsonConverter(z.m(com.vungle.ads.internal.model.f.class)));
    L9:
        return null;
    }

    @VisibleForTesting
    @NotNull
    public final Call.Factory getOkHttpClient$vungle_ads_release() {
        return this.okHttpClient;
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @NotNull
    public com.vungle.ads.internal.network.a<Void> pingTPAT(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "ua");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Request r4 = defaultBuilder(r2, HttpUrl.Companion.get(r3).newBuilder().build().toString()).get().build();
        return new c(this.okHttpClient.newCall(r4), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @Nullable
    public com.vungle.ads.internal.network.a<Void> ri(@NotNull String r11, @NotNull String r12, @NotNull com.vungle.ads.internal.model.d r13) {
        Intrinsics.checkNotNullParameter(r11, "ua");
        Intrinsics.checkNotNullParameter(r12, "path");
        Intrinsics.checkNotNullParameter(r13, "body");
        kotlinx.serialization.json.a r1 = json;     // Catch: Exception -> L5
        kotlinx.serialization.c<Object> r2 = kotlinx.serialization.h.b(r1.a(), z.m(com.vungle.ads.internal.model.d.class));     // Catch: Exception -> L5
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");     // Catch: Exception -> L5
        return new c(this.okHttpClient.newCall(defaultBuilder(r11, r12).post(RequestBody.Companion.create(r1.c(r2, r13), null)).build()), this.emptyResponseConverter);
    L5:
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 101, "Error with url: " + r12, null, null, null, 28, null);
        return null;
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @NotNull
    public com.vungle.ads.internal.network.a<Void> sendAdMarkup(@NotNull String r2, @NotNull RequestBody r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "requestBody");
        Request r4 = defaultBuilder("debug", HttpUrl.Companion.get(r2).newBuilder().build().toString()).post(r3).build();
        return new c(this.okHttpClient.newCall(r4), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @NotNull
    public com.vungle.ads.internal.network.a<Void> sendErrors(@NotNull String r2, @NotNull String r3, @NotNull RequestBody r4) {
        Intrinsics.checkNotNullParameter(r2, "ua");
        Intrinsics.checkNotNullParameter(r3, "path");
        Intrinsics.checkNotNullParameter(r4, "requestBody");
        Request r5 = defaultProtoBufBuilder(r2, HttpUrl.Companion.get(r3).newBuilder().build().toString()).post(r4).build();
        return new c(this.okHttpClient.newCall(r5), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    @NotNull
    public com.vungle.ads.internal.network.a<Void> sendMetrics(@NotNull String r2, @NotNull String r3, @NotNull RequestBody r4) {
        Intrinsics.checkNotNullParameter(r2, "ua");
        Intrinsics.checkNotNullParameter(r3, "path");
        Intrinsics.checkNotNullParameter(r4, "requestBody");
        Request r5 = defaultProtoBufBuilder(r2, HttpUrl.Companion.get(r3).newBuilder().build().toString()).post(r4).build();
        return new c(this.okHttpClient.newCall(r5), this.emptyResponseConverter);
    }

    @Override // com.vungle.ads.internal.network.VungleApi
    public void setAppId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "appId");
        this.appId = r2;
    }
}
