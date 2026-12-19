package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.t;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface g<T, Z> {
    boolean a(@NonNull T r1, @NonNull f r2) throws IOException;

    @Nullable
    t<Z> b(@NonNull T r1, int r2, int r3, @NonNull f r4, @Nullable com.bumptech.glide.load.engine.g.b r5) throws IOException;
}
