package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class t0 extends a {
    public t0() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.BEAUTY_FILTER;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r1) {
        this.mConfigContent = r1;
    }
}
