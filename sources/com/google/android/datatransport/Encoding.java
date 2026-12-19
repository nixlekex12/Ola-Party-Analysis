package com.google.android.datatransport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class Encoding {
    private final String name;

    private Encoding(@NonNull String r2) {
        if (r2 == null) goto L7;
        this.name = r2;
        return;
    L7:
        throw new NullPointerException("name is null");
    }

    public static Encoding of(@NonNull String r1) {
        return new Encoding(r1);
    }

    public boolean equals(@Nullable Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof Encoding) == true) goto L10;
        return false;
    L10:
        return this.name.equals(((Encoding) r2).name);
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.name + "\"}";
    }
}
