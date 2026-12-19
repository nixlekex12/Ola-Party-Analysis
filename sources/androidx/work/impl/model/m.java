package androidx.work.impl.model;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/* JADX INFO: loaded from: classes.dex */
@Entity
@RestrictTo
public class m {

    @NonNull
    @PrimaryKey
    @ColumnInfo
    public final String a;

    @NonNull
    @ColumnInfo
    public final androidx.work.d b;

    public m(@NonNull String r1, @NonNull androidx.work.d r2) {
        this.a = r1;
        this.b = r2;
    }
}
