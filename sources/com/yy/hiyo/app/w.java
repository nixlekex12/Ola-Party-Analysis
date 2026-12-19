package com.yy.hiyo.app;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes5.dex */
public interface w {
    void a(Intent r1);

    void b(FragmentActivity r1, Intent r2);

    void c();

    void onActivityResult(int r1, int r2, Intent r3);

    void onAppDestroy();

    boolean onBackPress();

    void onStop();
}
