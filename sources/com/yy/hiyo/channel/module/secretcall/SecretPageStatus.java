package com.yy.hiyo.channel.module.secretcall;

/* JADX INFO: loaded from: classes7.dex */
public final enum SecretPageStatus extends Enum<SecretPageStatus> {
    private static final /* synthetic */ SecretPageStatus[] $VALUES = null;
    public static final SecretPageStatus MATCHING = null;
    public static final SecretPageStatus NONE = null;
    public static final SecretPageStatus NORMAL = null;
    public static final SecretPageStatus START_MATCH = null;

    private static final /* synthetic */ SecretPageStatus[] $values() {
        return new SecretPageStatus[]{NONE, NORMAL, START_MATCH, MATCHING};
    }

    static {
        NONE = new SecretPageStatus("NONE", 0);
        NORMAL = new SecretPageStatus("NORMAL", 1);
        START_MATCH = new SecretPageStatus("START_MATCH", 2);
        MATCHING = new SecretPageStatus("MATCHING", 3);
        $VALUES = $values();
    }

    private SecretPageStatus(String r1, int r2) {
        super(r1, r2);
    }

    public static SecretPageStatus valueOf(String r1) {
        return (SecretPageStatus) Enum.valueOf(SecretPageStatus.class, r1);
    }

    public static SecretPageStatus[] values() {
        return (SecretPageStatus[]) $VALUES.clone();
    }
}
