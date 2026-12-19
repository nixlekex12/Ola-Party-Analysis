package com.applovin.impl;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.mediation.MaxDebuggerMultiAdActivity;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class ge extends ne {
    private he a;
    private ListView b;

    class a implements zb.a {
        final /* synthetic */ fe a;
        final /* synthetic */ ge b;

        /* JADX INFO: renamed from: com.applovin.impl.ge$a$a, reason: collision with other inner class name */
        class C0122a implements r.b {
            final /* synthetic */ a a;

            C0122a(a r1) {
                this.a = r1;
            }

            @Override // com.applovin.impl.r.b
            public /* bridge */ /* synthetic */ void a(Activity r1) {
                a((MaxDebuggerMultiAdActivity) r1);
            }

            public void a(MaxDebuggerMultiAdActivity r2) {
                r2.initialize(this.a.a);
            }
        }

        a(ge r1, fe r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.zb.a
        public void a(hb r4, yb r5) {
            if (r4.b() != he.a.f.ordinal()) goto L12;
            com.applovin.impl.sdk.k r0 = this.a.o();
            fe.b r1 = this.a.x();
            if (ge.a(this.b).a(r4) == false) goto L12;
            if (fe.b.i != r1) goto L10;
            r.a(this.b, MaxDebuggerMultiAdActivity.class, r0.e(), new C0122a(this));
            return;
        L10:
            if (fe.b.h != r1) goto L12;
            r0.n0().a();
        L12:
            zp.a(r5.c(), r5.b(), this.b);
        }
    }

    public ge() {
        this.communicatorTopics.add("adapter_initialization_status");
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    static /* synthetic */ he a(ge r0) {
        return r0.a;
    }

    @Override // com.applovin.impl.ne
    protected com.applovin.impl.sdk.k getSdk() {
        he r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.h().o();
    }

    public void initialize(fe r3) {
        setTitle(r3.g());
        he r0 = new he(r3, this);
        this.a = r0;
        r0.a(new a(this, r3));
    }

    @Override // com.applovin.impl.ne, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        setContentView(R.layout.mediation_debugger_list_view);
        ListView r3 = (ListView) findViewById(R.id.listView);
        this.b = r3;
        r3.setAdapter(this.a);
    }

    @Override // com.applovin.impl.ne, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage r3) {
        String r4 = r3.getMessageData().getString("adapter_class", "");
        if (this.a.h().b().equals(r4) == false) goto L6;
        this.a.k();
        this.a.c();
        return;
    }
}
