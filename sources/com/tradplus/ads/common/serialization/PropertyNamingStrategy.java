package com.tradplus.ads.common.serialization;

/* JADX INFO: loaded from: classes4.dex */
public final enum PropertyNamingStrategy extends Enum<PropertyNamingStrategy> {
    private static final /* synthetic */ PropertyNamingStrategy[] $VALUES = null;
    public static final PropertyNamingStrategy CamelCase = null;
    public static final PropertyNamingStrategy KebabCase = null;
    public static final PropertyNamingStrategy NoChange = null;
    public static final PropertyNamingStrategy PascalCase = null;
    public static final PropertyNamingStrategy SnakeCase = null;

    /* JADX INFO: renamed from: com.tradplus.ads.common.serialization.PropertyNamingStrategy$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tradplus$ads$common$serialization$PropertyNamingStrategy = null;

        static {
            int[] r0 = new int[PropertyNamingStrategy.values().length];
            $SwitchMap$com$tradplus$ads$common$serialization$PropertyNamingStrategy = r0;
            r0[PropertyNamingStrategy.SnakeCase.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            $SwitchMap$com$tradplus$ads$common$serialization$PropertyNamingStrategy[PropertyNamingStrategy.KebabCase.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            $SwitchMap$com$tradplus$ads$common$serialization$PropertyNamingStrategy[PropertyNamingStrategy.PascalCase.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            $SwitchMap$com$tradplus$ads$common$serialization$PropertyNamingStrategy[PropertyNamingStrategy.CamelCase.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            $SwitchMap$com$tradplus$ads$common$serialization$PropertyNamingStrategy[PropertyNamingStrategy.NoChange.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    private static /* synthetic */ PropertyNamingStrategy[] $values() {
        return new PropertyNamingStrategy[]{CamelCase, PascalCase, SnakeCase, KebabCase, NoChange};
    }

    static {
        CamelCase = new PropertyNamingStrategy("CamelCase", 0);
        PascalCase = new PropertyNamingStrategy("PascalCase", 1);
        SnakeCase = new PropertyNamingStrategy("SnakeCase", 2);
        KebabCase = new PropertyNamingStrategy("KebabCase", 3);
        NoChange = new PropertyNamingStrategy("NoChange", 4);
        $VALUES = $values();
    }

    private PropertyNamingStrategy(String r1, int r2) {
        super(r1, r2);
    }

    public static PropertyNamingStrategy valueOf(String r1) {
        return (PropertyNamingStrategy) Enum.valueOf(PropertyNamingStrategy.class, r1);
    }

    public static PropertyNamingStrategy[] values() {
        return (PropertyNamingStrategy[]) $VALUES.clone();
    }

    public String translate(String r7) {
        int r0 = AnonymousClass1.$SwitchMap$com$tradplus$ads$common$serialization$PropertyNamingStrategy[ordinal()];
        int r4 = 0;
        if (r0 != 1) goto L5;
        StringBuilder r1 = new StringBuilder();
    L38:
        if (r4 >= r7.length()) goto L47;
        char r3 = r7.charAt(r4);
        if (r3 < 'A') goto L45;
        if (r3 > 'Z') goto L45;
        r3 = (char) (r3 + ' ');
        if (r4 <= 0) goto L45;
        r1.append('_');
    L45:
        r1.append(r3);
        r4 = r4 + 1;
        goto L38
    L47:
        return r1.toString();
    L5:
        if (r0 != 2) goto L7;
        StringBuilder r2 = new StringBuilder();
    L26:
        if (r4 >= r7.length()) goto L35;
        char r5 = r7.charAt(r4);
        if (r5 < 'A') goto L33;
        if (r5 > 'Z') goto L33;
        r5 = (char) (r5 + ' ');
        if (r4 <= 0) goto L33;
        r2.append('-');
    L33:
        r2.append(r5);
        r4 = r4 + 1;
        goto L26
    L35:
        return r2.toString();
    L7:
        if (r0 != 3) goto L9;
        char r6 = r7.charAt(0);
        if (r6 >= 'a') goto L20;
    L23:
        return r7;
    L20:
        if (r6 > 'z') goto L23;
        char[] r8 = r7.toCharArray();
        r8[0] = (char) (r8[0] - ' ');
        return new String(r8);
    L9:
        if (r0 == 4) goto L11;
        return r7;
    L11:
        char r9 = r7.charAt(0);
        if (r9 < 'A') goto L16;
        if (r9 > 'Z') goto L16;
        char[] r10 = r7.toCharArray();
        r10[0] = (char) (r10[0] + ' ');
        return new String(r10);
    L16:
        return r7;
    }
}
