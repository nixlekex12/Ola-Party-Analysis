package com.yy.hiyo.im.base;

import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final boolean a;

    @Nullable
    private final v0.h b;

    @NotNull
    private final List<BaseImMsg> c;

    public a(boolean r2, @Nullable v0.h r3, @NotNull List<BaseImMsg> r4) {
        Intrinsics.checkNotNullParameter(r4, "msgs");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final boolean a() {
        return this.a;
    }

    @NotNull
    public final List<BaseImMsg> b() {
        return this.c;
    }

    @Nullable
    public final v0.h c() {
        return this.b;
    }
}
