package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class DialogRedirectImpl extends DialogRedirect {
    private final Activity activity;
    private final Intent intent;
    private final int requestCode;

    DialogRedirectImpl(Intent r1, Activity r2, int r3) {
        this.intent = r1;
        this.activity = r2;
        this.requestCode = r3;
    }

    @Override // com.huawei.hms.common.internal.DialogRedirect
    public final void redirect() {
        Intent r0 = this.intent;
        if (r0 == null) goto L6;
        this.activity.startActivityForResult(r0, this.requestCode);
        return;
    }
}
