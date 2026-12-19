package com.yy.hiyo.game.base.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.config.a;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class WebPreloadConfig extends a {

    @NotNull
    private List<String> mKeyList;

    public WebPreloadConfig() {
        this.mKeyList = r.p(new String[]{"https://www.ihago.net/a/", "https://static.ihago.net/a/", "https://test.ihago.net/a/", "https://kf.ihago.net/a/", "https://pay.ihago.net/a/", "https://pay-test.ihago.net/a/", "http://www.ihago.net/a/", "http://static.ihago.net/a/", "http://test.ihago.net/a/", "http://kf.ihago.net/a/", "http://pay.ihago.net/a/", "http://pay-test.ihago.net/a/"});
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.WEB_PRELOAD_CONFIG;
    }

    @NotNull
    public final List<String> getPreloadConfig() {
        return this.mKeyList;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        List<String> r3 = com.yy.base.utils.json.a.i(r2, String.class);
        Intrinsics.checkNotNullExpressionValue(r3, "parseJsonList(configs, String::class.java)");
        this.mKeyList = r3;
        return;
    }
}
