package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class PurchaseHistoryRecord {
    private final String a;
    private final String b;

    @NonNull
    public String a() {
        return this.a;
    }

    @NonNull
    public String b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof PurchaseHistoryRecord) == true) goto L8;
        return false;
    L8:
        PurchaseHistoryRecord r6 = (PurchaseHistoryRecord) r5;
        if (TextUtils.equals(this.a, r6.a()) == true) goto L11;
    L13:
        return false;
    L11:
        if (TextUtils.equals(this.b, r6.b()) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NonNull
    public String toString() {
        return "PurchaseHistoryRecord. Json: ".concat(String.valueOf(this.a));
    }
}
