package com.yy.hiyo.main.base;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends a {
    void ensureKvoModuleRegister();

    void onActivityResult(int r1, int r2, @Nullable Intent r3);

    void onMainActivityCreate(@NotNull FragmentActivity r1);

    void onMainActivityCreated();

    void onMainActivityDestroy();
}
