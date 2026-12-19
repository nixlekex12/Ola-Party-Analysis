package com.applovin.impl;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class tn extends ne {
    private com.applovin.impl.sdk.k a;
    private String b;
    private String c;

    public tn() {
    }

    private void a() {
        Intent r0 = new Intent("android.intent.action.SEND");
        r0.setType("text/plain");
        r0.putExtra("android.intent.extra.TEXT", this.c);
        r0.putExtra("android.intent.extra.TITLE", this.b);
        r0.putExtra("android.intent.extra.SUBJECT", this.b);
        startActivity(Intent.createChooser(r0, null));
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        return this.a;
    }

    public void initialize(String r1, String r2, com.applovin.impl.sdk.k r3) {
        this.a = r3;
        this.b = r1;
        this.c = r2;
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.mediation_debugger_text_view_activity);
        setTitle(this.b);
        ((TextView) findViewById(R.id.textView)).setText(this.c);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu r3) {
        getMenuInflater().inflate(R.menu.mediation_debugger_activity_menu, r3);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem r3) {
        if (R.id.action_share != r3.getItemId()) goto L7;
        a();
        return true;
    L7:
        return super.onOptionsItemSelected(r3);
    }
}
