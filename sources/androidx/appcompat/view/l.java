package androidx.appcompat.view;

import android.view.SearchEvent;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ boolean a(Window.Callback r0, SearchEvent r1) {
        return r0.onSearchRequested(r1);
    }
}
