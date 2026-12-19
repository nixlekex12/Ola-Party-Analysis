package com.applovin.impl;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class s6 extends Activity {
    private u6 a;
    private com.applovin.impl.sdk.k b;
    private TextView c;
    private Button d;

    public s6() {
    }

    private /* synthetic */ void a(View r3) {
        this.b.v().a(this.a, this, true);
    }

    public static /* synthetic */ void a(s6 r0, View r1) {
        r0.a(r1);
    }

    private boolean a() {
        if (this.a != null) goto L5;
    L7:
        return false;
    L5:
        if (this.b == null) goto L7;
        return true;
    }

    private void b() {
        lc r0 = new lc();
        r0.a(this.b.v().a(this.a));
        String r1 = this.b.v().b(this.a.a());
        if (r1 == null) goto L5;
        r0.a("\nBid Response Preview:\n");
        r0.a(r1);
    L5:
        TextView r2 = (TextView) findViewById(R.id.email_report_tv);
        this.c = r2;
        r2.setText(r0.toString());
        this.c.setTextColor(-16777216);
    }

    public void a(u6 r1, com.applovin.impl.sdk.k r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        if (a() == true) goto L6;
        finish();
        return;
    L6:
        setTitle(this.a.c() + " - " + this.a.d());
        setContentView(R.layout.creative_debugger_displayed_ad_detail_activity);
        b();
        Button r3 = (Button) findViewById(R.id.report_ad_button);
        this.d = r3;
        r3.setOnClickListener(new p60(this));
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu r3) {
        getMenuInflater().inflate(R.menu.creative_debugger_displayed_ad_activity_menu, r3);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem r4) {
        if (a() == true) goto L7;
        finish();
        return false;
    L7:
        if (R.id.action_share != r4.getItemId()) goto L11;
        this.b.v().a(this.a, this, false);
        return true;
    L11:
        return super.onOptionsItemSelected(r4);
    }
}
