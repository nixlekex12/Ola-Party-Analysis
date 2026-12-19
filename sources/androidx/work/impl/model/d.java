package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: loaded from: classes.dex */
@Entity
@RestrictTo
public class d {

    @NonNull
    @PrimaryKey
    @ColumnInfo
    public String a;

    @Nullable
    @ColumnInfo
    public Long b;

    public d(@NonNull String r1, long r2) {
        this.a = r1;
        this.b = Long.valueOf(r2);
    }

    public d(@NonNull String r3, boolean r4) {
        if (r4 == false) goto L4;
        long r0 = 1;
    L5:
        this(r3, r0);
        return;
    L4:
        r0 = 0;
        goto L5
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d) == true) goto L8;
        return false;
    L8:
        d r6 = (d) r5;
        if (this.a.equals(r6.a) == true) goto L11;
        return false;
    L11:
        Long r1 = this.b;
        Long r7 = r6.b;
        if (r1 != null) goto L18;
        if (r7 == null) goto L19;
        return false;
    L19:
        return true;
    L18:
        return r1.equals(r7);
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        Long r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }
}
