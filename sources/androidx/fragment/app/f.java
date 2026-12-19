package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.i0;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private final h<?> a;

    private f(h<?> r1) {
        this.a = r1;
    }

    @NonNull
    public static f b(@NonNull h<?> r2) {
        return new f((h) androidx.core.util.h.h(r2, "callbacks == null"));
    }

    public void a(@Nullable Fragment r3) {
        h<?> r0 = this.a;
        r0.f.attachController(r0, r0, r3);
    }

    public void c() {
        this.a.f.dispatchActivityCreated();
    }

    public void d(@NonNull Configuration r2) {
        this.a.f.dispatchConfigurationChanged(r2);
    }

    public boolean e(@NonNull MenuItem r2) {
        return this.a.f.dispatchContextItemSelected(r2);
    }

    public void f() {
        this.a.f.dispatchCreate();
    }

    public boolean g(@NonNull Menu r2, @NonNull MenuInflater r3) {
        return this.a.f.dispatchCreateOptionsMenu(r2, r3);
    }

    public void h() {
        this.a.f.dispatchDestroy();
    }

    public void i() {
        this.a.f.dispatchLowMemory();
    }

    public void j(boolean r2) {
        this.a.f.dispatchMultiWindowModeChanged(r2);
    }

    public boolean k(@NonNull MenuItem r2) {
        return this.a.f.dispatchOptionsItemSelected(r2);
    }

    public void l(@NonNull Menu r2) {
        this.a.f.dispatchOptionsMenuClosed(r2);
    }

    public void m() {
        this.a.f.dispatchPause();
    }

    public void n(boolean r2) {
        this.a.f.dispatchPictureInPictureModeChanged(r2);
    }

    public boolean o(@NonNull Menu r2) {
        return this.a.f.dispatchPrepareOptionsMenu(r2);
    }

    public void p() {
        this.a.f.dispatchResume();
    }

    public void q() {
        this.a.f.dispatchStart();
    }

    public void r() {
        this.a.f.dispatchStop();
    }

    public boolean s() {
        return this.a.f.execPendingActions(true);
    }

    @NonNull
    public FragmentManager t() {
        return this.a.f;
    }

    public void u() {
        this.a.f.noteStateNotSaved();
    }

    @Nullable
    public View v(@Nullable View r2, @NonNull String r3, @NonNull Context r4, @NonNull AttributeSet r5) {
        return this.a.f.getLayoutInflaterFactory().onCreateView(r2, r3, r4, r5);
    }

    public void w(@Nullable Parcelable r3) {
        h<?> r0 = this.a;
        if ((r0 instanceof i0) == false) goto L7;
        r0.f.restoreSaveState(r3);
        return;
    L7:
        throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
    }

    @Nullable
    public Parcelable x() {
        return this.a.f.saveAllState();
    }
}
