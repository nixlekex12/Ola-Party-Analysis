package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ChannelNotifyInterceptorConfig extends a {

    @NotNull
    private final String a;

    @NotNull
    private List<Config> b;

    @Keep
    public static final class Config {

        @NotNull
        private final List<Integer> blackPluginType;
        private final boolean onlyChannelWindow;
        private final boolean removeUi;

        @NotNull
        private final String sName;

        @NotNull
        private final List<Long> uris;

        public Config() {
            this.sName = "";
            this.uris = kotlin.collections.r.m();
            this.blackPluginType = kotlin.collections.r.m();
        }

        @NotNull
        public final List<Integer> getBlackPluginType() {
            return this.blackPluginType;
        }

        public final boolean getOnlyChannelWindow() {
            return this.onlyChannelWindow;
        }

        public final boolean getRemoveUi() {
            return this.removeUi;
        }

        @NotNull
        public final String getSName() {
            return this.sName;
        }

        @NotNull
        public final List<Long> getUris() {
            return this.uris;
        }
    }

    public ChannelNotifyInterceptorConfig() {
        this.a = "ChannelNotifyInterceptorConfig";
        this.b = kotlin.collections.r.m();
    }

    @Nullable
    public final Config a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "sName");
        Iterator<T> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (Intrinsics.c(((Config) r1).getSName(), r4) == false) goto L4;
    L10:
        return (Config) r1;
    L8:
        r1 = null;
        goto L10
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_NOTIFY_INTERCEPTOR;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 == null) goto L14;
        List<Config> r5 = com.yy.base.utils.json.a.i(r4, Config.class);     // Catch: Exception -> L9
        if (r5 != null) goto L6;
        r5 = kotlin.collections.r.m();     // Catch: Exception -> L9
    L7:
        this.b = r5;     // Catch: Exception -> L9
        return;
    L6:
        Intrinsics.checkNotNullExpressionValue(r5, "JsonParser.parseJsonList…lass.java) ?: emptyList()");     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.yy.base.logger.m.c(this.a, "parseConfig error", e, new Object[0]);
        return;
    }
}
