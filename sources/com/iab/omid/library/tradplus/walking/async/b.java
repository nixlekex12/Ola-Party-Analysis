package com.iab.omid.library.tradplus.walking.async;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends AsyncTask<Object, Void, String> {
    private a a;
    protected final InterfaceC0550b b;

    public interface a {
        void a(b r1);
    }

    /* JADX INFO: renamed from: com.iab.omid.library.tradplus.walking.async.b$b, reason: collision with other inner class name */
    public interface InterfaceC0550b {
        JSONObject a();

        void a(JSONObject r1);
    }

    public b(InterfaceC0550b r1) {
        this.b = r1;
    }

    public void a(a r1) {
        this.a = r1;
    }

    protected void a(String r1) {
        a r2 = this.a;
        if (r2 == null) goto L6;
        r2.a(this);
        return;
    }

    public void a(ThreadPoolExecutor r2) {
        executeOnExecutor(r2, new Object[0]);
    }

    @Override // android.os.AsyncTask
    protected /* bridge */ /* synthetic */ void onPostExecute(String r1) {
        a(r1);
    }
}
