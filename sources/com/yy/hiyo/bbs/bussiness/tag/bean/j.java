package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.e0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements e0 {

    @Nullable
    private List<String> a;

    public j(@Nullable List<String> r1) {
        this.a = r1;
    }

    @Nullable
    public final List<String> a() {
        return this.a;
    }

    public final void b(@Nullable List<String> r1) {
        this.a = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof j) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((j) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        List<String> r0 = this.a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChannelYouLikeEntrance(photoList=" + this.a + ')';
    }
}
