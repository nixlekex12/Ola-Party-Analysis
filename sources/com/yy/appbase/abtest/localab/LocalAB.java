package com.yy.appbase.abtest.localab;

import com.yy.appbase.abtest.i;
import com.yy.appbase.abtest.k;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum LocalAB extends Enum<LocalAB> implements i {
    private static final /* synthetic */ LocalAB[] $VALUES = null;
    public static final LocalAB A = null;
    public static final LocalAB B = null;
    public static final LocalAB C = null;

    @NotNull
    public static final a Companion = null;
    public static final LocalAB D = null;
    public static final LocalAB E = null;
    public static final LocalAB F = null;
    public static final LocalAB H = null;
    public static final LocalAB I = null;
    public static final LocalAB NONE = null;

    @NotNull
    private final com.yy.appbase.abtest.c abValue;

    @NotNull
    private final String hiidoValue;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final LocalAB a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "value");
            return LocalAB.valueOf(r2);
        L6:
            return LocalAB.NONE;
        }
    }

    private static final /* synthetic */ LocalAB[] $values() {
        return new LocalAB[]{NONE, A, B, C, D, E, F, H, I};
    }

    static {
        NONE = new LocalAB("NONE", 0, "NONE");
        A = new LocalAB("A", 1, "A");
        B = new LocalAB("B", 2, "B");
        C = new LocalAB("C", 3, "C");
        D = new LocalAB("D", 4, "D");
        E = new LocalAB("E", 5, "E");
        F = new LocalAB("F", 6, "F");
        H = new LocalAB("H", 7, "H");
        I = new LocalAB("I", 8, "I");
        $VALUES = $values();
        Companion = new a(null);
    }

    private LocalAB(String r1, int r2, String r3) {
        super(r1, r2);
        this.hiidoValue = r3;
        switch(r3.hashCode()) {
            case 65: goto L34;
            case 66: goto L30;
            case 67: goto L26;
            case 68: goto L22;
            case 69: goto L18;
            case 70: goto L14;
            case 71: goto L37;
            case 72: goto L10;
            case 73: goto L6;
            default: goto L37;
        };
    L37:
        com.yy.appbase.abtest.c r4 = new com.yy.appbase.abtest.c("0");
    L38:
        this.abValue = r4;
        return;
    L6:
        if (r3.equals("I") == false) goto L37;
        r4 = new com.yy.appbase.abtest.c(com.yy.appbase.abtest.newab.c.c.h().k());
        goto L38
    L10:
        if (r3.equals("H") == false) goto L37;
        r4 = new com.yy.appbase.abtest.c(com.yy.appbase.abtest.newab.c.c.g().k());
        goto L38
    L14:
        if (r3.equals("F") == false) goto L37;
        r4 = new com.yy.appbase.abtest.c(com.yy.appbase.abtest.newab.c.c.f().k());
        goto L38
    L18:
        if (r3.equals("E") == false) goto L37;
        r4 = new com.yy.appbase.abtest.c(com.yy.appbase.abtest.newab.c.c.e().k());
        goto L38
    L22:
        if (r3.equals("D") == false) goto L37;
        r4 = new com.yy.appbase.abtest.c(com.yy.appbase.abtest.newab.c.c.d().k());
        goto L38
    L26:
        if (r3.equals("C") == false) goto L37;
        r4 = new com.yy.appbase.abtest.c(com.yy.appbase.abtest.newab.c.c.c().k());
        goto L38
    L30:
        if (r3.equals("B") == false) goto L37;
        r4 = new com.yy.appbase.abtest.c(com.yy.appbase.abtest.newab.c.c.b().k());
        goto L38
    L34:
        if (r3.equals("A") == false) goto L37;
        r4 = new com.yy.appbase.abtest.c(com.yy.appbase.abtest.newab.c.c.a().k());
        goto L38
    }

    @JvmStatic
    @NotNull
    public static final LocalAB from(@NotNull String r1) {
        return Companion.a(r1);
    }

    public static LocalAB valueOf(String r1) {
        return (LocalAB) Enum.valueOf(LocalAB.class, r1);
    }

    public static LocalAB[] values() {
        return (LocalAB[]) $VALUES.clone();
    }

    @NotNull
    public k getABValue() {
        return this.abValue;
    }

    @Override // com.yy.appbase.abtest.i
    @NotNull
    public String getHiidoValue() {
        return this.hiidoValue;
    }

    @Override // com.yy.appbase.abtest.i
    @NotNull
    public String getValue(@NotNull String r1) {
        return i.a.a(this, r1);
    }

    @Override // com.yy.appbase.abtest.k
    public boolean isValid() {
        return this.abValue.isValid();
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.hiidoValue;
    }
}
