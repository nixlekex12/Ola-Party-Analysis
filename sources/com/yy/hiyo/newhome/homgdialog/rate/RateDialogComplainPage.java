package com.yy.hiyo.newhome.homgdialog.rate;

/* JADX INFO: loaded from: classes8.dex */
public final enum RateDialogComplainPage extends Enum<RateDialogComplainPage> {
    private static final /* synthetic */ RateDialogComplainPage[] $VALUES = null;
    public static final RateDialogComplainPage DIALOG = null;
    public static final RateDialogComplainPage FEEDBACK_PAGE = null;
    public static final RateDialogComplainPage H5 = null;
    private final int value;

    private static final /* synthetic */ RateDialogComplainPage[] $values() {
        return new RateDialogComplainPage[]{H5, DIALOG, FEEDBACK_PAGE};
    }

    static {
        H5 = new RateDialogComplainPage("H5", 0, 1);
        DIALOG = new RateDialogComplainPage("DIALOG", 1, 2);
        FEEDBACK_PAGE = new RateDialogComplainPage("FEEDBACK_PAGE", 2, 3);
        $VALUES = $values();
    }

    private RateDialogComplainPage(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RateDialogComplainPage valueOf(String r1) {
        return (RateDialogComplainPage) Enum.valueOf(RateDialogComplainPage.class, r1);
    }

    public static RateDialogComplainPage[] values() {
        return (RateDialogComplainPage[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
