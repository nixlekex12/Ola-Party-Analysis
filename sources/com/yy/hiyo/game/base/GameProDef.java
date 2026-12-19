package com.yy.hiyo.game.base;

import ikxd.pkgame.EPkGameIMPkFromType;

/* JADX INFO: loaded from: classes8.dex */
public class GameProDef {
    public static final int GROUP_PK_REQ = 0;
    public static final int IM_PK_REQ = 0;

    static {
        IM_PK_REQ = EPkGameIMPkFromType.EPkGameIMPkFromTypeIm.getValue();
        GROUP_PK_REQ = EPkGameIMPkFromType.EPkGameIMPkFromTypeNoTargetUID.getValue();
    }

    public GameProDef() {
    }
}
