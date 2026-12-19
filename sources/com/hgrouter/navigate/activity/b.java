package com.hgrouter.navigate.activity;

import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.hgrouter.navigate.core.h;

/* JADX INFO: loaded from: classes3.dex */
public class b extends a {

    @NonNull
    private final String b;

    public b(@NonNull String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        com.yy.base.a.i(new NullPointerException("className不应该为空"));
    L5:
        this.b = r3;
    }

    @Override // com.hgrouter.navigate.activity.a
    @NonNull
    protected Intent f(@NonNull h r3) {
        return new Intent().setClassName(r3.b(), this.b);
    }

    @Override // com.hgrouter.navigate.core.f
    public String toString() {
        return "ActivityHandler (" + this.b + ")";
    }
}
