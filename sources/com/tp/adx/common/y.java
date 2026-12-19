package com.tp.adx.common;

import android.view.View;
import com.tp.adx.sdk.util.Preconditions;
import com.tp.adx.sdk.util.Utils;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class y implements View.OnSystemUiVisibilityChangeListener {
    public final /* synthetic */ View a;

    public y(View r1) {
        this.a = r1;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int r2) {
        if ((r2 & 2) != 0) goto L6;
        View r3 = this.a;
        AtomicLong r0 = Utils.a;
        Preconditions.checkNotNull(r3);
        r3.setSystemUiVisibility(4870);
        return;
    }
}
