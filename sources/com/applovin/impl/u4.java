package com.applovin.impl;

import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class u4 extends Activity {
    private v4 a;
    private FrameLayout b;
    private ListView c;

    class a implements zb.a {
        final /* synthetic */ q a;
        final /* synthetic */ u4 b;

        /* JADX INFO: renamed from: com.applovin.impl.u4$a$a, reason: collision with other inner class name */
        class C0143a implements r.b {
            final /* synthetic */ hb a;
            final /* synthetic */ a b;

            C0143a(a r1, hb r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxCreativeDebuggerDisplayedAdActivity) r1);
            }

            public void a(MaxCreativeDebuggerDisplayedAdActivity r3) {
                r3.a((u6) u4.a(this.b.b).d().get(this.a.a()), u4.a(this.b.b).e());
            }
        }

        a(u4 r1, q r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.zb.a
        public void a(hb r3, yb r4) {
            if (r3.b() == v4.a.a.ordinal()) goto L5;
            return;
        L5:
            r.a(this.b, MaxCreativeDebuggerDisplayedAdActivity.class, this.a, new C0143a(this, r3));
        }
    }

    public u4() {
    }

    static /* synthetic */ v4 a(u4 r0) {
        return r0.a;
    }

    private void a(int r4) {
        TextView r0 = new TextView(this);
        r0.setGravity(17);
        r0.setTextSize(18.0f);
        r0.setText(r4);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, -1, 17);
        this.b.addView(r0, r5);
        this.b.bringChildToFront(r0);
    }

    public void a(v4 r2, q r3) {
        this.a = r2;
        r2.a(new a(this, r3));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r1) {
        super.onCreate(r1);
        setTitle("MAX Creative Debugger");
        setContentView(R.layout.mediation_debugger_list_view);
        this.b = (FrameLayout) findViewById(android.R.id.content);
        this.c = (ListView) findViewById(R.id.listView);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        v4 r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(null);
        this.a.g();
        return;
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        v4 r0 = this.a;
        if (r0 != null) goto L6;
        finish();
        return;
    L6:
        this.c.setAdapter(r0);
        v4 r1 = this.a;
        if (r1 != null) goto L9;
    L12:
        v4 r2 = this.a;
        if (r2 != null) goto L15;
        return;
    L15:
        if (r2.f() == false) goto L19;
        int r3 = R.string.applovin_creative_debugger_no_ads_text;
    L11:
        a(r3);
        return;
    L19:
        return;
    L9:
        if (r1.e().v().g() == true) goto L12;
        r3 = R.string.applovin_creative_debugger_disabled_text;
        goto L11
    }
}
