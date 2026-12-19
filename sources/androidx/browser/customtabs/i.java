package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class i implements ServiceConnection {

    @Nullable
    private Context mApplicationContext;

    class a extends d {
        final /* synthetic */ i d;

        a(i r1, android.support.customtabs.b r2, ComponentName r3, Context r4) {
            this.d = r1;
            super(r2, r3, r4);
        }
    }

    public i() {
    }

    @Nullable
    @RestrictTo
    Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(@NonNull ComponentName r1, @NonNull d r2);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName r3, @NonNull IBinder r4) {
        if (this.mApplicationContext == null) goto L7;
        onCustomTabsServiceConnected(r3, new a(this, android.support.customtabs.b.a.Z(r4), r3, this.mApplicationContext));
        return;
    L7:
        throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
    }

    @RestrictTo
    void setApplicationContext(@NonNull Context r1) {
        this.mApplicationContext = r1;
    }
}
