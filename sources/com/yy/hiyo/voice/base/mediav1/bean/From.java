package com.yy.hiyo.voice.base.mediav1.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final enum From extends Enum<From> {
    private static final /* synthetic */ From[] $VALUES = null;
    public static final From CHANGE_CODE_RATE = null;
    public static final From EXT_LIST_PREVIEW = null;
    public static final From EXT_PREVIEW = null;
    public static final From FORCE_SWITCH_THUNDER = null;
    public static final From NONE = null;
    public static final From NORMAL = null;
    public static final From PREVIEW = null;
    public static final From SWIPE_LIST_PREVIEW = null;
    public static final From WATCH_FAIL_SWITCH_THUNDER = null;
    private final boolean mutateVoice;

    @NotNull
    private final String source;

    private static final /* synthetic */ From[] $values() {
        return new From[]{NONE, PREVIEW, NORMAL, CHANGE_CODE_RATE, WATCH_FAIL_SWITCH_THUNDER, FORCE_SWITCH_THUNDER, EXT_PREVIEW, EXT_LIST_PREVIEW, SWIPE_LIST_PREVIEW};
    }

    static {
        NONE = new From("NONE", 0, false, null, 3, null);
        boolean r11 = false;
        String r12 = null;
        int r13 = 3;
        DefaultConstructorMarker r14 = null;
        PREVIEW = new From("PREVIEW", 1, r11, r12, r13, r14);
        boolean r4 = false;
        String r5 = null;
        int r6 = 3;
        DefaultConstructorMarker r7 = null;
        NORMAL = new From("NORMAL", 2, r4, r5, r6, r7);
        CHANGE_CODE_RATE = new From("CHANGE_CODE_RATE", 3, r11, r12, r13, r14);
        WATCH_FAIL_SWITCH_THUNDER = new From("WATCH_FAIL_SWITCH_THUNDER", 4, r4, r5, r6, r7);
        FORCE_SWITCH_THUNDER = new From("FORCE_SWITCH_THUNDER", 5, r11, r12, r13, r14);
        EXT_PREVIEW = new From("EXT_PREVIEW", 6, true, "cdnplay2");
        EXT_LIST_PREVIEW = new From("EXT_LIST_PREVIEW", 7, true, "cdnplay3");
        SWIPE_LIST_PREVIEW = new From("SWIPE_LIST_PREVIEW", 8, true, null, 2, null);
        $VALUES = $values();
    }

    private From(String r1, int r2, boolean r3, String r4) {
        super(r1, r2);
        this.mutateVoice = r3;
        this.source = r4;
    }

    /* synthetic */ From(String r1, int r2, boolean r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r4 = "cdnplay";
    L8:
        this(r1, r2, r3, r4);
    }

    public static From valueOf(String r1) {
        return (From) Enum.valueOf(From.class, r1);
    }

    public static From[] values() {
        return (From[]) $VALUES.clone();
    }

    public final boolean getMutateVoice() {
        return this.mutateVoice;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }
}
