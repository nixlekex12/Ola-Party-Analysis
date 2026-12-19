package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.cache.a$a, reason: collision with other inner class name */
    public interface InterfaceC0158a {
        @Nullable
        a build();
    }

    public interface b {
        boolean a(@NonNull File r1);
    }

    void a(com.bumptech.glide.load.c r1, b r2);

    @Nullable
    File b(com.bumptech.glide.load.c r1);

    void clear();
}
