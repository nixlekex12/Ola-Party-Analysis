package com.yy.hiyo.channel.plugins.audiopk.invite.data;

/* JADX INFO: loaded from: classes7.dex */
public final enum LoadState extends Enum<LoadState> {
    private static final /* synthetic */ LoadState[] $VALUES = null;
    public static final LoadState FAIL = null;
    public static final LoadState LOADING = null;
    public static final LoadState NONE = null;
    public static final LoadState SUCCESS = null;

    private static final /* synthetic */ LoadState[] $values() {
        return new LoadState[]{NONE, LOADING, FAIL, SUCCESS};
    }

    static {
        NONE = new LoadState("NONE", 0);
        LOADING = new LoadState("LOADING", 1);
        FAIL = new LoadState("FAIL", 2);
        SUCCESS = new LoadState("SUCCESS", 3);
        $VALUES = $values();
    }

    private LoadState(String r1, int r2) {
        super(r1, r2);
    }

    public static LoadState valueOf(String r1) {
        return (LoadState) Enum.valueOf(LoadState.class, r1);
    }

    public static LoadState[] values() {
        return (LoadState[]) $VALUES.clone();
    }
}
