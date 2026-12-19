package androidx.core.os;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.j0;

/* JADX INFO: loaded from: classes.dex */
public class q {

    @RequiresApi
    static class a {
        @DoNotInline
        static boolean a(Context r1) {
            return p.a((UserManager) j0.a(r1, UserManager.class));
        }
    }

    public static boolean a(@NonNull Context r2) {
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return true;
    L5:
        return a.a(r2);
    }
}
