package com.yy.base.event.kvo.map;

import java.util.HashMap;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l {
    public static /* bridge */ /* synthetic */ Object a(HashMap r0, Object r1, Function r2) {
        return r0.computeIfAbsent(r1, r2);
    }
}
