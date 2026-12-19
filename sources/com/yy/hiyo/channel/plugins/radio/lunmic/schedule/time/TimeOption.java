package com.yy.hiyo.channel.plugins.radio.lunmic.schedule.time;

/* JADX INFO: loaded from: classes7.dex */
public final enum TimeOption extends Enum<TimeOption> {
    private static final /* synthetic */ TimeOption[] $VALUES = null;
    public static final TimeOption EDITOR = null;
    public static final TimeOption SELECT = null;

    private static final /* synthetic */ TimeOption[] $values() {
        return new TimeOption[]{EDITOR, SELECT};
    }

    static {
        EDITOR = new TimeOption("EDITOR", 0);
        SELECT = new TimeOption("SELECT", 1);
        $VALUES = $values();
    }

    private TimeOption(String r1, int r2) {
        super(r1, r2);
    }

    public static TimeOption valueOf(String r1) {
        return (TimeOption) Enum.valueOf(TimeOption.class, r1);
    }

    public static TimeOption[] values() {
        return (TimeOption[]) $VALUES.clone();
    }
}
