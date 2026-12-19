package com.tencent.tcr.sdk.plugin.debug;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class d extends TextView {
    public d(Context r2, @Nullable AttributeSet r3) {
        this(r2, null, 0);
    }

    public d(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        a();
    }

    public final void a() {
        setBackgroundColor(Color.parseColor("#3f000000"));
        setTextColor(Color.parseColor("#f1f1f1"));
        setTextSize(1, 10.0f);
    }
}
