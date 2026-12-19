package androidx.work.impl.constraints.controllers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.constraints.trackers.i;
import androidx.work.impl.model.p;

/* JADX INFO: loaded from: classes.dex */
public class h extends c<Boolean> {
    public h(@NonNull Context r1, @NonNull androidx.work.impl.utils.taskexecutor.a r2) {
        super(i.c(r1, r2).e());
    }

    @Override // androidx.work.impl.constraints.controllers.c
    boolean b(@NonNull p r1) {
        return r1.j.i();
    }

    @Override // androidx.work.impl.constraints.controllers.c
    /* bridge */ /* synthetic */ boolean c(@NonNull Boolean r1) {
        return i(r1);
    }

    boolean i(@NonNull Boolean r1) {
        return !r1.booleanValue();
    }
}
