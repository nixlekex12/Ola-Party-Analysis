package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
class r {
    int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f70a;

    public r() {
        this.f70a = "";
    }

    public boolean equals(Object r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if ((r2 instanceof r) == false) goto L13;
        r r3 = (r) r2;
        if (TextUtils.isEmpty(r3.f70a) == false) goto L8;
        return false;
    L8:
        if (r3.f70a.equals(this.f70a) == false) goto L15;
        return true;
    L15:
        return false;
    L13:
        return false;
    }
}
