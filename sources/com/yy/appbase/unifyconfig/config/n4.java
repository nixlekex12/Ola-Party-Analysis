package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class n4 extends a {

    @NotNull
    private List<GameLoadingNativeAdData> a;

    public n4() {
        this.a = kotlin.collections.r.m();
    }

    @Nullable
    public final GameLoadingNativeAdData a(boolean r4) {
        Iterator<T> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((GameLoadingNativeAdData) r1).getPk() != r4) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L13:
        return (GameLoadingNativeAdData) r1;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L13
    }

    @NotNull
    public final List<GameLoadingNativeAdData> b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_LOADING_NATIVE_AD;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        com.yy.base.logger.m.l("GameLoadingNativeAdConfig", "configs %s", new Object[]{r4});
        List<GameLoadingNativeAdData> r5 = com.yy.base.utils.json.a.i(r4, GameLoadingNativeAdData.class);
        if (r5 != null) goto L5;
        r5 = kotlin.collections.r.m();
    L5:
        this.a = r5;
    }
}
