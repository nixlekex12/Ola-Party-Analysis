package com.vungle.ads.internal.privacy;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final enum COPPA extends Enum<COPPA> {
    private static final /* synthetic */ COPPA[] $VALUES = null;
    public static final COPPA COPPA_DISABLED = null;
    public static final COPPA COPPA_ENABLED = null;
    public static final COPPA COPPA_NOTSET = null;

    @Nullable
    private final Boolean value;

    private static final /* synthetic */ COPPA[] $values() {
        return new COPPA[]{COPPA_ENABLED, COPPA_DISABLED, COPPA_NOTSET};
    }

    static {
        COPPA_ENABLED = new COPPA("COPPA_ENABLED", 0, Boolean.TRUE);
        COPPA_DISABLED = new COPPA("COPPA_DISABLED", 1, Boolean.FALSE);
        COPPA_NOTSET = new COPPA("COPPA_NOTSET", 2, null);
        $VALUES = $values();
    }

    private COPPA(String r1, int r2, Boolean r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static COPPA valueOf(String r1) {
        return (COPPA) Enum.valueOf(COPPA.class, r1);
    }

    public static COPPA[] values() {
        return (COPPA[]) $VALUES.clone();
    }

    @Nullable
    public final Boolean getValue() {
        return this.value;
    }
}
