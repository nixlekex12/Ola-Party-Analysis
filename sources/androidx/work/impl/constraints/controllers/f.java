package androidx.work.impl.constraints.controllers;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.trackers.i;
import androidx.work.impl.model.p;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
public class f extends c<androidx.work.impl.constraints.b> {
    private static final String e = null;

    static {
        e = j.f("NetworkNotRoamingCtrlr");
    }

    public f(Context r1, androidx.work.impl.utils.taskexecutor.a r2) {
        super(i.c(r1, r2).d());
    }

    @Override // androidx.work.impl.constraints.controllers.c
    boolean b(@NonNull p r2) {
        if (r2.j.b() != NetworkType.NOT_ROAMING) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.work.impl.constraints.controllers.c
    /* bridge */ /* synthetic */ boolean c(@NonNull androidx.work.impl.constraints.b r1) {
        return i(r1);
    }

    boolean i(@NonNull androidx.work.impl.constraints.b r6) {
        if (Build.VERSION.SDK_INT >= 24) goto L7;
        j.c().a(e, "Not-roaming network constraint is not supported before API 24, only checking for connected state.", new Throwable[0]);
        return !r6.a();
    L7:
        if (r6.a() == true) goto L9;
        return true;
    L9:
        if (r6.c() == false) goto L14;
        return false;
    L14:
        return true;
    }
}
