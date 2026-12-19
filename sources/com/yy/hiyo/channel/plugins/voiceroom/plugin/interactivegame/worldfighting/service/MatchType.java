package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final enum MatchType extends Enum<MatchType> {
    private static final /* synthetic */ MatchType[] $VALUES = null;

    @NotNull
    public static final a Companion = null;
    public static final MatchType Invite = null;
    public static final MatchType None = null;
    public static final MatchType RandomMatch = null;
    private final int value;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final MatchType a(int r2) {
            if (r2 == 1) goto L9;
            if (r2 == 2) goto L11;
            return MatchType.None;
        L11:
            return MatchType.RandomMatch;
        L9:
            return MatchType.Invite;
        }
    }

    private static final /* synthetic */ MatchType[] $values() {
        return new MatchType[]{None, Invite, RandomMatch};
    }

    static {
        None = new MatchType("None", 0, 0);
        Invite = new MatchType("Invite", 1, 1);
        RandomMatch = new MatchType("RandomMatch", 2, 2);
        $VALUES = $values();
        Companion = new a(null);
    }

    private MatchType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MatchType valueOf(String r1) {
        return (MatchType) Enum.valueOf(MatchType.class, r1);
    }

    public static MatchType[] values() {
        return (MatchType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
