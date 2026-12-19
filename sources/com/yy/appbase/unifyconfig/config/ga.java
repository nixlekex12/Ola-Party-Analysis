package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.download.pause.DownloadPauseConfig;
import com.yy.base.download.pause.DownloadPauseManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ga extends a {

    @NotNull
    private final String a;

    @NotNull
    private List<DownloadPauseConfig> b;

    public ga() {
        this.a = "PreResourceDownload";
        this.b = kotlin.collections.r.m();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.RES_PRE_DOWNLOAD_PAUSE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 == null) goto L15;
        List<DownloadPauseConfig> r5 = com.yy.base.utils.json.a.i(r4, DownloadPauseConfig.class);     // Catch: Exception -> L9
        if (r5 != null) goto L6;
        r5 = kotlin.collections.r.m();     // Catch: Exception -> L9
    L7:
        this.b = r5;     // Catch: Exception -> L9
    L11:
        DownloadPauseManager.a.j(this.b);
        return;
    L6:
        Intrinsics.checkNotNullExpressionValue(r5, "JsonParser.parseJsonList…lass.java) ?: emptyList()");     // Catch: Exception -> L9
    L9:
        e = move-exception;
        com.yy.base.logger.m.c(this.a, "parseConfig error", e, new Object[0]);
        goto L11
    }
}
