package com.applovin.sdk;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface AppLovinCmpService {

    public interface OnCompletedListener {
        void onCompleted(@Nullable AppLovinCmpError r1);
    }

    boolean hasSupportedCmp();

    void showCmpForExistingUser(@NonNull Activity r1, @NonNull OnCompletedListener r2);
}
