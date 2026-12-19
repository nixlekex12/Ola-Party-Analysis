package com.yy.base.activity;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface c {
    void a(@NotNull Intent r1);

    void b();

    void c(@Nullable Bundle r1);

    void d(@NotNull Intent r1);

    boolean dispatchKeyEvent(@NotNull KeyEvent r1);

    void onActivityResult(int r1, int r2, @Nullable Intent r3);

    boolean onBackPressed();

    void onConfigurationChanged(@Nullable Configuration r1);

    void onDestroy();

    void onPause();

    void onRequestPermissionsResult(int r1, @NotNull String[] r2, @NotNull int[] r3);

    void onResume();

    void onSaveInstanceState(@Nullable Bundle r1);

    void onStart();

    void onStop();

    void onWindowFocusChanged(boolean r1);
}
