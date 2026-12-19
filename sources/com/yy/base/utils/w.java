package com.yy.base.utils;

import android.content.SharedPreferences;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface w extends SharedPreferences, SharedPreferences.Editor {
    @Nullable
    String getString(@Nullable String r1, @Nullable String r2);

    @Override // android.content.SharedPreferences.Editor
    @NotNull
    SharedPreferences.Editor putString(@Nullable String r1, @Nullable String r2);
}
