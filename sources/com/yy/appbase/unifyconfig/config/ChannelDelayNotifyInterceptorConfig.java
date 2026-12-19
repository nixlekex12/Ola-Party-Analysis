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
public final class ChannelDelayNotifyInterceptorConfig extends a {

    @NotNull
    private final String a;

    @NotNull
    private List<DelayNotifyConfig> b;

    @Keep
    public static final class DelayNotifyConfig {
        private final long delay_after_game;
        private final long delay_from_receive;
        private final long delay_timeout;
        private final boolean delay_to_game_start;

        @NotNull
        private final List<Service> service;

        public DelayNotifyConfig(@NotNull List<Service> r2, boolean r3, long r4, long r6, long r8) {
            Intrinsics.checkNotNullParameter(r2, "service");
            this.service = r2;
            this.delay_to_game_start = r3;
            this.delay_after_game = r4;
            this.delay_from_receive = r6;
            this.delay_timeout = r8;
        }

        public final long getDelay_after_game() {
            return this.delay_after_game;
        }

        public final long getDelay_from_receive() {
            return this.delay_from_receive;
        }

        public final long getDelay_timeout() {
            return this.delay_timeout;
        }

        public final boolean getDelay_to_game_start() {
            return this.delay_to_game_start;
        }

        @NotNull
        public final List<Service> getService() {
            return this.service;
        }

        @NotNull
        public String toString() {
            return "(delay_to_game_start=" + this.delay_to_game_start + ", delay_after_game=" + this.delay_after_game + ", delay_from_receive=" + this.delay_from_receive + ", delay_timeout=" + this.delay_timeout + ')';
        }
    }

    @Keep
    public static final class Service {

        @NotNull
        private final String sName;

        @NotNull
        private final List<Long> uris;

        public Service(@NotNull String r2, @NotNull List<Long> r3) {
            Intrinsics.checkNotNullParameter(r2, "sName");
            Intrinsics.checkNotNullParameter(r3, "uris");
            this.sName = r2;
            this.uris = r3;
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

    public ChannelDelayNotifyInterceptorConfig() {
        this.a = "ChannelDelayNotifyInterceptorConfig";
        this.b = kotlin.collections.r.m();
    }

    @Nullable
    public final DelayNotifyConfig a(@NotNull String r10, long r11) {
        Intrinsics.checkNotNullParameter(r10, "sName");
        Iterator<T> r0 = this.b.iterator();
    L3:
        Object r2 = null;
        if (r0.hasNext() == false) goto L22;
        Object r1 = r0.next();
        Iterator<T> r3 = ((DelayNotifyConfig) r1).getService().iterator();
    L6:
        boolean r5 = true;
        if (r3.hasNext() == false) goto L16;
        Object r4 = r3.next();
        Service r7 = (Service) r4;
        if (Intrinsics.c(r7.getSName(), r10) == true) goto L11;
    L13:
        boolean r8 = false;
    L14:
        if (r8 == false) goto L6;
        r2 = r4;
        goto L16
    L11:
        if (r7.getUris().contains(Long.valueOf(r11)) == false) goto L13;
        r8 = true;
    L16:
        if (r2 != null) goto L19;
        r5 = false;
    L19:
        if (r5 == false) goto L3;
        r2 = r1;
    L22:
        return (DelayNotifyConfig) r2;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_DELAY_NOTIFY_INTERCEPTOR;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 == null) goto L14;
        List<DelayNotifyConfig> r5 = com.yy.base.utils.json.a.i(r4, DelayNotifyConfig.class);     // Catch: Exception -> L9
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
