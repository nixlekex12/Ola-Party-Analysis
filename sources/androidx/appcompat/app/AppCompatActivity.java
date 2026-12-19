package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.o2;
import androidx.core.app.m1;
import androidx.core.app.q;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements c, m1.a {
    private AppCompatDelegate mDelegate;
    private Resources mResources;

    class a implements SavedStateRegistry.b {
        final /* synthetic */ AppCompatActivity a;

        a(AppCompatActivity r1) {
            this.a = r1;
        }

        @Override // androidx.savedstate.SavedStateRegistry.b
        @NonNull
        public Bundle a() {
            Bundle r0 = new Bundle();
            this.a.getDelegate().t(r0);
            return r0;
        }
    }

    class b implements androidx.activity.contextaware.b {
        final /* synthetic */ AppCompatActivity a;

        b(AppCompatActivity r1) {
            this.a = r1;
        }

        @Override // androidx.activity.contextaware.b
        public void a(@NonNull Context r3) {
            AppCompatDelegate r4 = this.a.getDelegate();
            r4.m();
            r4.p(this.a.getSavedStateRegistry().a("androidx:appcompat"));
        }
    }

    public AppCompatActivity() {
        initDelegate();
    }

    @ContentView
    public AppCompatActivity(@LayoutRes int r1) {
        super(r1);
        initDelegate();
    }

    private void initDelegate() {
        getSavedStateRegistry().d("androidx:appcompat", new a(this));
        addOnContextAvailableListener(new b(this));
    }

    private void initViewTreeOwners() {
        j0.a(getWindow().getDecorView(), this);
        k0.a(getWindow().getDecorView(), this);
        androidx.savedstate.c.a(getWindow().getDecorView(), this);
    }

    private boolean performMenuItemShortcut(KeyEvent r3) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        return false;
    L5:
        if (r3.isCtrlPressed() == false) goto L7;
        return false;
    L7:
        if (KeyEvent.metaStateHasNoModifiers(r3.getMetaState()) == false) goto L9;
        return false;
    L9:
        if (r3.getRepeatCount() == 0) goto L11;
        return false;
    L11:
        if (KeyEvent.isModifierKey(r3.getKeyCode()) == true) goto L25;
        Window r0 = getWindow();
        if (r0 != null) goto L15;
        return false;
    L15:
        if (r0.getDecorView() != null) goto L17;
        return false;
    L17:
        if (r0.getDecorView().dispatchKeyShortcutEvent(r3) == false) goto L28;
        return true;
    L28:
        return false;
    L25:
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View r2, ViewGroup.LayoutParams r3) {
        initViewTreeOwners();
        getDelegate().b(r2, r3);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context r2) {
        super.attachBaseContext(getDelegate().d(r2));
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar r0 = getSupportActionBar();
        if (getWindow().hasFeature(0) == false) goto L9;
        if (r0 != null) goto L6;
    L7:
        super.closeOptionsMenu();
        return;
    L6:
        if (r0.f() == false) goto L7;
        return;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent r4) {
        int r0 = r4.getKeyCode();
        ActionBar r1 = getSupportActionBar();
        if (r0 != 82) goto L10;
        if (r1 == null) goto L10;
        if (r1.q(r4) == false) goto L10;
        return true;
    L10:
        return super.dispatchKeyEvent(r4);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(@IdRes int r2) {
        return (T) getDelegate().g(r2);
    }

    @NonNull
    public AppCompatDelegate getDelegate() {
        if (this.mDelegate != null) goto L6;
        this.mDelegate = AppCompatDelegate.e(this, this);
    L6:
        return this.mDelegate;
    }

    @Nullable
    public androidx.appcompat.app.a getDrawerToggleDelegate() {
        return getDelegate().i();
    }

    @Override // android.app.Activity
    @NonNull
    public MenuInflater getMenuInflater() {
        return getDelegate().k();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.mResources == null) goto L5;
    L7:
        Resources r0 = this.mResources;
        if (r0 == null) goto L10;
        return r0;
    L10:
        return super.getResources();
    L5:
        if (o2.c() == false) goto L7;
        this.mResources = new o2(this, super.getResources());
        goto L7
    }

    @Nullable
    public ActionBar getSupportActionBar() {
        return getDelegate().l();
    }

    @Override // androidx.core.app.m1.a
    @Nullable
    public Intent getSupportParentActivityIntent() {
        return q.a(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().n();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration r3) {
        super.onConfigurationChanged(r3);
        if (this.mResources == null) goto L5;
        DisplayMetrics r0 = super.getResources().getDisplayMetrics();
        this.mResources.updateConfiguration(r3, r0);
    L5:
        getDelegate().o(r3);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(@NonNull m1 r1) {
        r1.b(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        getDelegate().q();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r2, KeyEvent r3) {
        if (performMenuItemShortcut(r3) == false) goto L7;
        return true;
    L7:
        return super.onKeyDown(r2, r3);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int r2, @NonNull MenuItem r3) {
        if (super.onMenuItemSelected(r2, r3) == false) goto L6;
        return true;
    L6:
        ActionBar r4 = getSupportActionBar();
        if (r3.getItemId() != 16908332) goto L13;
        if (r4 != null) goto L10;
        return false;
    L10:
        if ((r4.i() & 4) != 0) goto L12;
        return false;
    L12:
        return onSupportNavigateUp();
    L13:
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int r1, Menu r2) {
        return super.onMenuOpened(r1, r2);
    }

    protected void onNightModeChanged(int r1) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int r1, @NonNull Menu r2) {
        super.onPanelClosed(r1, r2);
    }

    @Override // android.app.Activity
    protected void onPostCreate(@Nullable Bundle r2) {
        super.onPostCreate(r2);
        getDelegate().r(r2);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        getDelegate().s();
    }

    public void onPrepareSupportNavigateUpTaskStack(@NonNull m1 r1) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        getDelegate().u();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        getDelegate().v();
    }

    @Override // androidx.appcompat.app.c
    @CallSuper
    public void onSupportActionModeFinished(@NonNull androidx.appcompat.view.b r1) {
    }

    @Override // androidx.appcompat.app.c
    @CallSuper
    public void onSupportActionModeStarted(@NonNull androidx.appcompat.view.b r1) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent r0 = getSupportParentActivityIntent();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (supportShouldUpRecreateTask(r0) == false) goto L10;
        m1 r1 = m1.d(this);
        onCreateSupportNavigateUpTaskStack(r1);
        onPrepareSupportNavigateUpTaskStack(r1);
        r1.e();
        androidx.core.app.b.b(this);     // Catch: IllegalStateException -> L9
        return true;
    L9:
        finish();
        return true;
    L10:
        supportNavigateUpTo(r0);
        return true;
    }

    @Override // android.app.Activity
    protected void onTitleChanged(CharSequence r1, int r2) {
        super.onTitleChanged(r1, r2);
        getDelegate().E(r1);
    }

    @Override // androidx.appcompat.app.c
    @Nullable
    public androidx.appcompat.view.b onWindowStartingSupportActionMode(@NonNull androidx.appcompat.view.b.a r1) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() {
        ActionBar r0 = getSupportActionBar();
        if (getWindow().hasFeature(0) == false) goto L9;
        if (r0 != null) goto L6;
    L7:
        super.openOptionsMenu();
        return;
    L6:
        if (r0.r() == false) goto L7;
        return;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(@LayoutRes int r2) {
        initViewTreeOwners();
        getDelegate().z(r2);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View r2) {
        initViewTreeOwners();
        getDelegate().A(r2);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View r2, ViewGroup.LayoutParams r3) {
        initViewTreeOwners();
        getDelegate().B(r2, r3);
    }

    public void setSupportActionBar(@Nullable Toolbar r2) {
        getDelegate().C(r2);
    }

    @Deprecated
    public void setSupportProgress(int r1) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean r1) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean r1) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean r1) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(@StyleRes int r2) {
        super.setTheme(r2);
        getDelegate().D(r2);
    }

    @Nullable
    public androidx.appcompat.view.b startSupportActionMode(@NonNull androidx.appcompat.view.b.a r2) {
        return getDelegate().F(r2);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().n();
    }

    public void supportNavigateUpTo(@NonNull Intent r1) {
        q.e(this, r1);
    }

    public boolean supportRequestWindowFeature(int r2) {
        return getDelegate().y(r2);
    }

    public boolean supportShouldUpRecreateTask(@NonNull Intent r1) {
        return q.f(this, r1);
    }
}
