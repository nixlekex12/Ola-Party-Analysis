package com.yy.weight.bubble;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
class m {
    public static float a(float r0, float r1, float r2) {
        return Math.min(Math.max(r1, r0), r2);
    }

    @Nullable
    public static Activity b(View r2) {
        if (r2 != null) goto L5;
        return null;
    L5:
        Context r3 = r2.getContext();
    L7:
        if ((r3 instanceof ContextWrapper) == false) goto L13;
        if ((r3 instanceof Activity) == true) goto L11;
        r3 = ((ContextWrapper) r3).getBaseContext();
        goto L7
    L11:
        return (Activity) r3;
    L13:
        return null;
    }
}
