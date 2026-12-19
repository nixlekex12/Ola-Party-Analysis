package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: loaded from: classes.dex */
@Entity
@RestrictTo
public class g {

    @NonNull
    @PrimaryKey
    @ColumnInfo
    public final String a;

    @ColumnInfo
    public final int b;

    public g(@NonNull String r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof g) == true) goto L8;
        return false;
    L8:
        g r5 = (g) r4;
        if (this.b == r5.b) goto L12;
        return false;
    L12:
        return this.a.equals(r5.a);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }
}
