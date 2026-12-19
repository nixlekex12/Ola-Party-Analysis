package com.yy.appbase.unifyconfig.config.opt.task;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class TaskOptConfigData {
    public boolean fileSwtich;
    public boolean idleExecuteSwitch;
    public boolean sharedPrefSwitch;
    public int sharedPrefWriteTime;

    public TaskOptConfigData() {
        this.idleExecuteSwitch = true;
        this.sharedPrefSwitch = true;
        this.sharedPrefWriteTime = 1000;
        this.fileSwtich = true;
    }
}
