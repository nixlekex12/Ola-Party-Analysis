package com.bytedance.sdk.component.utils;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class icD {

    public interface pvs {
        void pvs();

        void pvs(Throwable r1);
    }

    public static Activity pvs(View r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Context r1 = r3.getContext();
        if ((r1 instanceof Activity) == true) goto L8;
        View r4 = r3.getRootView();
        if (r4 != null) goto L12;
        return null;
    L12:
        View r5 = r4.findViewById(R.id.content);
        if (r5 != null) goto L15;
        return null;
    L15:
        Context r6 = r5.getContext();
        if (r6 != null) goto L19;
        return null;
    L19:
        if ((r6 instanceof Activity) == false) goto L23;
        return (Activity) r6;
    L23:
        if ((r6 instanceof ContextWrapper) == false) goto L28;
        Context r7 = ((ContextWrapper) r6).getBaseContext();
        if ((r7 instanceof Activity) == false) goto L28;
        return (Activity) r7;
    L28:
        return null;
    L8:
        return (Activity) r1;
    }

    public static boolean pvs(Context r2, Intent r3, pvs r4) {
        if (r2 == null) goto L17;
        if (r3 == null) goto L17;
    L14:
        th = move-exception;
        if (r4 == null) goto L17;
        r4.pvs(th);
        goto L17
    L7:
        if ((r2 instanceof Activity) == true) goto L9;
        r3.addFlags(268435456);     // Catch: Throwable -> L14
    L9:
        r2.startActivity(r3);     // Catch: Throwable -> L14
        if (r4 == null) goto L20;
        r4.pvs();     // Catch: Throwable -> L14
        return true;
    L20:
        return true;
    L17:
        return false;
    }
}
