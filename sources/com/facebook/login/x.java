package com.facebook.login;

import android.app.Activity;
import android.content.Intent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public interface x {
    @Nullable
    Activity getActivityContext();

    void startActivityForResult(@NotNull Intent r1, int r2);
}
