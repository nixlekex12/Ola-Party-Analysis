package com.yy.hiyo.camera.album.subscaleview;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
class e extends GestureDetector.SimpleOnGestureListener {
    e() {
    }

    protected boolean a(@Nullable MotionEvent r1, @Nullable MotionEvent r2, float r3, float r4) {
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(@NonNull MotionEvent r1, @NonNull MotionEvent r2, float r3, float r4) {
        return a(r1, r2, r3, r4);
    }
}
