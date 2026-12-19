package androidx.multidex;

import android.app.Application;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class MultiDexApplication extends Application {
    public MultiDexApplication() {
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context r1) {
        super.attachBaseContext(r1);
        a.k(this);
    }
}
