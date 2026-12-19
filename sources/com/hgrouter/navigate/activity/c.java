package com.hgrouter.navigate.activity;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.hgrouter.navigate.core.h;

/* JADX INFO: loaded from: classes3.dex */
public class c extends a {

    @NonNull
    protected final Class<? extends Activity> b;

    public c(@NonNull Class<? extends Activity> r1) {
        this.b = r1;
    }

    @Override // com.hgrouter.navigate.activity.a
    @NonNull
    protected Intent f(@NonNull h r3) {
        return new Intent(r3.b(), this.b);
    }

    @Override // com.hgrouter.navigate.core.f
    public String toString() {
        return "ActivityHandler (" + this.b.getSimpleName() + ")";
    }
}
