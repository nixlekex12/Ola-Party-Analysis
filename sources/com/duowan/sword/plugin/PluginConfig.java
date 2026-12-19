package com.duowan.sword.plugin;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@KeepNotProguard
@Metadata
public class PluginConfig implements Serializable {
    private boolean enable;
    private boolean isDebug;

    public PluginConfig() {
    }

    public boolean getEnable() {
        return this.enable;
    }

    public boolean isDebug() {
        return this.isDebug;
    }

    public void setDebug(boolean r1) {
        this.isDebug = r1;
    }

    public void setEnable(boolean r1) {
        this.enable = r1;
    }
}
