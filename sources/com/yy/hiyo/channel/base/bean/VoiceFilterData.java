package com.yy.hiyo.channel.base.bean;

import com.yy.appbase.unifyconfig.config.VoiceFilterConfig;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VoiceFilterData extends com.yy.base.event.kvo.e {

    @KvoFieldAnnotation(name = "currentChannelMode")
    public int currentChannelMode;

    @KvoFieldAnnotation(name = "currentVoiceFilterId")
    public int currentVoiceFilterId;

    @KvoFieldAnnotation(name = "isSupportVoiceFilter")
    public boolean isSupportVoiceFilter;

    @KvoFieldAnnotation(name = "voiceFilterInfoList")
    public List<VoiceFilterConfig.VoiceFilterConfigData.VoiceFilterConfigItem> voiceFilterInfoList;

    public VoiceFilterData() {
        this.voiceFilterInfoList = new ArrayList();
        this.currentVoiceFilterId = 0;
        this.isSupportVoiceFilter = false;
        this.currentChannelMode = -1;
    }
}
