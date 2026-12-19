package androidx.work.impl.constraints.controllers;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.trackers.i;
import androidx.work.impl.model.p;

/* JADX INFO: loaded from: classes.dex */
public class d extends c<androidx.work.impl.constraints.b> {
    public d(Context r1, androidx.work.impl.utils.taskexecutor.a r2) {
        super(i.c(r1, r2).d());
    }

    @Override // androidx.work.impl.constraints.controllers.c
    boolean b(@NonNull p r2) {
        if (r2.j.b() != NetworkType.CONNECTED) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.work.impl.constraints.controllers.c
    /* bridge */ /* synthetic */ boolean c(@NonNull androidx.work.impl.constraints.b r1) {
        return i(r1);
    }

    boolean i(@NonNull androidx.work.impl.constraints.b r4) {
        if (Build.VERSION.SDK_INT < 26) goto L12;
        if (r4.a() == true) goto L7;
        return true;
    L7:
        if (r4.d() == false) goto L14;
        return false;
    L14:
        return true;
    L12:
        return !r4.a();
    }
}
