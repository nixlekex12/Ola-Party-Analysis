package com.iab.omid.library.applovin.walking.async;

import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e extends a {
    public e(b.InterfaceC0539b r1, HashSet<String> r2, JSONObject r3, long r4) {
        super(r1, r2, r3, r4);
    }

    private void b(String r5) {
        com.iab.omid.library.applovin.internal.c r0 = com.iab.omid.library.applovin.internal.c.c();
        if (r0 == null) goto L10;
        Iterator<com.iab.omid.library.applovin.adsession.a> r1 = r0.b().iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        com.iab.omid.library.applovin.adsession.a r2 = r1.next();
        if (this.c.contains(r2.getAdSessionId()) == false) goto L6;
        r2.getAdSessionStatePublisher().a(r5, this.e);
        goto L6
    L16:
        return;
    }

    protected String a(Object... r1) {
        return this.d.toString();
    }

    @Override // com.iab.omid.library.applovin.walking.async.b
    protected void a(String r1) {
        b(r1);
        super.a(r1);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ String doInBackground(Object[] r1) {
        return a(r1);
    }

    @Override // com.iab.omid.library.applovin.walking.async.b, android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(String r1) {
        a(r1);
    }
}
