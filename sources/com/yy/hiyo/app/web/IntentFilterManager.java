package com.yy.hiyo.app.web;

import com.yy.hiyo.app.web.filter.FilterSet;
import com.yy.webservice.webwindow.webview.IWebIntentFilter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class IntentFilterManager {

    @NotNull
    public static final IntentFilterManager a = null;

    @NotNull
    private static final kotlin.j b = null;

    static {
        a = new IntentFilterManager();
        b = kotlin.k.b(IntentFilterManager$filterSet$2.INSTANCE);
    }

    private IntentFilterManager() {
    }

    private final FilterSet a() {
        return (FilterSet) b.getValue();
    }

    @Nullable
    public final IWebIntentFilter b(@Nullable String r2) {
        return a().c(r2);
    }
}
