package tv.athena.live.api;

import android.app.Application;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class LivePlatformConfig {

    @Nullable
    private String channelBroadcastGroupType;

    @Nullable
    private ChannelSDKConfig channelConfig;

    @Nullable
    private String compAppId;

    @Nullable
    private GslbSDKConfig gslbSDKConfig;

    @Nullable
    private ILogDelegate logDelegate;

    @Nullable
    private Application mApplicationContext;

    @Nullable
    private IAthDnsHostResolve mIAthDnsHostResolve;

    @Nullable
    private Function0<Long> mServerTime;

    @Nullable
    private MediaSDKConfig mediaConfig;

    @Nullable
    private ServiceSDKConfig serviceSDKConfig;

    public LivePlatformConfig() {
    }

    @Nullable
    public final String getChannelBroadcastGroupType() {
        return this.channelBroadcastGroupType;
    }

    @Nullable
    public final ChannelSDKConfig getChannelConfig() {
        return this.channelConfig;
    }

    @Nullable
    public final String getCompAppId() {
        return this.compAppId;
    }

    @Nullable
    public final GslbSDKConfig getGslbSDKConfig() {
        return this.gslbSDKConfig;
    }

    @Nullable
    public final ILogDelegate getLogDelegate() {
        return this.logDelegate;
    }

    @Nullable
    public final Application getMApplicationContext() {
        return this.mApplicationContext;
    }

    @Nullable
    public final IAthDnsHostResolve getMIAthDnsHostResolve() {
        return this.mIAthDnsHostResolve;
    }

    @Nullable
    public final Function0<Long> getMServerTime() {
        return this.mServerTime;
    }

    @Nullable
    public final MediaSDKConfig getMediaConfig() {
        return this.mediaConfig;
    }

    @Nullable
    public final Function0<Long> getServerTime() {
        return this.mServerTime;
    }

    @Nullable
    public final ServiceSDKConfig getServiceSDKConfig() {
        return this.serviceSDKConfig;
    }

    public final void setChannelBroadcastGroupType(@Nullable String r1) {
        this.channelBroadcastGroupType = r1;
    }

    public final void setChannelConfig(@Nullable ChannelSDKConfig r1) {
        this.channelConfig = r1;
    }

    public final void setCompAppId(@Nullable String r1) {
        this.compAppId = r1;
    }

    public final void setGslbSDKConfig(@Nullable GslbSDKConfig r1) {
        this.gslbSDKConfig = r1;
    }

    public final void setLogDelegate(@Nullable ILogDelegate r1) {
        this.logDelegate = r1;
    }

    public final void setMApplicationContext(@Nullable Application r1) {
        this.mApplicationContext = r1;
    }

    public final void setMIAthDnsHostResolve(@Nullable IAthDnsHostResolve r1) {
        this.mIAthDnsHostResolve = r1;
    }

    public final void setMServerTime(@Nullable Function0<Long> r1) {
        this.mServerTime = r1;
    }

    public final void setMediaConfig(@Nullable MediaSDKConfig r1) {
        this.mediaConfig = r1;
    }

    public final void setServerTime(@Nullable Function0<Long> r1) {
        this.mServerTime = r1;
    }

    public final void setServiceSDKConfig(@Nullable ServiceSDKConfig r1) {
        this.serviceSDKConfig = r1;
    }
}
