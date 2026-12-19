package com.iab.omid.library.tradplus.walking.async;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class f extends a {
    public f(b.InterfaceC0550b r1, HashSet<String> r2, JSONObject r3, long r4) {
        super(r1, r2, r3, r4);
    }

    private void b(String r5) {
        com.iab.omid.library.tradplus.internal.c r0 = com.iab.omid.library.tradplus.internal.c.c();
        if (r0 == null) goto L10;
        Iterator<com.iab.omid.library.tradplus.adsession.a> r1 = r0.b().iterator();
    L6:
        if (r1.hasNext() == false) goto L16;
        com.iab.omid.library.tradplus.adsession.a r2 = r1.next();
        if (this.c.contains(r2.getAdSessionId()) == false) goto L6;
        r2.getAdSessionStatePublisher().b(r5, this.e);
        goto L6
    L16:
        return;
    }

    protected String a(Object... r2) {
        if (com.iab.omid.library.tradplus.utils.c.h(this.d, this.b.a()) == false) goto L6;
        return null;
    L6:
        this.b.a(this.d);
        return this.d.toString();
    }

    @Override // com.iab.omid.library.tradplus.walking.async.b
    protected void a(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        b(r2);
    L5:
        super.a(r2);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ String doInBackground(Object[] r1) {
        return a(r1);
    }

    @Override // com.iab.omid.library.tradplus.walking.async.b, android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(String r1) {
        a(r1);
    }
}
