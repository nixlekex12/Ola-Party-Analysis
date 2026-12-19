package com.yy.hiyo.gamelist.home.adapter.item.listentogether;

import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @Nullable
    private final String a;

    @Nullable
    private final List<ListenTogetherItemData> b;

    public b(@Nullable String r1, @Nullable List<ListenTogetherItemData> r2) {
        this.a = r1;
        this.b = r2;
    }

    @Nullable
    public final List<ListenTogetherItemData> a() {
        return this.b;
    }

    public final boolean b() {
        List<ListenTogetherItemData> r0 = this.b;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isEmpty() == true) goto L9;
        return true;
    L9:
        return false;
    }
}
