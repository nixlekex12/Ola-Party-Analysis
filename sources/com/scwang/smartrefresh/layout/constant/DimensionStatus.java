package com.scwang.smartrefresh.layout.constant;

/* JADX INFO: loaded from: classes4.dex */
public final enum DimensionStatus extends Enum<DimensionStatus> {
    private static final /* synthetic */ DimensionStatus[] $VALUES = null;
    public static final DimensionStatus CodeExact = null;
    public static final DimensionStatus CodeExactUnNotify = null;
    public static final DimensionStatus DeadLock = null;
    public static final DimensionStatus DeadLockUnNotify = null;
    public static final DimensionStatus Default = null;
    public static final DimensionStatus DefaultUnNotify = null;
    public static final DimensionStatus XmlExact = null;
    public static final DimensionStatus XmlExactUnNotify = null;
    public static final DimensionStatus XmlLayout = null;
    public static final DimensionStatus XmlLayoutUnNotify = null;
    public static final DimensionStatus XmlWrap = null;
    public static final DimensionStatus XmlWrapUnNotify = null;
    public final boolean notified;

    static {
        DimensionStatus r0 = new DimensionStatus("DefaultUnNotify", 0, false);
        DefaultUnNotify = r0;
        DimensionStatus r1 = new DimensionStatus("Default", 1, true);
        Default = r1;
        DimensionStatus r3 = new DimensionStatus("XmlWrapUnNotify", 2, false);
        XmlWrapUnNotify = r3;
        DimensionStatus r5 = new DimensionStatus("XmlWrap", 3, true);
        XmlWrap = r5;
        DimensionStatus r7 = new DimensionStatus("XmlExactUnNotify", 4, false);
        XmlExactUnNotify = r7;
        DimensionStatus r9 = new DimensionStatus("XmlExact", 5, true);
        XmlExact = r9;
        DimensionStatus r11 = new DimensionStatus("XmlLayoutUnNotify", 6, false);
        XmlLayoutUnNotify = r11;
        DimensionStatus r13 = new DimensionStatus("XmlLayout", 7, true);
        XmlLayout = r13;
        DimensionStatus r15 = new DimensionStatus("CodeExactUnNotify", 8, false);
        CodeExactUnNotify = r15;
        DimensionStatus r14 = new DimensionStatus("CodeExact", 9, true);
        CodeExact = r14;
        DimensionStatus r12 = new DimensionStatus("DeadLockUnNotify", 10, false);
        DeadLockUnNotify = r12;
        DimensionStatus r10 = new DimensionStatus("DeadLock", 11, true);
        DeadLock = r10;
        $VALUES = new DimensionStatus[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10};
    }

    private DimensionStatus(String r1, int r2, boolean r3) {
        super(r1, r2);
        this.notified = r3;
    }

    public static DimensionStatus valueOf(String r1) {
        return (DimensionStatus) Enum.valueOf(DimensionStatus.class, r1);
    }

    public static DimensionStatus[] values() {
        return (DimensionStatus[]) $VALUES.clone();
    }

    public boolean canReplaceWith(DimensionStatus r3) {
        if (ordinal() >= r3.ordinal()) goto L5;
    L12:
        return true;
    L5:
        if (this.notified == false) goto L9;
        if (CodeExact == this) goto L9;
    L11:
        return false;
    L9:
        if (ordinal() != r3.ordinal()) goto L11;
        goto L11
    }

    public boolean gteReplaceWith(DimensionStatus r2) {
        if (ordinal() < r2.ordinal()) goto L5;
        return true;
    L5:
        return false;
    }

    public DimensionStatus notified() {
        if (this.notified == false) goto L5;
        return this;
    L5:
        return values()[ordinal() + 1];
    }

    public DimensionStatus unNotify() {
        if (this.notified == false) goto L9;
        DimensionStatus r0 = values()[ordinal() - 1];
        if (r0.notified == true) goto L8;
        return r0;
    L8:
        return DefaultUnNotify;
    L9:
        return this;
    }
}
