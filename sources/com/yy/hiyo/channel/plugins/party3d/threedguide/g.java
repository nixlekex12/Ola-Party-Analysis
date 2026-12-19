package com.yy.hiyo.channel.plugins.party3d.threedguide;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.yy.base.utils.w0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends ViewOutlineProvider {
    public g() {
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(@Nullable View r7, @Nullable Outline r8) {
        if (r7 == null) goto L6;
        if (r8 == null) goto L7;
        r8.setRoundRect(0, 0, w0.d(250.0f), w0.d(400.0f), w0.d(10.0f));
        return;
    L7:
        return;
    }
}
