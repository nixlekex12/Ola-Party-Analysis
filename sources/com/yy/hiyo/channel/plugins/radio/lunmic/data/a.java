package com.yy.hiyo.channel.plugins.radio.lunmic.data;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.plugins.radio.lunmic.service.AnchorScheduleUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    private final LinkedHashMap<d, List<AnchorScheduleInfo>> a;

    public a(int r8, @NotNull List<AnchorScheduleInfo> r9) {
        Intrinsics.checkNotNullParameter(r9, "allList");
        this.a = new LinkedHashMap();
        long r0 = AnchorScheduleUtils.a.a(System.currentTimeMillis());
        int r3 = 0;
    L3:
        if (r3 >= r8) goto L5;
        this.a.put(new d(r0), new ArrayList());
        r0 = AnchorScheduleUtils.a.m(r0 * ((long) 1000));
        r3 = r3 + 1;
        goto L3
    L5:
        Iterator<T> r10 = r9.iterator();
    L7:
        if (r10.hasNext() == false) goto L15;
        AnchorScheduleInfo r1 = (AnchorScheduleInfo) r10.next();
        List<AnchorScheduleInfo> r2 = this.a.get(r1.getScheduleDay());
        if (e0.n(r2) == false) goto L11;
        List<AnchorScheduleInfo> r4 = r2;
    L12:
        if (r4 != null) goto L13;
        m.d("AnchorScheduleData", "列表数据超出范围 limit: %d, info: %s", new Object[]{Integer.valueOf(r8), r1});
        goto L7
    L13:
        r4.add(r1);
        goto L7
    L11:
        r4 = null;
        goto L12
    }

    @NotNull
    public final Map<d, List<AnchorScheduleInfo>> a() {
        return this.a;
    }

    @Nullable
    public final List<AnchorScheduleInfo> b(long r3) {
        return this.a.get(d.d.a(r3));
    }
}
