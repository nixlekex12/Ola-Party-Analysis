package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class g5 extends a {
    private int a;
    private int b;

    public g5() {
        this.a = -1;
        this.b = -1;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GROUP_VIDEO_MSG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: Exception -> L5
        this.a = r4.optInt("record_video_duration", -1);     // Catch: Exception -> L5
        this.b = r4.optInt("album_video_duration", -1);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("GroupOptCompatConfig", e);
        return;
    }
}
