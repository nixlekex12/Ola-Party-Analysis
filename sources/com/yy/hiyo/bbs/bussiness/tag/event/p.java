package com.yy.hiyo.bbs.bussiness.tag.event;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends u {

    @NotNull
    private final BasePostInfo a;
    private final boolean b;

    @Nullable
    private final Integer c;

    public p(@NotNull BasePostInfo r2, boolean r3, @Nullable Integer r4) {
        Intrinsics.checkNotNullParameter(r2, "post");
        super(null);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ p(BasePostInfo r1, boolean r2, Integer r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = false;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = null;
    L8:
        this(r1, r2, r3);
    }

    @Nullable
    public final Integer a() {
        return this.c;
    }

    @NotNull
    public final BasePostInfo b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }
}
