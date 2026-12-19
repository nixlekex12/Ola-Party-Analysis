package kotlin.random;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class XorWowRandom extends Random implements Serializable {

    @NotNull
    private static final a Companion = null;
    private static final long serialVersionUID = 0;
    private int addend;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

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

    public XorWowRandom(int r8, int r9) {
        this(r8, r9, 0, 0, ~r8, (r8 << 10) ^ (r9 >>> 4));
    }

    public XorWowRandom(int r1, int r2, int r3, int r4, int r5, int r6) {
        this.x = r1;
        this.y = r2;
        this.z = r3;
        this.w = r4;
        this.v = r5;
        this.addend = r6;
        int r7 = (((r1 | r2) | r3) | r4) | r5;
        int r8 = 0;
        if (r7 == 0) goto L5;
        boolean r9 = true;
    L6:
        if (r9 == false) goto L12;
    L8:
        if (r8 >= 64) goto L10;
        nextInt();
        r8 = r8 + 1;
        goto L8
    L10:
        return;
    L12:
        throw new IllegalArgumentException("Initial state must have at least one non-zero element.".toString());
    L5:
        r9 = false;
        goto L6
    }

    @Override // kotlin.random.Random
    public int nextBits(int r2) {
        return d.i(nextInt(), r2);
    }

    @Override // kotlin.random.Random
    public int nextInt() {
        int r0 = this.x;
        int r1 = r0 ^ (r0 >>> 2);
        this.x = this.y;
        this.y = this.z;
        this.z = this.w;
        int r2 = this.v;
        this.w = r2;
        int r3 = ((r1 ^ (r1 << 1)) ^ r2) ^ (r2 << 4);
        this.v = r3;
        int r4 = this.addend + 362437;
        this.addend = r4;
        return r3 + r4;
    }
}
