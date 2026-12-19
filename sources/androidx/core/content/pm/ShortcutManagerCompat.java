package androidx.core.content.pm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.j0;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ShortcutManagerCompat {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShortcutMatchFlags {
    }

    class a extends BroadcastReceiver {
        final /* synthetic */ IntentSender a;

        a(IntentSender r1) {
            this.a = r1;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r7, Intent r8) {
            this.a.sendIntent(r7, 0, null, null, null);     // Catch: IntentSender.SendIntentException -> L4
            return;
        }
    }

    static {
    }

    public static boolean a(@NonNull Context r4) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return u.a((ShortcutManager) j0.a(r4, ShortcutManager.class));
    L7:
        if (ContextCompat.checkSelfPermission(r4, "com.android.launcher.permission.INSTALL_SHORTCUT") == 0) goto L9;
        return false;
    L9:
        Iterator<ResolveInfo> r5 = r4.getPackageManager().queryBroadcastReceivers(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"), 0).iterator();
    L11:
        if (r5.hasNext() == false) goto L18;
        String r1 = r5.next().activityInfo.permission;
        if (TextUtils.isEmpty(r1) == true) goto L16;
        if ("com.android.launcher.permission.INSTALL_SHORTCUT".equals(r1) == false) goto L11;
        return true;
    L16:
        return true;
    L18:
        return false;
    }

    public static boolean b(@NonNull Context r11, @NonNull ShortcutInfoCompat r12, @Nullable IntentSender r13) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 > 31) goto L8;
        if (r12.c(1) == false) goto L8;
        return false;
    L8:
        if (r0 < 26) goto L12;
        return t.a((ShortcutManager) j0.a(r11, ShortcutManager.class), r12.d(), r13);
    L12:
        if (a(r11) == true) goto L14;
        return false;
    L14:
        Intent r4 = r12.a(new Intent("com.android.launcher.action.INSTALL_SHORTCUT"));
        if (r13 != null) goto L18;
        r11.sendBroadcast(r4);
        return true;
    L18:
        r11.sendOrderedBroadcast(r4, null, new a(r13), null, -1, null, null);
        return true;
    }
}
