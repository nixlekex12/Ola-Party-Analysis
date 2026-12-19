package com.yy.appbase.resource.file;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final enum LoadStatus extends Enum<LoadStatus> {
    private static final /* synthetic */ LoadStatus[] $VALUES = null;
    public static final LoadStatus HAVE_CACHE = null;
    public static final LoadStatus NO_CACHE = null;

    @NotNull
    private final String code;

    private static final /* synthetic */ LoadStatus[] $values() {
        return new LoadStatus[]{HAVE_CACHE, NO_CACHE};
    }

    static {
        HAVE_CACHE = new LoadStatus("HAVE_CACHE", 0, "0");
        NO_CACHE = new LoadStatus("NO_CACHE", 1, "1");
        $VALUES = $values();
    }

    private LoadStatus(String r1, int r2, String r3) {
        super(r1, r2);
        this.code = r3;
    }

    public static LoadStatus valueOf(String r1) {
        return (LoadStatus) Enum.valueOf(LoadStatus.class, r1);
    }

    public static LoadStatus[] values() {
        return (LoadStatus[]) $VALUES.clone();
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
