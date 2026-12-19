package androidx.room.migration;

import androidx.annotation.NonNull;
import androidx.sqlite.db.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public final int a;
    public final int b;

    public b(int r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    public abstract void a(@NonNull j r1);
}
