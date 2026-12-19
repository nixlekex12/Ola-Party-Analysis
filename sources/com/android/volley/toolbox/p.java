package com.android.volley.toolbox;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.volley.RequestQueue;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class p {

    class a implements d.c {
        private File a;
        final /* synthetic */ Context b;

        a(Context r1) {
            this.b = r1;
        }

        @Override // com.android.volley.toolbox.d.c
        public File get() {
            if (this.a != null) goto L6;
            this.a = new File(this.b.getCacheDir(), "volley");
        L6:
            return this.a;
        }
    }

    @NonNull
    public static RequestQueue a(Context r1) {
        return c(r1, null);
    }

    @NonNull
    private static RequestQueue b(Context r2, com.android.volley.f r3) {
        RequestQueue r4 = new RequestQueue(new d(new a(r2.getApplicationContext())), r3);
        r4.g();
        return r4;
    }

    @NonNull
    public static RequestQueue c(Context r1, com.android.volley.toolbox.a r2) {
        if (r2 != null) goto L4;
        b r3 = new b(new h());
    L6:
        return b(r1, r3);
    L4:
        r3 = new b(r2);
        goto L6
    }
}
