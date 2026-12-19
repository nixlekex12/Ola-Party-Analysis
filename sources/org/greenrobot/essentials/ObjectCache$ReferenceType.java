package org.greenrobot.essentials;

/* JADX INFO: loaded from: classes12.dex */
public final enum ObjectCache$ReferenceType extends Enum<ObjectCache$ReferenceType> {
    private static final /* synthetic */ ObjectCache$ReferenceType[] $VALUES = null;
    public static final ObjectCache$ReferenceType SOFT = null;
    public static final ObjectCache$ReferenceType STRONG = null;
    public static final ObjectCache$ReferenceType WEAK = null;

    static {
        ObjectCache$ReferenceType r0 = new ObjectCache$ReferenceType("SOFT", 0);
        SOFT = r0;
        ObjectCache$ReferenceType r1 = new ObjectCache$ReferenceType("WEAK", 1);
        WEAK = r1;
        ObjectCache$ReferenceType r3 = new ObjectCache$ReferenceType("STRONG", 2);
        STRONG = r3;
        $VALUES = new ObjectCache$ReferenceType[]{r0, r1, r3};
    }

    private ObjectCache$ReferenceType(String r1, int r2) {
        super(r1, r2);
    }

    public static ObjectCache$ReferenceType valueOf(String r1) {
        return (ObjectCache$ReferenceType) Enum.valueOf(ObjectCache$ReferenceType.class, r1);
    }

    public static ObjectCache$ReferenceType[] values() {
        return (ObjectCache$ReferenceType[]) $VALUES.clone();
    }
}
