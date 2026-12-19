package kotlin.random.jdk8;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a extends kotlin.random.a {
    public a() {
    }

    @Override // kotlin.random.a
    @NotNull
    public Random getImpl() {
        ThreadLocalRandom r0 = ThreadLocalRandom.current();
        Intrinsics.checkNotNullExpressionValue(r0, "current()");
        return r0;
    }

    @Override // kotlin.random.Random
    public double nextDouble(double r2) {
        return ThreadLocalRandom.current().nextDouble(r2);
    }

    @Override // kotlin.random.Random
    public int nextInt(int r2, int r3) {
        return ThreadLocalRandom.current().nextInt(r2, r3);
    }

    @Override // kotlin.random.Random
    public long nextLong(long r2) {
        return ThreadLocalRandom.current().nextLong(r2);
    }

    @Override // kotlin.random.Random
    public long nextLong(long r2, long r4) {
        return ThreadLocalRandom.current().nextLong(r2, r4);
    }
}
