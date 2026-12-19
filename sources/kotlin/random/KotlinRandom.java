package kotlin.random;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class KotlinRandom extends java.util.Random {

    @NotNull
    private static final a Companion = null;
    private static final long serialVersionUID = 0;

    @NotNull
    private final Random impl;
    private boolean seedInitialized;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public KotlinRandom(@NotNull Random r2) {
        Intrinsics.checkNotNullParameter(r2, "impl");
        this.impl = r2;
    }

    @NotNull
    public final Random getImpl() {
        return this.impl;
    }

    @Override // java.util.Random
    protected int next(int r2) {
        return this.impl.nextBits(r2);
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return this.impl.nextBoolean();
    }

    @Override // java.util.Random
    public void nextBytes(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "bytes");
        this.impl.nextBytes(r2);
    }

    @Override // java.util.Random
    public double nextDouble() {
        return this.impl.nextDouble();
    }

    @Override // java.util.Random
    public float nextFloat() {
        return this.impl.nextFloat();
    }

    @Override // java.util.Random
    public int nextInt() {
        return this.impl.nextInt();
    }

    @Override // java.util.Random
    public int nextInt(int r2) {
        return this.impl.nextInt(r2);
    }

    @Override // java.util.Random
    public long nextLong() {
        return this.impl.nextLong();
    }

    @Override // java.util.Random
    public void setSeed(long r1) {
        if (this.seedInitialized == true) goto L7;
        this.seedInitialized = true;
        return;
    L7:
        throw new UnsupportedOperationException("Setting seed is not supported.");
    }
}
