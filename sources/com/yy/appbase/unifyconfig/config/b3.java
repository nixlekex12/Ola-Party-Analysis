package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 extends a {

    @NotNull
    private final List<String> a;

    public b3() {
        this.a = new CopyOnWriteArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DEFAULT_AVATAR_LIST;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a.clear();
        if (com.yy.base.utils.p1.E(r2) == true) goto L15;
        List r3 = com.yy.base.utils.json.a.i(r2, String.class);     // Catch: Exception -> L10
        if (r3 != null) goto L7;
        return;
    L7:
        if ((!r3.isEmpty()) == false) goto L17;
        this.a.addAll(r3);     // Catch: Exception -> L10
        return;
    L17:
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    }
}
