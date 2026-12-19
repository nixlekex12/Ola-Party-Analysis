package okio;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Options extends kotlin.collections.b<ByteString> implements RandomAccess {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final ByteString[] byteStrings;

    @NotNull
    private final int[] trie;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private final void buildTrieRecursive(long r20, Buffer r22, int r23, List<? extends ByteString> r24, int r25, int r26, List<Integer> r27) {
            int r11 = r23;
            if (r25 >= r26) goto L5;
            boolean r3 = true;
        L7:
            if (r3 == false) goto L75;
            int r4 = r25;
        L9:
            if (r4 >= r26) goto L18;
            if (r24.get(r4).size() < r11) goto L13;
            boolean r5 = true;
        L14:
            if (r5 == false) goto L17;
            r4 = r4 + 1;
            goto L9
        L17:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L13:
            r5 = false;
            goto L14
        L18:
            ByteString r6 = r24.get(r25);
            ByteString r7 = r24.get(r26 - 1);
            if (r11 != r6.size()) goto L21;
            int r8 = r27.get(r25).intValue();
            int r0 = r25 + 1;
            ByteString r9 = r24.get(r0);
            int r10 = r0;
            int r1 = r8;
            r6 = r9;
        L23:
            if (r6.getByte(r11) == r7.getByte(r11)) goto L54;
            int r2 = r10 + 1;
            int r12 = 1;
        L25:
            if (r2 >= r26) goto L30;
            if (r24.get(r2 - 1).getByte(r11) == r24.get(r2).getByte(r11)) goto L29;
            r12 = r12 + 1;
        L29:
            r2 = r2 + 1;
            goto L25
        L30:
            long r16 = ((r20 + getIntCount(r22)) + ((long) 2)) + ((long) (r12 * 2));
            r22.writeInt(r12);
            r22.writeInt(r1);
            int r13 = r10;
        L31:
            if (r13 >= r26) goto L38;
            byte r14 = r24.get(r13).getByte(r11);
            if (r13 != r10) goto L35;
        L36:
            r22.writeInt(r14 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        L37:
            r13 = r13 + 1;
            goto L31
        L35:
            if (r14 == r24.get(r13 - 1).getByte(r11)) goto L37;
        L38:
            Buffer r15 = new Buffer();
        L39:
            if (r10 >= r26) goto L53;
            byte r17 = r24.get(r10).getByte(r11);
            int r18 = r10 + 1;
            int r19 = r18;
        L41:
            if (r19 >= r26) goto L46;
            if (r17 != r24.get(r19).getByte(r11)) goto L44;
            r19 = r19 + 1;
            goto L41
        L44:
            int r21 = r19;
        L47:
            if (r18 == r21) goto L49;
        L51:
            r22.writeInt(((int) (r16 + getIntCount(r15))) * (-1));
            buildTrieRecursive(r16, r15, r11 + 1, r24, r10, r21, r27);
        L52:
            r15 = r15;
            r10 = r21;
            goto L39
        L49:
            if ((r11 + 1) != r24.get(r10).size()) goto L51;
            r22.writeInt(r27.get(r10).intValue());
            goto L52
        L46:
            r21 = r26;
            goto L47
        L53:
            r22.writeAll(r15);
            return;
        L54:
            int r28 = Math.min(r6.size(), r7.size());
            int r29 = r11;
            int r110 = 0;
        L55:
            if (r29 >= r28) goto L59;
            if (r6.getByte(r29) != r7.getByte(r29)) goto L59;
            r110 = r110 + 1;
            r29 = r29 + 1;
        L59:
            long r30 = (((r20 + getIntCount(r22)) + ((long) 2)) + ((long) r110)) + 1;
            r22.writeInt(-r110);
            r22.writeInt(r1);
            int r31 = r11 + r110;
        L60:
            if (r11 >= r31) goto L63;
            r22.writeInt(r6.getByte(r11) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            r11 = r11 + 1;
            goto L60
        L63:
            if ((r10 + 1) == r26) goto L65;
            Buffer r111 = new Buffer();
            r22.writeInt(((int) (getIntCount(r111) + r30)) * (-1));
            buildTrieRecursive(r30, r111, r31, r24, r10, r26, r27);
            r22.writeAll(r111);
            return;
        L65:
            if (r31 != r24.get(r10).size()) goto L67;
            boolean r32 = true;
        L68:
            if (r32 == false) goto L71;
            r22.writeInt(r27.get(r10).intValue());
            return;
        L71:
            throw new IllegalStateException("Check failed.".toString());
        L67:
            r32 = false;
            goto L68
        L21:
            r10 = r25;
            r1 = -1;
            goto L23
        L75:
            throw new IllegalArgumentException("Failed requirement.".toString());
        L5:
            r3 = false;
            goto L7
        }

        static /* synthetic */ void buildTrieRecursive$default(Companion r11, long r12, Buffer r14, int r15, List r16, int r17, int r18, List r19, int r20, Object r21) {
            if ((r20 & 1) == 0) goto L5;
            long r3 = 0;
        L7:
            if ((r20 & 4) == 0) goto L9;
            int r6 = 0;
        L11:
            if ((r20 & 16) == 0) goto L13;
            int r8 = 0;
        L15:
            if ((r20 & 32) == 0) goto L17;
            int r9 = r16.size();
        L18:
            r11.buildTrieRecursive(r3, r14, r6, r16, r8, r9, r19);
            return;
        L17:
            r9 = r18;
            goto L18
        L13:
            r8 = r17;
            goto L15
        L9:
            r6 = r15;
            goto L11
        L5:
            r3 = r12;
            goto L7
        }

        private final long getIntCount(Buffer r5) {
            return r5.size() / ((long) 4);
        }

        @JvmStatic
        @NotNull
        public final Options of(@NotNull ByteString... r17) {
            Intrinsics.checkNotNullParameter(r17, "byteStrings");
            int r3 = 0;
            if (r17.length != 0) goto L5;
            boolean r1 = true;
        L6:
            DefaultConstructorMarker r4 = null;
            if (r1 == true) goto L9;
            List r2 = kotlin.collections.j.l0(r17);
            r.y(r2);
            ArrayList r5 = new ArrayList(r17.length);
            int r6 = r17.length;
            int r7 = 0;
        L11:
            if (r7 >= r6) goto L13;
            ByteString r8 = r17[r7];
            r5.add(-1);
            r7 = r7 + 1;
            goto L11
        L13:
            Object[] r9 = r5.toArray(new Integer[0]);
            if (r9 == null) goto L52;
            Integer[] r10 = (Integer[]) r9;
            List r13 = r.r(Arrays.copyOf(r10, r10.length));
            int r11 = r17.length;
            int r12 = 0;
            int r14 = 0;
        L16:
            if (r12 >= r11) goto L19;
            r13.set(r.l(r2, r17[r12], 0, 0, 6, null), Integer.valueOf(r14));
            r12 = r12 + 1;
            r14 = r14 + 1;
            goto L16
        L19:
            if (((ByteString) r2.get(0)).size() <= 0) goto L21;
            boolean r15 = true;
        L22:
            if (r15 == false) goto L50;
            int r16 = 0;
        L25:
            if (r16 >= r2.size()) goto L43;
            ByteString r18 = (ByteString) r2.get(r16);
            int r19 = r16 + 1;
            int r20 = r19;
        L28:
            if (r20 >= r2.size()) goto L42;
            ByteString r21 = (ByteString) r2.get(r20);
            if (r21.startsWith(r18) == false) goto L42;
            if (r21.size() == r18.size()) goto L34;
            boolean r110 = true;
        L35:
            if (r110 == false) goto L41;
            if (((Number) r13.get(r20)).intValue() > ((Number) r13.get(r16)).intValue()) goto L38;
            r20 = r20 + 1;
            goto L28
        L38:
            r2.remove(r20);
            r13.remove(r20);
            goto L28
        L41:
            throw new IllegalArgumentException(("duplicate option: " + r21).toString());
        L34:
            r110 = false;
        L42:
            r16 = r19;
            goto L25
        L43:
            Buffer r22 = new Buffer();
            buildTrieRecursive$default(this, 0, r22, 0, r2, 0, 0, r13, 53, null);
            int[] r23 = new int[(int) getIntCount(r22)];
        L45:
            if (r22.exhausted() == true) goto L47;
            r23[r3] = r22.readInt();
            r3 = r3 + 1;
            goto L45
        L47:
            Object[] r0 = Arrays.copyOf(r17, r17.length);
            Intrinsics.checkNotNullExpressionValue(r0, "copyOf(this, size)");
            return new Options((ByteString[]) r0, r23, r4);
        L50:
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        L21:
            r15 = false;
            goto L22
        L52:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        L9:
            return new Options(new ByteString[0], new int[]{0, -1}, r4);
        L5:
            r1 = false;
            goto L6
        }
    }

    static {
        Companion = new Companion(null);
    }

    private Options(ByteString[] r1, int[] r2) {
        this.byteStrings = r1;
        this.trie = r2;
    }

    public /* synthetic */ Options(ByteString[] r1, int[] r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    @JvmStatic
    @NotNull
    public static final Options of(@NotNull ByteString... r1) {
        return Companion.of(r1);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object r2) {
        if ((r2 instanceof ByteString) == true) goto L7;
        return false;
    L7:
        return contains((ByteString) r2);
    }

    public /* bridge */ boolean contains(ByteString r1) {
        return super.contains(r1);
    }

    @Override // kotlin.collections.b, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r1) {
        return get(r1);
    }

    @Override // kotlin.collections.b, java.util.List
    @NotNull
    public ByteString get(int r2) {
        return this.byteStrings[r2];
    }

    @NotNull
    public final ByteString[] getByteStrings$okio() {
        return this.byteStrings;
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.byteStrings.length;
    }

    @NotNull
    public final int[] getTrie$okio() {
        return this.trie;
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int indexOf(Object r2) {
        if ((r2 instanceof ByteString) == true) goto L7;
        return -1;
    L7:
        return indexOf((ByteString) r2);
    }

    public /* bridge */ int indexOf(ByteString r1) {
        return super.indexOf(r1);
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object r2) {
        if ((r2 instanceof ByteString) == true) goto L7;
        return -1;
    L7:
        return lastIndexOf((ByteString) r2);
    }

    public /* bridge */ int lastIndexOf(ByteString r1) {
        return super.lastIndexOf(r1);
    }
}
