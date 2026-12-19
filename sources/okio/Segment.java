package okio;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Segment {

    @NotNull
    public static final Companion Companion = null;
    public static final int SHARE_MINIMUM = 1024;
    public static final int SIZE = 8192;

    @JvmField
    @NotNull
    public final byte[] data;

    @JvmField
    public int limit;

    @JvmField
    @Nullable
    public Segment next;

    @JvmField
    public boolean owner;

    @JvmField
    public int pos;

    @JvmField
    @Nullable
    public Segment prev;

    @JvmField
    public boolean shared;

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

    public Segment() {
        this.data = new byte[SIZE];
        this.owner = true;
    }

    public Segment(@NotNull byte[] r2, int r3, int r4, boolean r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.data = r2;
        this.pos = r3;
        this.limit = r4;
        this.shared = r5;
        this.owner = r6;
    }

    public final void compact() {
        Segment r0 = this.prev;
        int r1 = 0;
        if (r0 == this) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L20;
        Intrinsics.e(r0);
        if (r0.owner == true) goto L10;
        return;
    L10:
        int r3 = this.limit - this.pos;
        Segment r4 = this.prev;
        Intrinsics.e(r4);
        int r5 = 8192 - r4.limit;
        Segment r6 = this.prev;
        Intrinsics.e(r6);
        if (r6.shared == true) goto L15;
        Segment r7 = this.prev;
        Intrinsics.e(r7);
        r1 = r7.pos;
    L15:
        if (r3 <= (r5 + r1)) goto L17;
        return;
    L17:
        Segment r8 = this.prev;
        Intrinsics.e(r8);
        writeTo(r8, r3);
        pop();
        SegmentPool.recycle(this);
        return;
    L20:
        throw new IllegalStateException("cannot compact".toString());
    L5:
        r2 = false;
        goto L6
    }

    @Nullable
    public final Segment pop() {
        Segment r0 = this.next;
        if (r0 != this) goto L6;
        r0 = null;
    L6:
        Segment r2 = this.prev;
        Intrinsics.e(r2);
        r2.next = this.next;
        Segment r3 = this.next;
        Intrinsics.e(r3);
        r3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return r0;
    }

    @NotNull
    public final Segment push(@NotNull Segment r2) {
        Intrinsics.checkNotNullParameter(r2, "segment");
        r2.prev = this;
        r2.next = this.next;
        Segment r0 = this.next;
        Intrinsics.e(r0);
        r0.prev = r2;
        this.next = r2;
        return r2;
    }

    @NotNull
    public final Segment sharedCopy() {
        this.shared = true;
        return new Segment(this.data, this.pos, this.limit, true, false);
    }

    @NotNull
    public final Segment split(int r9) {
        if (r9 > 0) goto L4;
    L6:
        boolean r0 = false;
    L7:
        if (r0 == false) goto L15;
        if (r9 < 1024) goto L11;
        Segment r1 = sharedCopy();
    L12:
        r1.limit = r1.pos + r9;
        this.pos += r9;
        Segment r10 = this.prev;
        Intrinsics.e(r10);
        r10.push(r1);
        return r1;
    L11:
        r1 = SegmentPool.take();
        byte[] r2 = this.data;
        byte[] r3 = r1.data;
        int r4 = this.pos;
        kotlin.collections.j.i(r2, r3, 0, r4, r4 + r9, 2, null);
        goto L12
    L15:
        throw new IllegalArgumentException("byteCount out of range".toString());
    L4:
        if (r9 > (this.limit - this.pos)) goto L6;
        r0 = true;
        goto L7
    }

    @NotNull
    public final Segment unsharedCopy() {
        byte[] r0 = this.data;
        byte[] r1 = Arrays.copyOf(r0, r0.length);
        Intrinsics.checkNotNullExpressionValue(r1, "copyOf(this, size)");
        return new Segment(r1, this.pos, this.limit, false, true);
    }

    public final void writeTo(@NotNull Segment r9, int r10) {
        Intrinsics.checkNotNullParameter(r9, "sink");
        if (r9.owner == false) goto L18;
        int r5 = r9.limit;
        if ((r5 + r10) > 8192) goto L7;
    L15:
        byte[] r0 = this.data;
        byte[] r1 = r9.data;
        int r2 = r9.limit;
        int r3 = this.pos;
        kotlin.collections.j.g(r0, r1, r2, r3, r3 + r10);
        r9.limit += r10;
        this.pos += r10;
        return;
    L7:
        if (r9.shared == true) goto L14;
        int r4 = r9.pos;
        if (((r5 + r10) - r4) > 8192) goto L12;
        byte[] r6 = r9.data;
        kotlin.collections.j.i(r6, r6, 0, r4, r5, 2, null);
        r9.limit -= r9.pos;
        r9.pos = 0;
        goto L15
    L12:
        throw new IllegalArgumentException();
    L14:
        throw new IllegalArgumentException();
    L18:
        throw new IllegalStateException("only owner can write".toString());
    }
}
