package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

/* JADX INFO: loaded from: classes7.dex */
public final enum IGameChannelInfoService$InfoState extends Enum<IGameChannelInfoService$InfoState> {
    private static final /* synthetic */ IGameChannelInfoService$InfoState[] $VALUES = null;
    public static final IGameChannelInfoService$InfoState DELETE = null;
    public static final IGameChannelInfoService$InfoState UPDATE = null;

    private static final /* synthetic */ IGameChannelInfoService$InfoState[] $values() {
        return new IGameChannelInfoService$InfoState[]{UPDATE, DELETE};
    }

    static {
        UPDATE = new IGameChannelInfoService$InfoState("UPDATE", 0);
        DELETE = new IGameChannelInfoService$InfoState("DELETE", 1);
        $VALUES = $values();
    }

    private IGameChannelInfoService$InfoState(String r1, int r2) {
        super(r1, r2);
    }

    public static IGameChannelInfoService$InfoState valueOf(String r1) {
        return (IGameChannelInfoService$InfoState) Enum.valueOf(IGameChannelInfoService$InfoState.class, r1);
    }

    public static IGameChannelInfoService$InfoState[] values() {
        return (IGameChannelInfoService$InfoState[]) $VALUES.clone();
    }
}
