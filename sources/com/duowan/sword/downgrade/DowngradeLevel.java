package com.duowan.sword.downgrade;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum DowngradeLevel extends Enum<DowngradeLevel> {
    private static final /* synthetic */ DowngradeLevel[] $VALUES = null;
    public static final DowngradeLevel CRITICAL = null;
    public static final DowngradeLevel LOW = null;
    public static final DowngradeLevel MODERATE = null;
    public static final DowngradeLevel UI_HIDDEN = null;

    private static final /* synthetic */ DowngradeLevel[] $values() {
        return new DowngradeLevel[]{CRITICAL, LOW, MODERATE, UI_HIDDEN};
    }

    static {
        CRITICAL = new DowngradeLevel("CRITICAL", 0);
        LOW = new DowngradeLevel("LOW", 1);
        MODERATE = new DowngradeLevel("MODERATE", 2);
        UI_HIDDEN = new DowngradeLevel("UI_HIDDEN", 3);
        $VALUES = $values();
    }

    private DowngradeLevel(String r1, int r2) {
        super(r1, r2);
    }

    public static DowngradeLevel valueOf(String r1) {
        return (DowngradeLevel) Enum.valueOf(DowngradeLevel.class, r1);
    }

    public static DowngradeLevel[] values() {
        return (DowngradeLevel[]) $VALUES.clone();
    }
}
