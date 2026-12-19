package com.yy.hiyo.im.session.ui.window.chattab.channeltemplate;

import com.yy.hiyo.bbs.base.bean.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements e0 {

    @NotNull
    private final String a;

    public d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof d) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((d) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "PureTextItemData(text=" + this.a + ')';
    }
}
