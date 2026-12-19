package com.yy.appbase.unifyconfig.config;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class PkPointLuckBagConfigInfo {

    @NotNull
    private final List<String> icons;

    /* JADX WARN: Multi-variable type inference failed */
    public PkPointLuckBagConfigInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public PkPointLuckBagConfigInfo(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "icons");
        this.icons = r2;
    }

    public /* synthetic */ PkPointLuckBagConfigInfo(List r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = kotlin.collections.r.m();
    L5:
        this(r1);
    }

    @NotNull
    public final List<String> getIcons() {
        return this.icons;
    }
}
