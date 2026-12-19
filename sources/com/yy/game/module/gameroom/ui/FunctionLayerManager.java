package com.yy.game.module.gameroom.ui;

import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final enum FunctionLayerManager extends Enum<FunctionLayerManager> {
    private static final /* synthetic */ FunctionLayerManager[] $VALUES = null;
    public static final FunctionLayerManager instance = null;
    GameInfo mCurrentGame;
    a mCurrentLayer;
    private final HashMap<Integer, a> mDisplayers;

    static {
        FunctionLayerManager r0 = new FunctionLayerManager("instance", 0);
        instance = r0;
        $VALUES = new FunctionLayerManager[]{r0};
    }

    private FunctionLayerManager(String r1, int r2) {
        super(r1, r2);
        this.mDisplayers = new HashMap(3);
    }

    public static FunctionLayerManager valueOf(String r1) {
        return (FunctionLayerManager) Enum.valueOf(FunctionLayerManager.class, r1);
    }

    public static FunctionLayerManager[] values() {
        return (FunctionLayerManager[]) $VALUES.clone();
    }
}
