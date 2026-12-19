package androidx.core.content.pm;

import android.content.IntentSender;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t {
    public static /* bridge */ /* synthetic */ boolean a(ShortcutManager r0, ShortcutInfo r1, IntentSender r2) {
        return r0.requestPinShortcut(r1, r2);
    }
}
