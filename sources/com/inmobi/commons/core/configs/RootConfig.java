package com.inmobi.commons.core.configs;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import com.inmobi.commons.utils.json.Constructor;
import com.inmobi.media.d7;
import com.inmobi.media.e5;
import com.inmobi.media.ia;
import com.inmobi.media.kc;
import com.inmobi.media.m6;
import com.inmobi.media.p4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class RootConfig extends Config {

    @NotNull
    public static final a Companion = null;
    public static final long DEFAULT_EXPIRY = 86400;

    @NotNull
    public static final String DEFAULT_FALLBACK_URL = "https://config.inmobi.com/config-server/v1/config/secure.cfg";
    public static final int DEFAULT_MAX_RETRIES = 3;
    public static final int DEFAULT_RETRY_INTERVAL = 60;

    @NotNull
    public static final String DEFAULT_URL = "";
    public static final int DEFAULT_WAIT_TIME = 3;

    @NotNull
    private static final Object sAcquisitionLock = null;

    @e5
    private final String TAG;

    @Nullable
    private List<ComponentConfig> components;

    @ia
    @Nullable
    private GDPR gdpr;
    private int maxRetries;
    private boolean monetizationDisabled;
    private int retryInterval;
    private int waitTime;

    @Keep
    @Metadata
    public static final class ComponentConfig {
        private long expiry;

        @NotNull
        private String fallbackUrl;

        @NotNull
        private String type;

        @NotNull
        private String url;

        public ComponentConfig() {
            this.type = "";
            this.expiry = Long.MAX_VALUE;
            this.url = "";
            this.fallbackUrl = RootConfig.DEFAULT_FALLBACK_URL;
        }

        public final long getExpiry() {
            return this.expiry;
        }

        @NotNull
        public final String getFallbackUrl() {
            return this.fallbackUrl;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final boolean isValid() {
            String r0 = getType();
            if (r0 == null) goto L27;
            if (h.f1(r0).toString().length() != 0) goto L7;
            boolean r1 = true;
        L8:
            if (r1 == false) goto L11;
            return false;
        L11:
            if (getExpiry() >= 0) goto L13;
        L25:
            return false;
        L13:
            if (getExpiry() > 864000) goto L25;
            if (p4.a(this.url) == false) goto L19;
            return false;
        L19:
            if (Intrinsics.c("root", getType()) == true) goto L21;
            return true;
        L21:
            if (p4.a(this.fallbackUrl) == false) goto L29;
            return false;
        L29:
            return true;
        L7:
            r1 = false;
            goto L8
        L27:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
    }

    @Keep
    @Metadata
    public static final class GDPR {

        @ia
        @Nullable
        private Boolean transmitRequest;

        public GDPR() {
            this.transmitRequest = Boolean.TRUE;
        }

        @Nullable
        public final Boolean getTransmitRequest() {
            return this.transmitRequest;
        }

        public final boolean isValid() {
            if (this.transmitRequest == null) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.inmobi.commons.core.configs.RootConfig$a$a, reason: collision with other inner class name */
        public static final class C0558a implements Constructor<List<? extends ComponentConfig>> {
            public C0558a() {
            }

            @Override // com.inmobi.commons.utils.json.Constructor
            public List<? extends ComponentConfig> construct() {
                return new ArrayList();
            }
        }

        public a() {
        }

        @NotNull
        public final m6<RootConfig> a() {
            return new m6().a(new kc("components", RootConfig.class), new d7(new C0558a(), ComponentConfig.class));
        }
    }

    static {
        Companion = new a();
        sAcquisitionLock = new Object();
    }

    public RootConfig(@Nullable String r2) {
        super(r2);
        this.TAG = "RootConfig";
        this.maxRetries = 3;
        this.retryInterval = 60;
        this.waitTime = 3;
        this.gdpr = new GDPR();
        this.components = r.m();
    }

    public static final /* synthetic */ Object access$getSAcquisitionLock$cp() {
        return sAcquisitionLock;
    }

    public final long getExpiryForType(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "type");
        Object r0 = sAcquisitionLock;
        monitor-enter(r0);
        List<ComponentConfig> r1 = this.components;     // Catch: Throwable -> L18
        if (r1 == null) goto L15;
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L18
    L9:
        if (r2.hasNext() == false) goto L15;
        ComponentConfig r3 = (ComponentConfig) r2.next();     // Catch: Throwable -> L18
        if (Intrinsics.c(r5, r3.getType()) == false) goto L9;
        long r4 = r3.getExpiry();     // Catch: Throwable -> L18
        monitor-exit(r0);
        return r4;
    L15:
        monitor-exit(r0);
        return 86400;
    L18:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final String getFallbackUrlForRootType() {
        Object r0 = sAcquisitionLock;
        monitor-enter(r0);
        List<ComponentConfig> r1 = this.components;     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L18
    L9:
        if (r2.hasNext() == false) goto L16;
        ComponentConfig r3 = (ComponentConfig) r2.next();     // Catch: Throwable -> L18
        if (Intrinsics.c("root", r3.getType()) == false) goto L9;
        String r4 = r3.getFallbackUrl();     // Catch: Throwable -> L18
        monitor-exit(r0);
        return r4;
    L16:
        monitor-exit(r0);
        return DEFAULT_FALLBACK_URL;
    L18:
        th = move-exception;
        throw th;
    }

    public final int getMaxRetries() {
        return this.maxRetries;
    }

    public final int getRetryInterval() {
        return this.retryInterval;
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public String getType() {
        return "root";
    }

    @NotNull
    public final String getUrlForType(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "type");
        Object r0 = sAcquisitionLock;
        monitor-enter(r0);
        List<ComponentConfig> r1 = this.components;     // Catch: Throwable -> L18
        if (r1 == null) goto L16;
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L18
    L9:
        if (r2.hasNext() == false) goto L16;
        ComponentConfig r3 = (ComponentConfig) r2.next();     // Catch: Throwable -> L18
        if (Intrinsics.c(r5, r3.getType()) == false) goto L9;
        String r6 = r3.getUrl();     // Catch: Throwable -> L18
        monitor-exit(r0);
        return r6;
    L16:
        monitor-exit(r0);
        return "";
    L18:
        th = move-exception;
        throw th;
    }

    public final int getWaitTime() {
        return this.waitTime;
    }

    public final boolean isMonetizationDisabled() {
        return this.monetizationDisabled;
    }

    @VisibleForTesting
    public final boolean isSameAs(@NotNull RootConfig r7) {
        Intrinsics.checkNotNullParameter(r7, "config");
        if (getAccountId$media_release() != null) goto L7;
        if (r7.getAccountId$media_release() != null) goto L7;
    L10:
        boolean r0 = true;
    L12:
        if (r0 == true) goto L14;
    L22:
        return false;
    L14:
        if (r7.maxRetries != this.maxRetries) goto L22;
        if (r7.retryInterval != this.retryInterval) goto L22;
        if (r7.waitTime != this.waitTime) goto L22;
        if (r7.monetizationDisabled != this.monetizationDisabled) goto L22;
        return true;
    L7:
        if (getAccountId$media_release() != null) goto L9;
    L11:
        r0 = false;
        goto L12
    L9:
        if (h.A(getAccountId$media_release(), r7.getAccountId$media_release(), false, 2, null) == false) goto L11;
        goto L10
    }

    @Override // com.inmobi.commons.core.configs.Config
    public boolean isValid() {
        Intrinsics.checkNotNullExpressionValue(this.TAG, "TAG");
        Intrinsics.o("isValid ", this.gdpr);
        if (this.maxRetries >= 0) goto L5;
    L37:
        return false;
    L5:
        if (this.retryInterval < 0) goto L37;
        if (this.waitTime < 0) goto L37;
        Object r0 = sAcquisitionLock;
        monitor-enter(r0);
        List<ComponentConfig> r2 = this.components;     // Catch: Throwable -> L34
        if (r2 != null) goto L14;
        Unit r3 = null;
    L22:
        if (r3 != null) goto L25;
        monitor-exit(r0);
        return false;
    L25:
        Unit r4 = Unit.a;     // Catch: Throwable -> L34
        monitor-exit(r0);
        GDPR r1 = this.gdpr;
        if (r1 != null) goto L31;
        return false;
    L31:
        if (r1.isValid() != true) goto L43;
        return true;
    L43:
        return false;
    L14:
        Iterator<T> r5 = r2.iterator();     // Catch: Throwable -> L34
    L16:
        if (r5.hasNext() == false) goto L21;
        if (((ComponentConfig) r5.next()).isValid() == true) goto L16;
        monitor-exit(r0);
        return false;
    L21:
        r3 = Unit.a;     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        throw th;
    }

    public final boolean shouldTransmitRequest() {
        GDPR r0 = this.gdpr;
        if (r0 == null) goto L7;
        Boolean r1 = r0.getTransmitRequest();
        if (r1 == null) goto L7;
        return r1.booleanValue();
    L7:
        return true;
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public JSONObject toJson() {
        JSONObject r0 = Companion.a().a(this);
        if (r0 != null) goto L6;
        Intrinsics.checkNotNullExpressionValue(this.TAG, "TAG");
        return new JSONObject();
    L6:
        return r0;
    }
}
