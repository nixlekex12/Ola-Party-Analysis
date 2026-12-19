package okhttp3.internal.http2;

import com.google.android.gms.location.LocationRequest;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Huffman {

    @NotNull
    private static final int[] CODES = null;

    @NotNull
    private static final byte[] CODE_BIT_COUNTS = null;

    @NotNull
    public static final Huffman INSTANCE = null;

    @NotNull
    private static final Node root = null;

    @Metadata
    private static final class Node {

        @Nullable
        private final Node[] children;
        private final int symbol;
        private final int terminalBitCount;

        public Node() {
            this.children = new Node[256];
        }

        public Node(int r1, int r2) {
            this.symbol = r1;
            int r3 = r2 & 7;
            if (r3 != 0) goto L5;
            r3 = 8;
        L5:
            this.terminalBitCount = r3;
        }

        @Nullable
        public final Node[] getChildren() {
            return this.children;
        }

        public final int getSymbol() {
            return this.symbol;
        }

        public final int getTerminalBitCount() {
            return this.terminalBitCount;
        }
    }

    static {
        INSTANCE = new Huffman();
        CODES = new int[]{8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 103, LocationRequest.PRIORITY_LOW_POWER, LocationRequest.PRIORITY_NO_POWER, 106, 107, 108, 109, 110, 111, 112, 113, 114, 252, 115, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, 117, 40, 41, 42, 7, 43, 118, 44, 8, 9, 45, 119, 120, 121, 122, 123, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
        byte[] r0 = {13, 23, 28, 28, 28, 28, 28, 28, 28, 24, 30, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 30, 28, 28, 28, 28, 28, 28, 28, 28, 28, 6, 10, 10, 12, 13, 6, 8, 11, 10, 10, 8, 11, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, 15, 6, 12, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, 14, 6, 15, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, 15, 11, 14, 13, 28, 20, 22, 20, 20, 22, 22, 22, 23, 22, 23, 23, 23, 23, 23, 24, 23, 24, 24, 22, 23, 24, 23, 23, 23, 23, 21, 22, 23, 22, 23, 23, 24, 22, 21, 20, 22, 22, 23, 23, 21, 23, 22, 22, 24, 21, 22, 23, 23, 21, 21, 22, 21, 23, 22, 23, 23, 20, 22, 22, 22, 23, 22, 22, 23, 26, 26, 20, 19, 22, 23, 22, 25, 26, 26, 26, 27, 27, 26, 24, 25, 19, 21, 26, 27, 27, 26, 27, 24, 21, 21, 26, 26, 28, 27, 27, 27, 20, 24, 20, 21, 22, 21, 21, 23, 22, 22, 25, 25, 24, 24, 26, 23, 26, 27, 26, 26, 27, 27, 27, 27, 27, 28, 27, 27, 27, 27, 27, 26};
        CODE_BIT_COUNTS = r0;
        root = new Node();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        INSTANCE.addCode(r2, CODES[r2], CODE_BIT_COUNTS[r2]);
        r2 = r2 + 1;
        goto L3
    }

    private Huffman() {
    }

    private final void addCode(int r4, int r5, int r6) {
        Node r0 = new Node(r4, r6);
        Node r7 = root;
    L4:
        if (r6 <= 8) goto L9;
        r6 = r6 - 8;
        int r1 = (r5 >>> r6) & 255;
        Node[] r8 = r7.getChildren();
        Intrinsics.e(r8);
        Node r2 = r8[r1];
        if (r2 != null) goto L8;
        r2 = new Node();
        r8[r1] = r2;
    L8:
        r7 = r2;
        goto L4
    L9:
        int r3 = 8 - r6;
        int r9 = (r5 << r3) & 255;
        Node[] r10 = r7.getChildren();
        Intrinsics.e(r10);
        j.o(r10, r0, r9, (1 << r3) + r9);
    }

    public final void decode(@NotNull BufferedSource r9, long r10, @NotNull BufferedSink r12) {
        Intrinsics.checkNotNullParameter(r9, "source");
        Intrinsics.checkNotNullParameter(r12, "sink");
        Node r0 = root;
        int r1 = 0;
        long r3 = 0;
        int r2 = 0;
    L4:
        if (r3 >= r10) goto L12;
        r3 = r3 + 1;
        r1 = (r1 << 8) | Util.and(r9.readByte(), 255);
        r2 = r2 + 8;
    L7:
        if (r2 < 8) goto L4;
        Node[] r4 = r0.getChildren();
        Intrinsics.e(r4);
        r0 = r4[(r1 >>> (r2 - 8)) & 255];
        Intrinsics.e(r0);
        if (r0.getChildren() == null) goto L10;
        r2 = r2 - 8;
        goto L7
    L10:
        r12.writeByte(r0.getSymbol());
        r2 = r2 - r0.getTerminalBitCount();
        r0 = root;
    L12:
        if (r2 <= 0) goto L30;
        Node[] r11 = r0.getChildren();
        Intrinsics.e(r11);
        Node r13 = r11[(r1 << (8 - r2)) & 255];
        Intrinsics.e(r13);
        if (r13.getChildren() != null) goto L31;
        if (r13.getTerminalBitCount() > r2) goto L19;
        r12.writeByte(r13.getSymbol());
        r2 = r2 - r13.getTerminalBitCount();
        r0 = root;
        goto L12
    L19:
        return;
    L31:
        return;
    }

    public final void encode(@NotNull ByteString r9, @NotNull BufferedSink r10) throws IOException {
        Intrinsics.checkNotNullParameter(r9, "source");
        Intrinsics.checkNotNullParameter(r10, "sink");
        int r0 = r9.size();
        int r1 = 0;
        long r3 = 0;
        int r2 = 0;
    L3:
        if (r1 >= r0) goto L9;
        int r5 = r1 + 1;
        int r4 = Util.and(r9.getByte(r1), 255);
        int r6 = CODES[r4];
        byte r7 = CODE_BIT_COUNTS[r4];
        r3 = (r3 << r7) | ((long) r6);
        r2 = r2 + r7;
    L6:
        if (r2 < 8) goto L8;
        r2 = r2 - 8;
        r10.writeByte((int) (r3 >> r2));
        goto L6
    L8:
        r1 = r5;
        goto L3
    L9:
        if (r2 <= 0) goto L14;
        r10.writeByte((int) ((r3 << (8 - r2)) | (255 >>> r2)));
        return;
    }

    public final int encodedLength(@NotNull ByteString r8) {
        Intrinsics.checkNotNullParameter(r8, "bytes");
        int r0 = r8.size();
        long r1 = 0;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L6;
        int r4 = r3 + 1;
        int r5 = Util.and(r8.getByte(r3), 255);
        r1 = r1 + ((long) CODE_BIT_COUNTS[r5]);
        r3 = r4;
        goto L3
    L6:
        return (int) ((r1 + ((long) 7)) >> 3);
    }
}
