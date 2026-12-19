package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class n {

    @NonNull
    public final androidx.sqlite.db.k.c a;

    @NonNull
    public final Context b;

    @Nullable
    public final String c;

    @NonNull
    public final RoomDatabase.c d;

    @Nullable
    public final List<RoomDatabase.b> e;

    @NonNull
    public final List<Object> f;

    @NonNull
    public final List<androidx.room.migration.a> g;
    public final boolean h;
    public final RoomDatabase.JournalMode i;

    @NonNull
    public final Executor j;

    @NonNull
    public final Executor k;
    public final boolean l;

    @RestrictTo
    public final Intent m;
    public final boolean n;
    public final boolean o;
    private final Set<Integer> p;

    @Nullable
    public final String q;

    @Nullable
    public final File r;

    @Nullable
    public final Callable<InputStream> s;

    @SuppressLint({"LambdaLast"})
    @RestrictTo
    public n(@NonNull Context r4, @Nullable String r5, @NonNull androidx.sqlite.db.k.c r6, @NonNull RoomDatabase.c r7, @Nullable List<RoomDatabase.b> r8, boolean r9, @NonNull RoomDatabase.JournalMode r10, @NonNull Executor r11, @NonNull Executor r12, @Nullable Intent r13, boolean r14, boolean r15, @Nullable Set<Integer> r16, @Nullable String r17, @Nullable File r18, @Nullable Callable<InputStream> r19, @Nullable RoomDatabase.d r20, @Nullable List<Object> r21, @Nullable List<androidx.room.migration.a> r22) {
        this.a = r6;
        this.b = r4;
        this.c = r5;
        this.d = r7;
        this.e = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.m = r13;
        if (r13 == null) goto L5;
        boolean r1 = true;
    L6:
        this.l = r1;
        this.n = r14;
        this.o = r15;
        this.p = r16;
        this.q = r17;
        this.r = r18;
        this.s = r19;
        if (r21 != null) goto L9;
        List<Object> r2 = Collections.emptyList();
    L10:
        this.f = r2;
        if (r22 != null) goto L13;
        List<androidx.room.migration.a> r3 = Collections.emptyList();
    L14:
        this.g = r3;
        return;
    L13:
        r3 = r22;
        goto L14
    L9:
        r2 = r21;
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    public boolean a(int r3, int r4) {
        if (r3 <= r4) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L11;
        if (this.o == false) goto L11;
        return false;
    L11:
        if (this.n == false) goto L17;
        Set<Integer> r6 = this.p;
        if (r6 != null) goto L15;
        return true;
    L15:
        if (r6.contains(Integer.valueOf(r3)) == true) goto L17;
        return true;
    L17:
        return false;
    L5:
        r5 = false;
        goto L6
    }
}
