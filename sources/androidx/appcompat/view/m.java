package androidx.appcompat.view;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class m implements Window.Callback {
    final Window.Callback a;

    public m(Window.Callback r2) {
        if (r2 == null) goto L7;
        this.a = r2;
        return;
    L7:
        throw new IllegalArgumentException("Window callback may not be null");
    }

    public final Window.Callback a() {
        return this.a;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent r2) {
        return this.a.dispatchGenericMotionEvent(r2);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent r2) {
        return this.a.dispatchKeyEvent(r2);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent r2) {
        return this.a.dispatchKeyShortcutEvent(r2);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent r2) {
        return this.a.dispatchPopulateAccessibilityEvent(r2);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent r2) {
        return this.a.dispatchTouchEvent(r2);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent r2) {
        return this.a.dispatchTrackballEvent(r2);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode r2) {
        this.a.onActionModeFinished(r2);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode r2) {
        this.a.onActionModeStarted(r2);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int r2, Menu r3) {
        return this.a.onCreatePanelMenu(r2, r3);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int r2) {
        return this.a.onCreatePanelView(r2);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int r2, MenuItem r3) {
        return this.a.onMenuItemSelected(r2, r3);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int r2, Menu r3) {
        return this.a.onMenuOpened(r2, r3);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int r2, Menu r3) {
        this.a.onPanelClosed(r2, r3);
    }

    @Override // android.view.Window.Callback
    @RequiresApi
    public void onPointerCaptureChanged(boolean r2) {
        k.a(this.a, r2);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int r2, View r3, Menu r4) {
        return this.a.onPreparePanel(r2, r3, r4);
    }

    @Override // android.view.Window.Callback
    @RequiresApi
    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> r2, Menu r3, int r4) {
        j.a(this.a, r2, r3, r4);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    @RequiresApi
    public boolean onSearchRequested(SearchEvent r2) {
        return l.a(this.a, r2);
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams r2) {
        this.a.onWindowAttributesChanged(r2);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean r2) {
        this.a.onWindowFocusChanged(r2);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback r2) {
        return this.a.onWindowStartingActionMode(r2);
    }

    @Override // android.view.Window.Callback
    @RequiresApi
    public ActionMode onWindowStartingActionMode(ActionMode.Callback r2, int r3) {
        return i.a(this.a, r2, r3);
    }
}
