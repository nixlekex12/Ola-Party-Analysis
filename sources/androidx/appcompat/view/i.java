package androidx.appcompat.view;

import android.view.ActionMode;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i {
    public static /* bridge */ /* synthetic */ ActionMode a(Window.Callback r0, ActionMode.Callback r1, int r2) {
        return r0.onWindowStartingActionMode(r1, r2);
    }
}
