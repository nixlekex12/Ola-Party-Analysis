package com.yy.appbase.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class a<T> extends k<T> {

    @NotNull
    private final List<T> a;
    private final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends T> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(null);
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(List r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.appbase.common.k
    @NotNull
    public List<T> a() {
        return this.a;
    }

    @Override // com.yy.appbase.common.k
    public boolean b() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "AppendPageData(data=" + a() + ')';
    }
}
