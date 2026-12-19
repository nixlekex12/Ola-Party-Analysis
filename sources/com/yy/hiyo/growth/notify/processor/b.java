package com.yy.hiyo.growth.notify.processor;

import android.content.Context;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.hiyo.growth.notify.dialog.d;
import com.yy.hiyo.im.base.o;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends a {
    private final int b;

    public b() {
        this.b = -1;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    public int a() {
        return this.b;
    }

    @Override // com.yy.hiyo.growth.notify.processor.c
    @Nullable
    public d.b b(@NotNull Context r1, @NotNull h5.d0 r2, @Nullable List<? extends o> r3) {
        Intrinsics.checkNotNullParameter(r1, "context");
        Intrinsics.checkNotNullParameter(r2, "item");
        return null;
    }

    @Override // com.yy.hiyo.growth.notify.processor.a
    public void e() {
    }
}
