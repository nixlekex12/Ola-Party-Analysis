package com.yy.appbase.unifyconfig;

import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    private final List<String> a;

    public d() {
        this.a = new ArrayList();
    }

    @NotNull
    public final List<String> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ENTER_ROOM_TIPS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a.clear();
        if (p1.E(r2) == true) goto L15;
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
