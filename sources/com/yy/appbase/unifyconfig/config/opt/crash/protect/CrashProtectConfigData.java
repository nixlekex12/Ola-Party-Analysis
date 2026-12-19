package com.yy.appbase.unifyconfig.config.opt.crash.protect;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class CrashProtectConfigData {

    @SerializedName("game_items")
    public List<Object> gameItems;
    public int handleOOMTimes;
    public boolean includeNonUITHread;
    public List<CrashProtectItem> items;

    public CrashProtectConfigData() {
        this.handleOOMTimes = 1;
    }
}
