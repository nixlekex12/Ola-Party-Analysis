package androidx.work.impl.constraints.controllers;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.trackers.i;
import androidx.work.impl.model.p;

/* JADX INFO: loaded from: classes.dex */
public class g extends c<androidx.work.impl.constraints.b> {
    public g(@NonNull Context r1, @NonNull androidx.work.impl.utils.taskexecutor.a r2) {
        super(i.c(r1, r2).d());
    }

    @Override // androidx.work.impl.constraints.controllers.c
    boolean b(@NonNull p r3) {
        if (r3.j.b() != NetworkType.UNMETERED) goto L5;
    L10:
        return true;
    L5:
        if (Build.VERSION.SDK_INT >= 30) goto L7;
    L9:
        return false;
    L7:
        if (r3.j.b() != NetworkType.TEMPORARILY_UNMETERED) goto L9;
        goto L9
    }

    @Override // androidx.work.impl.constraints.controllers.c
    /* bridge */ /* synthetic */ boolean c(@NonNull androidx.work.impl.constraints.b r1) {
        return i(r1);
    }

    boolean i(@NonNull androidx.work.impl.constraints.b r2) {
        if (r2.a() == true) goto L5;
    L8:
        return true;
    L5:
        if (r2.b() == true) goto L8;
        return false;
    }
}
