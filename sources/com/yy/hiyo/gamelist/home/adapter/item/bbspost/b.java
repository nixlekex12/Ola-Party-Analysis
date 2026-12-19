package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @Nullable
    private final List<BbsPostItemData> a;

    public b(@Nullable List<BbsPostItemData> r1) {
        this.a = r1;
    }

    @Nullable
    public final List<BbsPostItemData> a() {
        return this.a;
    }

    public final boolean b() {
        List<BbsPostItemData> r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.isEmpty() == true) goto L9;
        return true;
    L9:
        return false;
    }
}
