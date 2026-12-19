package com.yy.hiyo.app.web.filter;

import com.yy.appbase.unifyconfig.config.SingleFilter;
import com.yy.appbase.unifyconfig.config.UrlFilter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class a extends UrlFilter {
    public a(@NotNull List<SingleFilter> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        setWhite(r2);
    }
}
