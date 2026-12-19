package com.duowan.sword.plugin;

import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface c {

    @Metadata
    public interface a {
        void onFail(@Nullable String r1);

        void onSuccess(@Nullable String r1);
    }

    void a(@Nullable File r1, @NotNull a r2);
}
