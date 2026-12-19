package com.yy.hiyo.component.publicscreen.bean;

/* JADX INFO: loaded from: classes5.dex */
public final enum CallbackType extends Enum<CallbackType> {
    private static final /* synthetic */ CallbackType[] $VALUES = null;
    public static final CallbackType DeleteMsg = null;
    public static final CallbackType LocalMsg = null;
    public static final CallbackType MsgReplaced = null;
    public static final CallbackType MsgStatuChanged = null;
    public static final CallbackType ReceiveMsg = null;

    private static final /* synthetic */ CallbackType[] $values() {
        return new CallbackType[]{ReceiveMsg, MsgReplaced, DeleteMsg, MsgStatuChanged, LocalMsg};
    }

    static {
        ReceiveMsg = new CallbackType("ReceiveMsg", 0);
        MsgReplaced = new CallbackType("MsgReplaced", 1);
        DeleteMsg = new CallbackType("DeleteMsg", 2);
        MsgStatuChanged = new CallbackType("MsgStatuChanged", 3);
        LocalMsg = new CallbackType("LocalMsg", 4);
        $VALUES = $values();
    }

    private CallbackType(String r1, int r2) {
        super(r1, r2);
    }

    public static CallbackType valueOf(String r1) {
        return (CallbackType) Enum.valueOf(CallbackType.class, r1);
    }

    public static CallbackType[] values() {
        return (CallbackType[]) $VALUES.clone();
    }
}
