package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class n8 extends a {
    private String a;

    public n8() {
    }

    public String a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.OSS_MATCH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r1) {
        this.a = r1;
    }
}
