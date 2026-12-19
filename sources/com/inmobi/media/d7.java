package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class d7<E> extends jc<List<? extends E>> {

    @NotNull
    public final Class<E> b;

    public d7(@NotNull Constructor<List<E>> r2, @NotNull Class<E> r3) {
        Intrinsics.checkNotNullParameter(r2, "constructor");
        Intrinsics.checkNotNullParameter(r3, "valueClass");
        super(r2);
        this.b = r3;
    }

    @NotNull
    public final List<E> b() {
        return a().construct();
    }

    @NotNull
    public final Class<E> c() {
        return this.b;
    }
}
