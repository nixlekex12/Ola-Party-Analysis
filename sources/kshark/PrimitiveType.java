package kshark;

import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.j0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final enum PrimitiveType extends Enum<PrimitiveType> {
    private static final /* synthetic */ PrimitiveType[] $VALUES = null;
    public static final PrimitiveType BOOLEAN = null;
    public static final PrimitiveType BYTE = null;
    public static final PrimitiveType CHAR = null;

    @NotNull
    public static final a Companion = null;
    public static final PrimitiveType DOUBLE = null;
    public static final PrimitiveType FLOAT = null;
    public static final PrimitiveType INT = null;
    public static final PrimitiveType LONG = null;
    public static final PrimitiveType SHORT = null;

    @NotNull
    private static final Map<Integer, Integer> byteSizeByHprofType = null;

    @NotNull
    private static final Map<Integer, PrimitiveType> primitiveTypeByHprofType = null;
    private final int byteSize;
    private final int hprofType;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Map<Integer, Integer> a() {
            return PrimitiveType.access$getByteSizeByHprofType$cp();
        }

        @NotNull
        public final Map<Integer, PrimitiveType> b() {
            return PrimitiveType.access$getPrimitiveTypeByHprofType$cp();
        }
    }

    private static final /* synthetic */ PrimitiveType[] $values() {
        return new PrimitiveType[]{BOOLEAN, CHAR, FLOAT, DOUBLE, BYTE, SHORT, INT, LONG};
    }

    static {
        int r2 = 0;
        BOOLEAN = new PrimitiveType("BOOLEAN", 0, 4, 1);
        CHAR = new PrimitiveType("CHAR", 1, 5, 2);
        FLOAT = new PrimitiveType("FLOAT", 2, 6, 4);
        DOUBLE = new PrimitiveType("DOUBLE", 3, 7, 8);
        BYTE = new PrimitiveType("BYTE", 4, 8, 1);
        SHORT = new PrimitiveType("SHORT", 5, 9, 2);
        INT = new PrimitiveType("INT", 6, 10, 4);
        LONG = new PrimitiveType("LONG", 7, 11, 8);
        $VALUES = $values();
        Companion = new a(null);
        PrimitiveType[] r0 = values();
        ArrayList r1 = new ArrayList(r0.length);
        int r3 = r0.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        PrimitiveType r5 = r0[r4];
        r1.add(kotlin.o.a(Integer.valueOf(r5.hprofType), Integer.valueOf(r5.byteSize)));
        r4 = r4 + 1;
        goto L3
    L5:
        byteSizeByHprofType = j0.t(r1);
        PrimitiveType[] r6 = values();
        ArrayList r7 = new ArrayList(r6.length);
        int r8 = r6.length;
    L6:
        if (r2 >= r8) goto L8;
        PrimitiveType r9 = r6[r2];
        r7.add(kotlin.o.a(Integer.valueOf(r9.hprofType), r9));
        r2 = r2 + 1;
        goto L6
    L8:
        primitiveTypeByHprofType = j0.t(r7);
    }

    private PrimitiveType(String r1, int r2, int r3, int r4) {
        super(r1, r2);
        this.hprofType = r3;
        this.byteSize = r4;
    }

    public static final /* synthetic */ Map access$getByteSizeByHprofType$cp() {
        return byteSizeByHprofType;
    }

    public static final /* synthetic */ Map access$getPrimitiveTypeByHprofType$cp() {
        return primitiveTypeByHprofType;
    }

    public static PrimitiveType valueOf(String r1) {
        return (PrimitiveType) Enum.valueOf(PrimitiveType.class, r1);
    }

    public static PrimitiveType[] values() {
        return (PrimitiveType[]) $VALUES.clone();
    }

    public final int getByteSize() {
        return this.byteSize;
    }

    public final int getHprofType() {
        return this.hprofType;
    }
}
