package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsg extends FrameLayout {
    private final com.google.android.gms.ads.internal.util.zzau zza;

    public zzdsg(Context r2, @NonNull View r3, @NonNull com.google.android.gms.ads.internal.util.zzau r4) {
        super(r2);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(r3);
        this.zza = r4;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent r2) {
        this.zza.zzm(r2);
        return false;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= getChildCount()) goto L11;
        KeyEvent.Callback r3 = getChildAt(r2);
        if (r3 == null) goto L10;
        if ((r3 instanceof zzchd) == false) goto L10;
        r0.add((zzchd) r3);
    L10:
        r2 = r2 + 1;
        goto L4
    L11:
        super.removeAllViews();
        int r4 = r0.size();
    L12:
        if (r1 >= r4) goto L14;
        ((zzchd) r0.get(r1)).destroy();
        r1 = r1 + 1;
        goto L12
    }
}
