package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
public class PAGMediaView extends FrameLayout {
    protected Integer pvs;

    public PAGMediaView(@NonNull Context r1) {
        super(r1);
    }

    public PAGMediaView(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public PAGMediaView(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @RequiresApi
    public PAGMediaView(@NonNull Context r1, @Nullable AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
    }

    public void close() {
    }

    public void setMrcTrackerKey(Integer r1) {
        this.pvs = r1;
    }

    public void setVideoAdListener(PAGVideoAdListener r1) {
    }
}
