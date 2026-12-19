package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.inmobi.media.e5;
import com.inmobi.media.m6;
import com.inmobi.media.z5;
import java.lang.reflect.GenericDeclaration;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public abstract class Config {

    @NotNull
    public static final a Companion = null;

    @e5
    @Nullable
    private String accountId;

    @NotNull
    private z5 includeIds;

    @e5
    private long lastUpdateTimeStamp;

    public static final class a {
        public a() {
        }

        @JvmStatic
        @NotNull
        public final Config a(@NotNull String r2, @Nullable String r3) {
            Intrinsics.checkNotNullParameter(r2, "configType");
            switch(r2.hashCode()) {
                case -60641721: goto L22;
                case 96432: goto L18;
                case 3506402: goto L14;
                case 780346297: goto L10;
                case 2088265419: goto L6;
                default: goto L26;
            };
        L6:
            if (r2.equals("signals") == false) goto L26;
            return new SignalsConfig(r3);
        L10:
            if (r2.equals("telemetry") == false) goto L26;
            return new TelemetryConfig(r3);
        L14:
            if (r2.equals("root") == false) goto L26;
            return new RootConfig(r3);
        L18:
            if (r2.equals("ads") == false) goto L26;
            return new AdConfig(r3);
        L22:
            if (r2.equals("crashReporting") == false) goto L26;
            return new CrashConfig(r3);
        L26:
            return new AdConfig(r3);
        }

        @JvmStatic
        @Nullable
        public final Config a(@NotNull String r3, @NotNull JSONObject r4, @Nullable String r5, long r6) {
            GenericDeclaration r0 = AdConfig.class;
            Intrinsics.checkNotNullParameter(r3, "configType");
            Intrinsics.checkNotNullParameter(r4, "jsonObject");
            switch(r3.hashCode()) {
                case -60641721: goto L20;
                case 96432: goto L17;
                case 3506402: goto L14;
                case 780346297: goto L10;
                case 2088265419: goto L6;
                default: goto L18;
            };
        L17:
            r3.equals("ads");
        L18:
            m6 r7 = AdConfig.Companion.a();
        L23:
            Config r8 = (Config) r7.a(r4, r0);
            if (r8 == null) goto L27;
            r8.setAccountId$media_release(r5);
            r8.setLastUpdateTimeStamp(r6);
        L27:
            return r8;
        L6:
            if (r3.equals("signals") == false) goto L18;
            r7 = SignalsConfig.Companion.a();
            r0 = SignalsConfig.class;
            goto L23
        L10:
            if (r3.equals("telemetry") == false) goto L18;
            r7 = TelemetryConfig.Companion.a();
            r0 = TelemetryConfig.class;
            goto L23
        L14:
            if (r3.equals("root") == false) goto L18;
            r7 = RootConfig.Companion.a();
            r0 = RootConfig.class;
            goto L23
        L20:
            if (r3.equals("crashReporting") == false) goto L18;
            CrashConfig.Companion.getClass();
            r7 = new m6();
            r0 = CrashConfig.class;
            goto L23
        }
    }

    static {
        Companion = new a();
    }

    public Config(@Nullable String r4) {
        this.accountId = r4;
        this.includeIds = new z5(false, 1, null);
    }

    @JvmStatic
    @Nullable
    public static final Config fromJSON(@NotNull String r6, @NotNull JSONObject r7, @Nullable String r8, long r9) {
        return Companion.a(r6, r7, r8, r9);
    }

    @JvmStatic
    @NotNull
    public static final Config newInstance(@NotNull String r1, @Nullable String r2) {
        return Companion.a(r1, r2);
    }

    public boolean equals(@Nullable Object r5) {
        if ((r5 instanceof Config) == true) goto L5;
        return false;
    L5:
        Config r6 = (Config) r5;
        if (Intrinsics.c(r6.getType(), getType()) == false) goto L17;
        String r0 = this.accountId;
        if (r0 == null) goto L10;
    L12:
        if (r0 != null) goto L14;
        return false;
    L14:
        if (h.A(r0, r6.accountId, false, 2, null) == false) goto L19;
    L15:
        return true;
    L19:
        return false;
    L10:
        if (r6.accountId != null) goto L12;
    L17:
        return false;
    }

    @VisibleForTesting
    @Nullable
    public final String getAccountId() {
        return this.accountId;
    }

    @Nullable
    public final String getAccountId$media_release() {
        return this.accountId;
    }

    @NotNull
    public final z5 getIncludeIdParams() {
        return this.includeIds;
    }

    public final long getLastUpdateTimeStamp() {
        return this.lastUpdateTimeStamp;
    }

    @NotNull
    public abstract String getType();

    public int hashCode() {
        int r0 = getType().hashCode();
        String r1 = this.accountId;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public abstract boolean isValid();

    public final void setAccountId$media_release(@Nullable String r1) {
        this.accountId = r1;
    }

    public final void setLastUpdateTimeStamp(long r1) {
        this.lastUpdateTimeStamp = r1;
    }

    @NotNull
    public abstract JSONObject toJson();
}
