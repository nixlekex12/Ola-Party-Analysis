package androidx.activity.result.contract;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a<Intent, ActivityResult> {
    public c() {
    }

    @Override // androidx.activity.result.contract.a
    @NonNull
    public /* bridge */ /* synthetic */ Intent a(@NonNull Context r1, @NonNull Intent r2) {
        return d(r1, r2);
    }

    @Override // androidx.activity.result.contract.a
    @NonNull
    public /* bridge */ /* synthetic */ ActivityResult c(int r1, @Nullable Intent r2) {
        return e(r1, r2);
    }

    @NonNull
    public Intent d(@NonNull Context r1, @NonNull Intent r2) {
        return r2;
    }

    @NonNull
    public ActivityResult e(int r2, @Nullable Intent r3) {
        return new ActivityResult(r2, r3);
    }
}
