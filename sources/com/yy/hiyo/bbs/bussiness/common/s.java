package com.yy.hiyo.bbs.bussiness.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends c0 {

    @NotNull
    private final List<com.yy.hiyo.bbs.base.bean.e0> a;
    private final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public s(@NotNull List<? extends com.yy.hiyo.bbs.base.bean.e0> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(null);
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<com.yy.hiyo.bbs.base.bean.e0> a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }
}
