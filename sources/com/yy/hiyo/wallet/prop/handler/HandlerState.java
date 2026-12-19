package com.yy.hiyo.wallet.prop.handler;

/* JADX INFO: loaded from: classes9.dex */
public final enum HandlerState extends Enum<HandlerState> {
    private static final /* synthetic */ HandlerState[] $VALUES = null;
    public static final HandlerState create = null;
    public static final HandlerState finish = null;
    public static final HandlerState none = null;
    public static final HandlerState pause = null;
    public static final HandlerState start = null;

    static {
        HandlerState r0 = new HandlerState("none", 0);
        none = r0;
        HandlerState r1 = new HandlerState("create", 1);
        create = r1;
        HandlerState r3 = new HandlerState("start", 2);
        start = r3;
        HandlerState r5 = new HandlerState("pause", 3);
        pause = r5;
        HandlerState r7 = new HandlerState("finish", 4);
        finish = r7;
        $VALUES = new HandlerState[]{r0, r1, r3, r5, r7};
    }

    private HandlerState(String r1, int r2) {
        super(r1, r2);
    }

    public static HandlerState valueOf(String r1) {
        return (HandlerState) Enum.valueOf(HandlerState.class, r1);
    }

    public static HandlerState[] values() {
        return (HandlerState[]) $VALUES.clone();
    }
}
