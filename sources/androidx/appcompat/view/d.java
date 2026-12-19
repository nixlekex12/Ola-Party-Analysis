package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import androidx.annotation.StyleRes;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class d extends ContextWrapper {
    private int a;
    private Resources.Theme b;
    private LayoutInflater c;
    private Configuration d;
    private Resources e;

    public d() {
        super(null);
    }

    public d(Context r1, @StyleRes int r2) {
        super(r1);
        this.a = r2;
    }

    public d(Context r1, Resources.Theme r2) {
        super(r1);
        this.b = r2;
    }

    private Resources b() {
        if (this.e != null) goto L10;
        Configuration r0 = this.d;
        if (r0 != null) goto L8;
        Resources r1 = super.getResources();
    L7:
        this.e = r1;
        goto L10
    L8:
        r1 = createConfigurationContext(r0).getResources();
    L10:
        return this.e;
    }

    private void d() {
        if (this.b != null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L10;
        this.b = getResources().newTheme();
        Resources.Theme r1 = getBaseContext().getTheme();
        if (r1 == null) goto L10;
        this.b.setTo(r1);
    L10:
        e(this.b, this.a, r0);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void a(Configuration r2) {
        if (this.e != null) goto L11;
        if (this.d != null) goto L9;
        this.d = new Configuration(r2);
        return;
    L9:
        throw new IllegalStateException("Override configuration has already been set");
    L11:
        throw new IllegalStateException("getResources() or getAssets() has already been called");
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context r1) {
        super.attachBaseContext(r1);
    }

    public int c() {
        return this.a;
    }

    protected void e(Resources.Theme r1, int r2, boolean r3) {
        r1.applyStyle(r2, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String r2) {
        if ("layout_inflater".equals(r2) == false) goto L10;
        if (this.c != null) goto L8;
        this.c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
    L8:
        return this.c;
    L10:
        return getBaseContext().getSystemService(r2);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme r0 = this.b;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (this.a != 0) goto L8;
        this.a = R.style.Theme_AppCompat_Light;
    L8:
        d();
        return this.b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int r2) {
        if (this.a == r2) goto L6;
        this.a = r2;
        d();
        return;
    }
}
