package tv.athena.live.api;

import android.app.Application;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class GslbSDKConfig {

    @Nullable
    private Application application;

    @Nullable
    private String gslbAppId;
    private boolean shouldGslbPrintLog;

    public GslbSDKConfig() {
    }

    @Nullable
    public final Application getApplication() {
        return this.application;
    }

    @Nullable
    public final String getGslbAppId() {
        return this.gslbAppId;
    }

    public final boolean getShouldGslbPrintLog() {
        return this.shouldGslbPrintLog;
    }

    public final void setApplication(@Nullable Application r1) {
        this.application = r1;
    }

    public final void setGslbAppId(@Nullable String r1) {
        this.gslbAppId = r1;
    }

    public final void setShouldGslbPrintLog(boolean r1) {
        this.shouldGslbPrintLog = r1;
    }
}
