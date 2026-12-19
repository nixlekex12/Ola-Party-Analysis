package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Settings {

    @NotNull
    public static final Companion Companion = null;
    private int set;

    @NotNull
    private final int[] values;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public Settings() {
        this.values = new int[10];
    }

    public final void clear() {
        this.set = 0;
        j.p(this.values, 0, 0, 0, 6, null);
    }

    public final int get(int r2) {
        return this.values[r2];
    }

    public final boolean getEnablePush(boolean r3) {
        if ((this.set & 4) != 0) goto L5;
        return r3;
    L5:
        if (this.values[2] != 1) goto L7;
        return true;
    L7:
        return false;
    }

    public final int getHeaderTableSize() {
        if ((this.set & 2) != 0) goto L7;
        return -1;
    L7:
        return this.values[1];
    }

    public final int getInitialWindowSize() {
        if ((this.set & TJ.FLAG_FORCESSE3) != 0) goto L7;
        return 65535;
    L7:
        return this.values[7];
    }

    public final int getMaxConcurrentStreams() {
        if ((this.set & 16) != 0) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return this.values[4];
    }

    public final int getMaxFrameSize(int r2) {
        if ((this.set & 32) != 0) goto L5;
        return r2;
    L5:
        return this.values[5];
    }

    public final int getMaxHeaderListSize(int r2) {
        if ((this.set & 64) != 0) goto L5;
        return r2;
    L5:
        return this.values[6];
    }

    public final boolean isSet(int r3) {
        if (((1 << r3) & this.set) != 0) goto L7;
        return false;
    L7:
        return true;
    }

    public final void merge(@NotNull Settings r4) {
        Intrinsics.checkNotNullParameter(r4, "other");
        int r0 = 0;
    L4:
        if (r0 >= 10) goto L10;
        int r1 = r0 + 1;
        if (r4.isSet(r0) == false) goto L9;
        set(r0, r4.get(r0));
    L9:
        r0 = r1;
        goto L4
    }

    @NotNull
    public final Settings set(int r4, int r5) {
        if (r4 < 0) goto L7;
        int[] r0 = this.values;
        if (r4 >= r0.length) goto L7;
        this.set = (1 << r4) | this.set;
        r0[r4] = r5;
    L7:
        return this;
    }

    public final int size() {
        return Integer.bitCount(this.set);
    }
}
