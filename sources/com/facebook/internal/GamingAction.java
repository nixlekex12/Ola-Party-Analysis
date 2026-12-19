package com.facebook.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum GamingAction extends Enum<GamingAction> {
    private static final /* synthetic */ GamingAction[] $VALUES = null;
    public static final GamingAction ContextChoose = null;
    public static final GamingAction JoinTournament = null;

    @NotNull
    private final String rawValue;

    private static final /* synthetic */ GamingAction[] $values() {
        return new GamingAction[]{ContextChoose, JoinTournament};
    }

    static {
        ContextChoose = new GamingAction("ContextChoose", 0, "context_choose");
        JoinTournament = new GamingAction("JoinTournament", 1, "join_tournament");
        $VALUES = $values();
    }

    private GamingAction(String r1, int r2, String r3) {
        super(r1, r2);
        this.rawValue = r3;
    }

    public static GamingAction valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (GamingAction) Enum.valueOf(GamingAction.class, r1);
    }

    public static GamingAction[] values() {
        GamingAction[] r0 = $VALUES;
        return (GamingAction[]) Arrays.copyOf(r0, r0.length);
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
