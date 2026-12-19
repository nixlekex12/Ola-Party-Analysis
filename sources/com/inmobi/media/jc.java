package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class jc<T> {

    @NotNull
    public Constructor<T> a;

    public jc(@NotNull Constructor<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "constructor");
        this.a = r2;
    }

    @NotNull
    public final Constructor<T> a() {
        return this.a;
    }

    public final void a(@NotNull Constructor<T> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
