package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class ChannelCommonConfig {

    @SerializedName("auto_leave_3dparty")
    private boolean autoLeave3dparty;

    @SerializedName("capture_volume_interval")
    private long captureVolumeInterval;

    @SerializedName("channel_drawer_touch_percentage")
    private float channelDrawerTouchPercentage;

    @SerializedName("channel_suppress_threshold")
    private int channelSuppressThreshold;

    @SerializedName("create_channel_entry_types")
    @NotNull
    private final int[] createChannelEntryTypes;

    @SerializedName("default_drawer_touch_percent_411")
    private float defalutDrawerTouchPercent;

    @SerializedName("default_plugin_audio_config")
    @Nullable
    private SceneAudioConfig defalutPluginAudioConfig;

    @SerializedName("defaultCreateFamilyNeedApproval")
    private boolean defaultCreateFamilyNeedApproval;

    @SerializedName("delay_init_party_page")
    private boolean delayInitPartyPage;

    @SerializedName("disable_plugin_id_list")
    @NotNull
    private Map<String, ? extends List<String>> disablePluginIdList;

    @SerializedName("enable_aec_quality_first")
    private boolean enableAecQualityFirst;

    @SerializedName("enable_agc")
    private boolean enableAgc;

    @SerializedName("enable_compatible_params")
    private boolean enableCompatibleParams;

    @SerializedName("enableLazyLoadCalculatorView")
    private boolean enableLazyLoadCalculatorView;

    @SerializedName("enable_live_cover_gif")
    private boolean enableLiveCoverGif;

    @SerializedName("enable_live_server_time")
    private boolean enableLiveServerTime;

    @SerializedName("finalPresenterDelayTime")
    private long finalPresenterDelayTime;

    @SerializedName("drawer_h5_data_entry_enable")
    private boolean isDrawerDataEntryH5Enable;

    @SerializedName("live_data_config")
    @NotNull
    private List<LiveDataNationConfig> liveDataConfig;

    @SerializedName("live_top_bitmap_concat")
    @Nullable
    private Integer liveTopBitmapConcat;

    @SerializedName("min_entry_channel_interval_limit")
    private long minEntryChannelIntervalLimit;

    @SerializedName("party_history_refresh_interval")
    private long partyHistoryRefreshInterval;

    @SerializedName("play_volume_interval")
    private long playVolumeInterval;

    @SerializedName("plugin_audio_config_list")
    @Nullable
    private ArrayList<PluginAudioConfig> pluginAudioConfigList;

    @SerializedName("plugin_drawer_touch_percent_list_411")
    @NotNull
    private ArrayList<PluginDrawerTouchPercent> pluginDrawerTouchPercentList;

    @SerializedName("share_nearby_times")
    private int shareNearbyTimes;

    @SerializedName("show_match_game_tips_delay")
    private long showMatchGameTipsDelay;

    @SerializedName("valid_entry_channel_interval_limit")
    private long validEntryChannelIntervalLimit;

    public ChannelCommonConfig() {
        this.createChannelEntryTypes = new int[]{4, 1, 2, 3};
        this.liveDataConfig = new ArrayList();
        this.channelSuppressThreshold = -1;
        this.pluginDrawerTouchPercentList = new ArrayList();
        this.playVolumeInterval = 500;
        this.captureVolumeInterval = 500;
        this.liveTopBitmapConcat = 1;
        this.shareNearbyTimes = 3;
        this.enableAecQualityFirst = true;
        this.validEntryChannelIntervalLimit = 3000;
        this.partyHistoryRefreshInterval = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        this.disablePluginIdList = kotlin.collections.j0.h();
        this.finalPresenterDelayTime = 300;
    }

    public final boolean getAutoLeave3dparty() {
        return this.autoLeave3dparty;
    }

    public final long getCaptureVolumeInterval() {
        return this.captureVolumeInterval;
    }

    public final float getChannelDrawerTouchPercentage() {
        return this.channelDrawerTouchPercentage;
    }

    public final int getChannelSuppressThreshold() {
        return this.channelSuppressThreshold;
    }

    @NotNull
    public final int[] getCreateChannelEntryTypes() {
        return this.createChannelEntryTypes;
    }

    public final float getDefalutDrawerTouchPercent() {
        return this.defalutDrawerTouchPercent;
    }

    @Nullable
    public final SceneAudioConfig getDefalutPluginAudioConfig() {
        return this.defalutPluginAudioConfig;
    }

    public final boolean getDefaultCreateFamilyNeedApproval() {
        return this.defaultCreateFamilyNeedApproval;
    }

    public final boolean getDelayInitPartyPage() {
        return this.delayInitPartyPage;
    }

    @NotNull
    public final Map<String, List<String>> getDisablePluginIdList() {
        return this.disablePluginIdList;
    }

    public final boolean getEnableAecQualityFirst() {
        return this.enableAecQualityFirst;
    }

    public final boolean getEnableAgc() {
        return this.enableAgc;
    }

    public final boolean getEnableCompatibleParams() {
        return this.enableCompatibleParams;
    }

    public final boolean getEnableLazyLoadCalculatorView() {
        return this.enableLazyLoadCalculatorView;
    }

    public final boolean getEnableLiveCoverGif() {
        return this.enableLiveCoverGif;
    }

    public final boolean getEnableLiveServerTime() {
        return this.enableLiveServerTime;
    }

    public final long getFinalPresenterDelayTime() {
        return this.finalPresenterDelayTime;
    }

    @NotNull
    public final List<LiveDataNationConfig> getLiveDataConfig() {
        return this.liveDataConfig;
    }

    @Nullable
    public final Integer getLiveTopBitmapConcat() {
        return this.liveTopBitmapConcat;
    }

    public final long getMinEntryChannelIntervalLimit() {
        return this.minEntryChannelIntervalLimit;
    }

    public final long getPartyHistoryRefreshInterval() {
        return this.partyHistoryRefreshInterval;
    }

    public final long getPlayVolumeInterval() {
        return this.playVolumeInterval;
    }

    @Nullable
    public final ArrayList<PluginAudioConfig> getPluginAudioConfigList() {
        return this.pluginAudioConfigList;
    }

    @NotNull
    public final ArrayList<PluginDrawerTouchPercent> getPluginDrawerTouchPercentList() {
        return this.pluginDrawerTouchPercentList;
    }

    public final int getShareNearbyTimes() {
        return this.shareNearbyTimes;
    }

    public final long getShowMatchGameTipsDelay() {
        return this.showMatchGameTipsDelay;
    }

    public final long getValidEntryChannelIntervalLimit() {
        return this.validEntryChannelIntervalLimit;
    }

    public final boolean isDrawerDataEntryH5Enable() {
        return this.isDrawerDataEntryH5Enable;
    }

    public final void setAutoLeave3dparty(boolean r1) {
        this.autoLeave3dparty = r1;
    }

    public final void setCaptureVolumeInterval(long r1) {
        this.captureVolumeInterval = r1;
    }

    public final void setChannelDrawerTouchPercentage(float r1) {
        this.channelDrawerTouchPercentage = r1;
    }

    public final void setChannelSuppressThreshold(int r1) {
        this.channelSuppressThreshold = r1;
    }

    public final void setDefalutDrawerTouchPercent(float r1) {
        this.defalutDrawerTouchPercent = r1;
    }

    public final void setDefalutPluginAudioConfig(@Nullable SceneAudioConfig r1) {
        this.defalutPluginAudioConfig = r1;
    }

    public final void setDefaultCreateFamilyNeedApproval(boolean r1) {
        this.defaultCreateFamilyNeedApproval = r1;
    }

    public final void setDelayInitPartyPage(boolean r1) {
        this.delayInitPartyPage = r1;
    }

    public final void setDisablePluginIdList(@NotNull Map<String, ? extends List<String>> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.disablePluginIdList = r2;
    }

    public final void setDrawerDataEntryH5Enable(boolean r1) {
        this.isDrawerDataEntryH5Enable = r1;
    }

    public final void setEnableAecQualityFirst(boolean r1) {
        this.enableAecQualityFirst = r1;
    }

    public final void setEnableAgc(boolean r1) {
        this.enableAgc = r1;
    }

    public final void setEnableCompatibleParams(boolean r1) {
        this.enableCompatibleParams = r1;
    }

    public final void setEnableLazyLoadCalculatorView(boolean r1) {
        this.enableLazyLoadCalculatorView = r1;
    }

    public final void setEnableLiveCoverGif(boolean r1) {
        this.enableLiveCoverGif = r1;
    }

    public final void setEnableLiveServerTime(boolean r1) {
        this.enableLiveServerTime = r1;
    }

    public final void setFinalPresenterDelayTime(long r1) {
        this.finalPresenterDelayTime = r1;
    }

    public final void setLiveDataConfig(@NotNull List<LiveDataNationConfig> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.liveDataConfig = r2;
    }

    public final void setLiveTopBitmapConcat(@Nullable Integer r1) {
        this.liveTopBitmapConcat = r1;
    }

    public final void setMinEntryChannelIntervalLimit(long r1) {
        this.minEntryChannelIntervalLimit = r1;
    }

    public final void setPartyHistoryRefreshInterval(long r1) {
        this.partyHistoryRefreshInterval = r1;
    }

    public final void setPlayVolumeInterval(long r1) {
        this.playVolumeInterval = r1;
    }

    public final void setPluginAudioConfigList(@Nullable ArrayList<PluginAudioConfig> r1) {
        this.pluginAudioConfigList = r1;
    }

    public final void setPluginDrawerTouchPercentList(@NotNull ArrayList<PluginDrawerTouchPercent> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pluginDrawerTouchPercentList = r2;
    }

    public final void setShareNearbyTimes(int r1) {
        this.shareNearbyTimes = r1;
    }

    public final void setShowMatchGameTipsDelay(long r1) {
        this.showMatchGameTipsDelay = r1;
    }

    public final void setValidEntryChannelIntervalLimit(long r1) {
        this.validEntryChannelIntervalLimit = r1;
    }
}
