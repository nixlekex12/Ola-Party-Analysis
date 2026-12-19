package com.google.firebase.iid;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class Registrar$FIIDInternalAdapter$$Lambda$0 implements Continuation {
    static final Continuation $instance = null;

    static {
        $instance = new Registrar$FIIDInternalAdapter$$Lambda$0();
    }

    private Registrar$FIIDInternalAdapter$$Lambda$0() {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task r1) {
        return Registrar.FIIDInternalAdapter.lambda$getTokenTask$0$Registrar$FIIDInternalAdapter(r1);
    }
}
