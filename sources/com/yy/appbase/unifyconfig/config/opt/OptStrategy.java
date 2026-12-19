package com.yy.appbase.unifyconfig.config.opt;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class OptStrategy {
    public int target;
    public int threshold;
    public int type;

    public OptStrategy() {
        this.type = -1;
        this.threshold = -1;
        this.target = -1;
    }
}
