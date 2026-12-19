package kotlinx.coroutines.channels;

import kotlinx.coroutines.ObsoleteCoroutinesApi;

/* JADX INFO: loaded from: classes10.dex */
@ObsoleteCoroutinesApi
public final enum TickerMode extends Enum<TickerMode> {
    private static final /* synthetic */ TickerMode[] $VALUES = null;
    public static final TickerMode FIXED_DELAY = null;
    public static final TickerMode FIXED_PERIOD = null;

    private static final /* synthetic */ TickerMode[] $values() {
        return new TickerMode[]{FIXED_PERIOD, FIXED_DELAY};
    }

    static {
        FIXED_PERIOD = new TickerMode("FIXED_PERIOD", 0);
        FIXED_DELAY = new TickerMode("FIXED_DELAY", 1);
        $VALUES = $values();
    }

    private TickerMode(String r1, int r2) {
        super(r1, r2);
    }

    public static TickerMode valueOf(String r1) {
        return (TickerMode) Enum.valueOf(TickerMode.class, r1);
    }

    public static TickerMode[] values() {
        return (TickerMode[]) $VALUES.clone();
    }
}
