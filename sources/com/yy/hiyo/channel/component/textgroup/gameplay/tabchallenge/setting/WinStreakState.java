package com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.setting;

import com.live.party.R;

/* JADX INFO: loaded from: classes6.dex */
public final enum WinStreakState extends Enum<WinStreakState> {
    private static final /* synthetic */ WinStreakState[] $VALUES = null;
    public static final WinStreakState NORMAL = null;
    public static final WinStreakState PRESS = null;
    private final int bgColor;
    private final int bgRes;

    private static final /* synthetic */ WinStreakState[] $values() {
        return new WinStreakState[]{NORMAL, PRESS};
    }

    static {
        NORMAL = new WinStreakState("NORMAL", 0, R.drawable.shape_ffc102_3dp_ffffff, R.color.color_ffc102);
        PRESS = new WinStreakState("PRESS", 1, R.drawable.bg_f3f3f3_3dp, R.color.color_555555);
        $VALUES = $values();
    }

    private WinStreakState(String r1, int r2, int r3, int r4) {
        super(r1, r2);
        this.bgRes = r3;
        this.bgColor = r4;
    }

    public static WinStreakState valueOf(String r1) {
        return (WinStreakState) Enum.valueOf(WinStreakState.class, r1);
    }

    public static WinStreakState[] values() {
        return (WinStreakState[]) $VALUES.clone();
    }

    public final int getBgColor() {
        return this.bgColor;
    }

    public final int getBgRes() {
        return this.bgRes;
    }
}
