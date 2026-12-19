package com.tencent.tcr.sdk.plugin.impl;

import android.util.Pair;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    @NonNull
    public static Pair<Integer, String> a(int r2) {
        switch(r2) {
            case 1001: goto L10;
            case 1002: goto L16;
            case 1003: goto L15;
            case 1004: goto L14;
            case 1005: goto L13;
            case 1006: goto L11;
            case 1007: goto L12;
            default: goto L11;
        };
    L11:
        return new Pair(100012, "Unknown error.");
    L12:
        return new Pair(101006, "Host user can not call applyChangeSeat().");
    L13:
        return new Pair(101005, "Seat assignment failed.");
    L14:
        return new Pair(101004, "No such user, wrong userId.");
    L15:
        return new Pair(101003, "No such role.");
    L16:
        return new Pair(101002, "Only host user can call changeSeat().");
    L10:
        return new Pair(101001, "Invalid seat index.");
    }
}
