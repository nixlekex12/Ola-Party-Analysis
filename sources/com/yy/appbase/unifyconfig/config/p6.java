package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class p6 extends a {

    @Nullable
    private ConfigData a;

    public p6() {
    }

    @Nullable
    public final UrlFilter a(@Nullable String r7) {
        if (r7 == null) goto L19;
        ConfigData r1 = this.a;
        if (r1 == null) goto L19;
        Intrinsics.e(r1);
        if (r1.getList() == null) goto L19;
        ConfigData r2 = this.a;
        Intrinsics.e(r2);
        List<UrlFilter> r3 = r2.getList();
        Intrinsics.e(r3);
        Iterator<T> r4 = r3.iterator();
    L11:
        if (r4.hasNext() == false) goto L19;
        UrlFilter r5 = (UrlFilter) r4.next();
        if (r5.getOriginUrl() == null) goto L11;
        if (kotlin.text.h.P(r7, r5.getOriginUrl(), false, 2, null) == true) goto L18;
        if (Intrinsics.c("all", r5.getOriginUrl()) == false) goto L11;
    L18:
        return r5;
    L19:
        return null;
    }

    @Nullable
    public final List<String> b() {
        ConfigData r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getIgnoreOverrideBlack();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.WEB_INTENT_FILTER;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "configs");
        this.a = (ConfigData) com.yy.base.utils.json.a.j(r2, ConfigData.class);
    }
}
