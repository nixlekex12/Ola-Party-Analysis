package com.yy.appbase.permission.checker;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.base.utils.b1;
import com.yy.base.utils.q1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class s implements j {
    public s() {
    }

    private boolean c(@NonNull Context r6, @NonNull List<String> r7) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return true;
    L5:
        Iterator<String> r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L22;
        String r0 = r8.next();
        if ("android.permission.WRITE_EXTERNAL_STORAGE".equals(r0) == false) goto L14;
        if (b1.c() == false) goto L14;
        return true;
    L14:
        if (r6.checkPermission(r0, Process.myPid(), Process.myUid()) == (-1)) goto L15;
        String r1 = androidx.core.app.i.a(r0);
        if (TextUtils.isEmpty(r1) == true) goto L18;
        if (androidx.core.app.j.a(q1.d(r6), r1, r6.getPackageName()) == 0) goto L7;
        return false;
    L18:
        return true;
    L15:
        return false;
    L22:
        return true;
    }

    @Override // com.yy.appbase.permission.checker.j
    public boolean a(@NonNull Context r1, @NonNull String... r2) {
        return b(r1, Arrays.asList(r2));
    }

    public boolean b(@NonNull Context r1, @NonNull List<String> r2) {
        return c(r1, r2);
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("StandardChecker", e);
        return false;
    }
}
