package com.duowan.sword.plugin.javaoom.monitor.tracker;

import com.duowan.sword.plugin.javaoom.JavaLeakConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class d {

    @Nullable
    private JavaLeakConfig a;

    public d() {
    }

    @NotNull
    protected final JavaLeakConfig a() {
        JavaLeakConfig r0 = this.a;
        Intrinsics.e(r0);
        return r0;
    }

    public void b(@NotNull JavaLeakConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "monitorConfig");
        this.a = r2;
    }

    @NotNull
    public abstract String c();

    public abstract boolean d();
}
