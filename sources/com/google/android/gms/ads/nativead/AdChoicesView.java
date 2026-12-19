package com.google.android.gms.ads.nativead;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class AdChoicesView extends RelativeLayout {
    public AdChoicesView(@NonNull Context r1) {
        super(r1);
    }

    public AdChoicesView(@NonNull Context r1, @NonNull AttributeSet r2) {
        super(r1, r2);
    }

    public AdChoicesView(@NonNull Context r1, @NonNull AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @TargetApi(21)
    public AdChoicesView(@NonNull Context r1, @NonNull AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
    }
}
