package com.didichuxing.doraemonkit.kit.core;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum DoKitViewLaunchMode extends Enum<DoKitViewLaunchMode> {
    private static final /* synthetic */ DoKitViewLaunchMode[] $VALUES = null;
    public static final DoKitViewLaunchMode COUNTDOWN = null;
    public static final DoKitViewLaunchMode SINGLE_INSTANCE = null;

    static {
        DoKitViewLaunchMode r1 = new DoKitViewLaunchMode("SINGLE_INSTANCE", 0);
        SINGLE_INSTANCE = r1;
        DoKitViewLaunchMode r2 = new DoKitViewLaunchMode("COUNTDOWN", 1);
        COUNTDOWN = r2;
        $VALUES = new DoKitViewLaunchMode[]{r1, r2};
    }

    private DoKitViewLaunchMode(String r1, int r2) {
        super(r1, r2);
    }

    public static DoKitViewLaunchMode valueOf(String r1) {
        return (DoKitViewLaunchMode) Enum.valueOf(DoKitViewLaunchMode.class, r1);
    }

    public static DoKitViewLaunchMode[] values() {
        return (DoKitViewLaunchMode[]) $VALUES.clone();
    }
}
