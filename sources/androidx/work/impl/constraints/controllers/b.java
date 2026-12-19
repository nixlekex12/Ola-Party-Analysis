package androidx.work.impl.constraints.controllers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.constraints.trackers.i;
import androidx.work.impl.model.p;

/* JADX INFO: loaded from: classes.dex */
public class b extends c<Boolean> {
    public b(Context r1, androidx.work.impl.utils.taskexecutor.a r2) {
        super(i.c(r1, r2).b());
    }

    @Override // androidx.work.impl.constraints.controllers.c
    boolean b(@NonNull p r1) {
        return r1.j.f();
    }

    @Override // androidx.work.impl.constraints.controllers.c
    /* bridge */ /* synthetic */ boolean c(@NonNull Boolean r1) {
        return i(r1);
    }

    boolean i(@NonNull Boolean r1) {
        return !r1.booleanValue();
    }
}
