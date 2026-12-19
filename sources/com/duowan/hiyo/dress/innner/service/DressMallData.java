package com.duowan.hiyo.dress.innner.service;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressMallData extends com.yy.base.event.kvo.e {

    @NotNull
    private final Map<Integer, DressMallCategoryData> categoryData;
    private final long uid;

    public DressMallData(long r1) {
        this.uid = r1;
        this.categoryData = new LinkedHashMap();
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final DressMallCategoryData mallData(int r6) {
        if (r6 > 0) goto L7;
        IllegalArgumentException r0 = new IllegalArgumentException("illegal category");
        com.yy.base.logger.m.c("FTDressMallData", "mallData", r0, new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L7;
        throw r0;
    L7:
        Map<Integer, DressMallCategoryData> r1 = this.categoryData;
        Integer r2 = Integer.valueOf(r6);
        DressMallCategoryData r3 = r1.get(r2);
        if (r3 != null) goto L11;
        r3 = new DressMallCategoryData(this.uid, r6);
        r1.put(r2, r3);
    L11:
        return r3;
    }
}
