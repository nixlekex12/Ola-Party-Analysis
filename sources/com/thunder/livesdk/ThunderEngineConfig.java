package com.thunder.livesdk;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderEngineConfig {
    public String appId;
    public int areaType;
    public Context context;
    public ThunderEventHandler handler;
    public int loadVideo;
    public long sceneId;
    public int serverDomain;

    public ThunderEngineConfig() {
        this.appId = "";
        this.loadVideo = 1;
    }
}
