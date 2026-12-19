package com.linecorp.linesdk.auth.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class LineAuthenticationCallbackActivity extends Activity {
    public LineAuthenticationCallbackActivity() {
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        Intent r3 = new Intent(this, LineAuthenticationActivity.class);
        r3.setData(getIntent().getData());
        r3.setFlags(335544320);
        startActivity(r3);
        finish();
    }
}
