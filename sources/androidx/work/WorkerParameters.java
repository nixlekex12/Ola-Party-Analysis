package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    @NonNull
    private UUID a;

    @NonNull
    private d b;

    @NonNull
    private Set<String> c;

    @NonNull
    private a d;
    private int e;

    @NonNull
    private Executor f;

    @NonNull
    private androidx.work.impl.utils.taskexecutor.a g;

    @NonNull
    private s h;

    @NonNull
    private m i;

    @NonNull
    private f j;

    @RestrictTo
    public static class a {

        @NonNull
        public List<String> a;

        @NonNull
        public List<Uri> b;

        @RequiresApi
        public Network c;

        public a() {
            this.a = Collections.emptyList();
            this.b = Collections.emptyList();
        }
    }

    @RestrictTo
    public WorkerParameters(@NonNull UUID r1, @NonNull d r2, @NonNull Collection<String> r3, @NonNull a r4, @IntRange int r5, @NonNull Executor r6, @NonNull androidx.work.impl.utils.taskexecutor.a r7, @NonNull s r8, @NonNull m r9, @NonNull f r10) {
        this.a = r1;
        this.b = r2;
        this.c = new HashSet(r3);
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r9;
        this.j = r10;
    }

    @NonNull
    @RestrictTo
    public Executor a() {
        return this.f;
    }

    @NonNull
    @RestrictTo
    public f b() {
        return this.j;
    }

    @NonNull
    public UUID c() {
        return this.a;
    }

    @NonNull
    public d d() {
        return this.b;
    }

    @Nullable
    @RequiresApi
    public Network e() {
        return this.d.c;
    }

    @NonNull
    @RestrictTo
    public m f() {
        return this.i;
    }

    @IntRange
    public int g() {
        return this.e;
    }

    @NonNull
    public Set<String> h() {
        return this.c;
    }

    @NonNull
    @RestrictTo
    public androidx.work.impl.utils.taskexecutor.a i() {
        return this.g;
    }

    @NonNull
    @RequiresApi
    public List<String> j() {
        return this.d.a;
    }

    @NonNull
    @RequiresApi
    public List<Uri> k() {
        return this.d.b;
    }

    @NonNull
    @RestrictTo
    public s l() {
        return this.h;
    }
}
