package com.yy.mediaframework.inteligence.common;

/* JADX INFO: loaded from: classes9.dex */
public class ResolutionModifyNotFoundException extends Exception {
    public ResolutionModifyNotFoundException(int r3, int r4, int r5) {
        super("Not found config " + r3 + "x" + r4 + ", codeRate:" + r5);
    }
}
