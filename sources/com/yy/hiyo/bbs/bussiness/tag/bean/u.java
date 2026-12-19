package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class u<T> {

    @NotNull
    private final List<T> a;

    @NotNull
    private final v b;

    @NotNull
    private final String c;

    /* JADX WARN: Multi-variable type inference failed */
    public u(@NotNull List<? extends T> r2, @NotNull v r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "pagingInfo");
        Intrinsics.checkNotNullParameter(r4, "token");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ u(List r1, v r2, String r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "";
    L5:
        this(r1, r2, r3);
    }

    @NotNull
    public final List<T> a() {
        return this.a;
    }

    @NotNull
    public final v b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "PageData(data=" + this.a + ", pagingInfo=" + this.b + ')';
    }
}
