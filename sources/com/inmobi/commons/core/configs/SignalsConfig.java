package com.inmobi.commons.core.configs;

import android.webkit.URLUtil;
import androidx.annotation.Keep;
import com.inmobi.commons.utils.json.Constructor;
import com.inmobi.media.d7;
import com.inmobi.media.e5;
import com.inmobi.media.kc;
import com.inmobi.media.m6;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class SignalsConfig extends Config {

    @NotNull
    public static final a Companion = null;

    @e5
    private final String TAG;

    @Nullable
    private JSONObject ext;

    @NotNull
    private IceConfig ice;

    @NotNull
    private String kA;

    @NotNull
    private NovatiqConfig novatiqConfig;

    @NotNull
    private SessionConfig session;

    @NotNull
    private UnifiedIdServiceConfig unifiedIdServiceConfig;
    private int vAK;

    @Keep
    @Metadata
    public static final class CellIceConfig {
        private boolean cce;
        private int cof;
        private boolean vce;

        public CellIceConfig() {
        }

        public final boolean getCce() {
            return this.cce;
        }

        public final int getCof() {
            return this.cof;
        }

        public final boolean getVce() {
            return this.vce;
        }

        public final void setCce(boolean r1) {
            this.cce = r1;
        }

        public final void setCof(int r1) {
            this.cof = r1;
        }

        public final void setVce(boolean r1) {
            this.vce = r1;
        }
    }

    @Keep
    @Metadata
    public static final class IceConfig {

        @NotNull
        private CellIceConfig c;
        private boolean locationEnabled;
        private int sampleInterval;
        private boolean sessionEnabled;
        private int stopRequestTimeout;

        @NotNull
        private WifiIceConfig w;

        public IceConfig() {
            this.sampleInterval = 300;
            this.stopRequestTimeout = 3;
            this.w = new WifiIceConfig();
            this.c = new CellIceConfig();
        }

        public final int getCellOperatorFlag() {
            return this.c.getCof();
        }

        public final int getSampleInterval() {
            return this.sampleInterval;
        }

        public final int getStopRequestTimeout() {
            return this.stopRequestTimeout;
        }

        public final int getWifiFlag() {
            return this.w.getWf();
        }

        public final boolean isConnectedCellTowerEnabled() {
            return this.c.getCce();
        }

        public final boolean isConnectedWifiEnabled() {
            return this.w.getCwe();
        }

        public final boolean isLocationEnabled() {
            return this.locationEnabled;
        }

        public final boolean isSessionEnabled() {
            return this.sessionEnabled;
        }

        public final boolean isValid() {
            if (getSampleInterval() >= 0) goto L5;
        L11:
            return false;
        L5:
            if (getStopRequestTimeout() < 0) goto L11;
            if (getWifiFlag() < 0) goto L11;
            if (getCellOperatorFlag() < 0) goto L11;
            return true;
        }

        public final boolean isVisibleCellTowerEnabled() {
            return this.c.getVce();
        }

        public final boolean isVisibleWifiEnabled() {
            return this.w.getVwe();
        }
    }

    @Keep
    @Metadata
    public static final class NovatiqConfig {

        @NotNull
        private String beaconUrl;

        @NotNull
        private List<String> carrierNames;
        private boolean isNovatiqEnabled;

        public NovatiqConfig() {
            this.isNovatiqEnabled = true;
            this.carrierNames = r.m();
            this.beaconUrl = "https://spadsync.com/sync";
        }

        @NotNull
        public final String getBeaconUrl() {
            return this.beaconUrl;
        }

        @NotNull
        public final List<String> getCarrierNames() {
            return this.carrierNames;
        }

        public final boolean isNovatiqEnabled() {
            return this.isNovatiqEnabled;
        }
    }

    @Keep
    @Metadata
    public static final class SessionConfig {

        @NotNull
        private List<Integer> control;

        public SessionConfig() {
            this.control = r.p(new Integer[]{0, 1, 2, 3, 4, 5, 6});
        }

        @NotNull
        public final List<Integer> getSigControlList() {
            return this.control;
        }
    }

    @Keep
    @Metadata
    public static final class UnifiedIdServiceConfig {
        private boolean enabled;
        private int maxRetries;
        private int retryInterval;
        private int timeout;

        @NotNull
        private String url;

        public UnifiedIdServiceConfig() {
            this.url = "https://unif-id.ssp.inmobi.com/fetch";
            this.timeout = 10;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final int getRetryInterval() {
            return this.retryInterval;
        }

        public final int getTimeout() {
            return this.timeout;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public final boolean isEnabled() {
            return this.enabled;
        }

        public final boolean isValid() {
            if (URLUtil.isValidUrl(this.url) == true) goto L5;
        L11:
            return false;
        L5:
            if (this.maxRetries < 0) goto L11;
            if (this.timeout < 0) goto L11;
            if (this.retryInterval < 0) goto L11;
            return true;
        }

        public final void setMaxRetries(int r1) {
            this.maxRetries = r1;
        }

        public final void setRetryInterval(int r1) {
            this.retryInterval = r1;
        }

        public final void setTimeout(int r1) {
            this.timeout = r1;
        }

        public final void setUrl(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.url = r2;
        }
    }

    @Keep
    @Metadata
    public static final class WifiIceConfig {
        private boolean cwe;
        private boolean vwe;
        private int wf;

        public WifiIceConfig() {
        }

        public final boolean getCwe() {
            return this.cwe;
        }

        public final boolean getVwe() {
            return this.vwe;
        }

        public final int getWf() {
            return this.wf;
        }

        public final void setCwe(boolean r1) {
            this.cwe = r1;
        }

        public final void setVwe(boolean r1) {
            this.vwe = r1;
        }

        public final void setWf(int r1) {
            this.wf = r1;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.inmobi.commons.core.configs.SignalsConfig$a$a, reason: collision with other inner class name */
        public static final class C0559a implements Constructor<List<? extends String>> {
            public C0559a() {
            }

            @Override // com.inmobi.commons.utils.json.Constructor
            public List<? extends String> construct() {
                return new ArrayList();
            }
        }

        public static final class b implements Constructor<List<? extends Integer>> {
            public b() {
            }

            @Override // com.inmobi.commons.utils.json.Constructor
            public List<? extends Integer> construct() {
                return new ArrayList();
            }
        }

        public a() {
        }

        @NotNull
        public final m6<SignalsConfig> a() {
            return new m6().a(new kc("carrierNames", NovatiqConfig.class), new d7(new C0559a(), String.class)).a(new kc("control", SessionConfig.class), new d7(new b(), Integer.TYPE));
        }
    }

    static {
        Companion = new a();
    }

    public SignalsConfig(@Nullable String r1) {
        super(r1);
        this.TAG = "SignalsConfig";
        this.ice = new IceConfig();
        this.unifiedIdServiceConfig = new UnifiedIdServiceConfig();
        this.novatiqConfig = new NovatiqConfig();
        this.session = new SessionConfig();
        this.kA = "wWFMAWbSEtvl5VxZbQGMK7";
        this.vAK = 1;
    }

    @NotNull
    public final String getAK() {
        return this.kA;
    }

    public final int getAKV() {
        return this.vAK;
    }

    @Nullable
    public final JSONObject getExt() {
        return this.ext;
    }

    @NotNull
    public final IceConfig getIceConfig() {
        return this.ice;
    }

    @NotNull
    public final NovatiqConfig getNovatiqConfig() {
        return this.novatiqConfig;
    }

    @NotNull
    public final SessionConfig getSessionConfig() {
        return this.session;
    }

    @Override // com.inmobi.commons.core.configs.Config
    @NotNull
    public String getType() {
        return "signals";
    }

    @NotNull
    public final UnifiedIdServiceConfig getUnifiedIdServiceConfig() {
        return this.unifiedIdServiceConfig;
    }

    @Override // com.inmobi.commons.core.configs.Config
    public boolean isValid() {
        if (this.ice.isValid() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.unifiedIdServiceConfig.isValid() == false) goto L7;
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
