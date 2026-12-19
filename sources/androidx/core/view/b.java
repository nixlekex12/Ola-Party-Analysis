package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    private final Context a;
    private a b;
    private InterfaceC0050b c;

    @RestrictTo
    public interface a {
        void a(boolean r1);
    }

    /* JADX INFO: renamed from: androidx.core.view.b$b, reason: collision with other inner class name */
    public interface InterfaceC0050b {
        void onActionProviderVisibilityChanged(boolean r1);
    }

    public b(@NonNull Context r1) {
        this.a = r1;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    @NonNull
    public abstract View c();

    @NonNull
    public View d(@NonNull MenuItem r1) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public void f(@NonNull SubMenu r1) {
    }

    public boolean g() {
        return false;
    }

    @RestrictTo
    public void h() {
        this.c = null;
        this.b = null;
    }

    @RestrictTo
    public void i(@Nullable a r1) {
        this.b = r1;
    }

    public void j(@Nullable InterfaceC0050b r3) {
        if (this.c == null) goto L6;
        if (r3 == null) goto L6;
        Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
    L6:
        this.c = r3;
    }

    @RestrictTo
    public void k(boolean r2) {
        a r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }
}
