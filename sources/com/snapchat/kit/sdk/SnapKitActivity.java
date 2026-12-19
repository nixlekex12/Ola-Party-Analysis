package com.snapchat.kit.sdk;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes4.dex */
public class SnapKitActivity extends Activity {

    @Inject
    d a;

    public SnapKitActivity() {
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r2) {
        super.onCreate(r2);
        Intent r3 = getIntent();
        if (r3 != null) goto L6;
        finish();
        return;
    L6:
        SnapKitComponent r0 = SnapKit.getComponent(this);
        if (r0 != null) goto L10;
        finish();
        return;
    L10:
        r0.inject(this);
        if (this.a.a(r3) == false) goto L13;
        this.a.a(r3.getData());
    L13:
        finish();
    }
}
