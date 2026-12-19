package com.yy.hiyo.app.web.preload.config;

import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class PreloadConfig {
    public String md5;
    public List<ProjectConfigItem> projects;
    public int refreshTime;
    public int status;

    public PreloadConfig() {
        this.md5 = "";
    }
}
