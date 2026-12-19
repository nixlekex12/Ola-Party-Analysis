package com.yy.appbase.unifyconfig.config.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.j;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c<T> extends j<T> {

    @NotNull
    private final List<T> c;
    private final boolean d;
    private final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends T> r2, boolean r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(r2, r3);
        this.c = r2;
        this.d = r3;
        this.e = r4;
    }

    @Override // com.yy.appbase.common.j, com.yy.appbase.common.k
    @NotNull
    public List<T> a() {
        return this.c;
    }

    @Override // com.yy.appbase.common.j, com.yy.appbase.common.k
    public boolean b() {
        return this.d;
    }

    public final long c() {
        return this.e;
    }
}
