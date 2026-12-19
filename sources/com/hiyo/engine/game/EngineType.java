package com.hiyo.engine.game;

import androidx.annotation.Keep;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata
public final enum EngineType extends Enum<EngineType> {
    private static final /* synthetic */ EngineType[] $VALUES = null;
    public static final EngineType COCOS = null;
    public static final EngineType UNITY = null;

    private static final /* synthetic */ EngineType[] $values() {
        return new EngineType[]{UNITY, COCOS};
    }

    static {
        UNITY = new EngineType("UNITY", 0);
        COCOS = new EngineType("COCOS", 1);
        $VALUES = $values();
    }

    private EngineType(String r1, int r2) {
        super(r1, r2);
    }

    public static EngineType valueOf(String r1) {
        return (EngineType) Enum.valueOf(EngineType.class, r1);
    }

    public static EngineType[] values() {
        return (EngineType[]) $VALUES.clone();
    }
}
