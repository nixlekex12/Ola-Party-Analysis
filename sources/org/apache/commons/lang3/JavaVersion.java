package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes10.dex */
public final enum JavaVersion extends Enum<JavaVersion> {
    private static final /* synthetic */ JavaVersion[] $VALUES = null;
    public static final JavaVersion JAVA_0_9 = null;
    public static final JavaVersion JAVA_1_1 = null;
    public static final JavaVersion JAVA_1_2 = null;
    public static final JavaVersion JAVA_1_3 = null;
    public static final JavaVersion JAVA_1_4 = null;
    public static final JavaVersion JAVA_1_5 = null;
    public static final JavaVersion JAVA_1_6 = null;
    public static final JavaVersion JAVA_1_7 = null;
    public static final JavaVersion JAVA_1_8 = null;
    private final String name;
    private final float value;

    static {
        JavaVersion r0 = new JavaVersion("JAVA_0_9", 0, 1.5f, "0.9");
        JAVA_0_9 = r0;
        JavaVersion r1 = new JavaVersion("JAVA_1_1", 1, 1.1f, "1.1");
        JAVA_1_1 = r1;
        JavaVersion r4 = new JavaVersion("JAVA_1_2", 2, 1.2f, "1.2");
        JAVA_1_2 = r4;
        JavaVersion r6 = new JavaVersion("JAVA_1_3", 3, 1.3f, "1.3");
        JAVA_1_3 = r6;
        JavaVersion r8 = new JavaVersion("JAVA_1_4", 4, 1.4f, "1.4");
        JAVA_1_4 = r8;
        JavaVersion r10 = new JavaVersion("JAVA_1_5", 5, 1.5f, "1.5");
        JAVA_1_5 = r10;
        JavaVersion r3 = new JavaVersion("JAVA_1_6", 6, 1.6f, "1.6");
        JAVA_1_6 = r3;
        JavaVersion r12 = new JavaVersion("JAVA_1_7", 7, 1.7f, "1.7");
        JAVA_1_7 = r12;
        JavaVersion r11 = new JavaVersion("JAVA_1_8", 8, 1.8f, "1.8");
        JAVA_1_8 = r11;
        $VALUES = new JavaVersion[]{r0, r1, r4, r6, r8, r10, r3, r12, r11};
    }

    private JavaVersion(String r1, int r2, float r3, String r4) {
        super(r1, r2);
        this.value = r3;
        this.name = r4;
    }

    static JavaVersion get(String r1) {
        if ("0.9".equals(r1) == false) goto L7;
        return JAVA_0_9;
    L7:
        if ("1.1".equals(r1) == false) goto L11;
        return JAVA_1_1;
    L11:
        if ("1.2".equals(r1) == false) goto L15;
        return JAVA_1_2;
    L15:
        if ("1.3".equals(r1) == false) goto L19;
        return JAVA_1_3;
    L19:
        if ("1.4".equals(r1) == false) goto L23;
        return JAVA_1_4;
    L23:
        if ("1.5".equals(r1) == false) goto L27;
        return JAVA_1_5;
    L27:
        if ("1.6".equals(r1) == false) goto L31;
        return JAVA_1_6;
    L31:
        if ("1.7".equals(r1) == false) goto L35;
        return JAVA_1_7;
    L35:
        if ("1.8".equals(r1) == true) goto L37;
        return null;
    L37:
        return JAVA_1_8;
    }

    static JavaVersion getJavaVersion(String r0) {
        return get(r0);
    }

    public static JavaVersion valueOf(String r1) {
        return (JavaVersion) Enum.valueOf(JavaVersion.class, r1);
    }

    public static JavaVersion[] values() {
        return (JavaVersion[]) $VALUES.clone();
    }

    public boolean atLeast(JavaVersion r2) {
        if (this.value < r2.value) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.name;
    }
}
