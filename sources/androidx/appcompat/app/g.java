package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.s;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class g extends Dialog implements c {
    private AppCompatDelegate mDelegate;
    private final s.a mKeyDispatcher;

    class a implements s.a {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // androidx.core.view.s.a
        public boolean superDispatchKeyEvent(KeyEvent r2) {
            return this.a.superDispatchKeyEvent(r2);
        }
    }

    public g(Context r2) {
        this(r2, 0);
    }

    public g(Context r2, int r3) {
        super(r2, getThemeResId(r2, r3));
        this.mKeyDispatcher = new a(this);
        AppCompatDelegate r0 = getDelegate();
        r0.D(getThemeResId(r2, r3));
        r0.p(null);
    }

    protected g(Context r1, boolean r2, DialogInterface.OnCancelListener r3) {
        super(r1, r2, r3);
        this.mKeyDispatcher = new a(this);
    }

    private static int getThemeResId(Context r2, int r3) {
        if (r3 != 0) goto L5;
        TypedValue r4 = new TypedValue();
        r2.getTheme().resolveAttribute(R.attr.dialogTheme, r4, true);
        return r4.resourceId;
    L5:
        return r3;
    }

    @Override // android.app.Dialog
    public void addContentView(View r2, ViewGroup.LayoutParams r3) {
        getDelegate().b(r2, r3);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().q();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent r3) {
        View r0 = getWindow().getDecorView();
        return s.e(this.mKeyDispatcher, r0, this, r3);
    }

    @Override // android.app.Dialog
    @Nullable
    public <T extends View> T findViewById(@IdRes int r2) {
        return (T) getDelegate().g(r2);
    }

    public AppCompatDelegate getDelegate() {
        if (this.mDelegate != null) goto L6;
        this.mDelegate = AppCompatDelegate.f(this, this);
    L6:
        return this.mDelegate;
    }

    public ActionBar getSupportActionBar() {
        return getDelegate().l();
    }

    @Override // android.app.Dialog
    @RestrictTo
    public void invalidateOptionsMenu() {
        getDelegate().n();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle r2) {
        getDelegate().m();
        super.onCreate(r2);
        getDelegate().p(r2);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        getDelegate().v();
    }

    @Override // androidx.appcompat.app.c
    public void onSupportActionModeFinished(androidx.appcompat.view.b r1) {
    }

    @Override // androidx.appcompat.app.c
    public void onSupportActionModeStarted(androidx.appcompat.view.b r1) {
    }

    @Override // androidx.appcompat.app.c
    @Nullable
    public androidx.appcompat.view.b onWindowStartingSupportActionMode(androidx.appcompat.view.b.a r1) {
        return null;
    }

    @Override // android.app.Dialog
    public void setContentView(@LayoutRes int r2) {
        getDelegate().z(r2);
    }

    @Override // android.app.Dialog
    public void setContentView(View r2) {
        getDelegate().A(r2);
    }

    @Override // android.app.Dialog
    public void setContentView(View r2, ViewGroup.LayoutParams r3) {
        getDelegate().B(r2, r3);
    }

    @Override // android.app.Dialog
    public void setTitle(int r3) {
        super.setTitle(r3);
        getDelegate().E(getContext().getString(r3));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence r2) {
        super.setTitle(r2);
        getDelegate().E(r2);
    }

    boolean superDispatchKeyEvent(KeyEvent r1) {
        return super.dispatchKeyEvent(r1);
    }

    public boolean supportRequestWindowFeature(int r2) {
        return getDelegate().y(r2);
    }
}
