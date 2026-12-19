package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class WebViewLayerConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private WebViewLayerConfigData a;

    @DontProguardClass
    public static final class WebViewLayerConfigData {

        @NotNull
        private final List<b> configs;

        /* JADX WARN: Multi-variable type inference failed */
        public WebViewLayerConfigData() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public WebViewLayerConfigData(@NotNull List<b> r2) {
            Intrinsics.checkNotNullParameter(r2, "configs");
            this.configs = r2;
        }

        public /* synthetic */ WebViewLayerConfigData(List r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = new ArrayList();
        L5:
            this(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ WebViewLayerConfigData copy$default(WebViewLayerConfigData r0, List r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.configs;
        L6:
            return r0.copy(r1);
        }

        @NotNull
        public final List<b> component1() {
            return this.configs;
        }

        @NotNull
        public final WebViewLayerConfigData copy(@NotNull List<b> r2) {
            Intrinsics.checkNotNullParameter(r2, "configs");
            return new WebViewLayerConfigData(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof WebViewLayerConfigData) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.configs, ((WebViewLayerConfigData) r4).configs) == true) goto L11;
            return false;
        L11:
            return true;
        }

        @NotNull
        public final List<b> getConfigs() {
            return this.configs;
        }

        public int hashCode() {
            return this.configs.hashCode();
        }

        @NotNull
        public String toString() {
            return "WebViewLayerConfigData(configs=" + this.configs + ')';
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b {

        @SerializedName("sdk_int")
        private final int a;

        @SerializedName("webview_version")
        @NotNull
        private final String b;

        @SerializedName(UserInfoKS.kvo_scene)
        private final int c;

        public b() {
            this.b = "";
            this.c = -1;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        @NotNull
        public final String c() {
            return this.b;
        }
    }

    static {
        b = new a(null);
    }

    public WebViewLayerConfig() {
    }

    @Nullable
    public final WebViewLayerConfigData a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.WEBVIEW_LAYER_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (CommonExtensionsKt.k(r5) == true) goto L10;
        com.yy.base.logger.m.d("WebViewLayerConfig", "parseConfig error, configs is null or empty", new Object[0]);
        return;
    L10:
        this.a = (WebViewLayerConfigData) com.yy.base.utils.json.a.j(r5, WebViewLayerConfigData.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("WebViewLayerConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
    }
}
