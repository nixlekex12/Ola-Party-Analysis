package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;

/* JADX INFO: loaded from: classes5.dex */
public class pd extends a {
    private qd a;

    public pd() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.VOICE_ROOM_SHARE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        this.a = (qd) com.yy.base.utils.json.a.j(r2, qd.class);
    }
}
