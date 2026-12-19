package com.yy.appbase.permission.source;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    public interface a {
        void b(@NonNull String[] r1);
    }

    public b() {
    }

    public abstract Context a();

    public final boolean b(String r8) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return false;
    L5:
        PackageManager r0 = a().getPackageManager();
        Method r2 = r0.getClass().getMethod("shouldShowRequestPermissionRationale", new Class[]{String.class});     // Catch: Exception -> L11
        if (r2.isAccessible() == true) goto L9;
        r2.setAccessible(true);     // Catch: Exception -> L11
    L9:
        return ((Boolean) r2.invoke(r0, new Object[]{r8})).booleanValue();
    L11:
        return false;
    }

    public abstract void c(String[] r1, a r2);

    public abstract void d(Intent r1);
}
