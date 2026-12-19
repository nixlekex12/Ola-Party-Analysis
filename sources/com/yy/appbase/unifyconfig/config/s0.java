package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends a {

    @NotNull
    private volatile BeautifulVoiceConfigData a;

    public s0() {
        this.a = new BeautifulVoiceConfigData(false, null, null, null, 15, null);
    }

    @NotNull
    public final BeautifulVoiceConfigData a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.VOICE_ROOM_BEAUTIFUL_VOICE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        BeautifulVoiceConfigData r3 = (BeautifulVoiceConfigData) com.yy.base.utils.json.a.j(r2, BeautifulVoiceConfigData.class);
        if (r3 != null) goto L7;
        return;
    L7:
        this.a = r3;
    }
}
