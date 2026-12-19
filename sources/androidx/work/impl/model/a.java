package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;

/* JADX INFO: loaded from: classes.dex */
@Entity
@RestrictTo
public class a {

    @NonNull
    @ColumnInfo
    public final String a;

    @NonNull
    @ColumnInfo
    public final String b;

    public a(@NonNull String r1, @NonNull String r2) {
        this.a = r1;
        this.b = r2;
    }
}
