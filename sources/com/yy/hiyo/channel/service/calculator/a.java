package com.yy.hiyo.channel.service.calculator;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.service.g;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.proto.RoomPluginType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.yy.hiyo.channel.service.a implements g {

    @NotNull
    private Map<Long, com.yy.hiyo.channel.base.bean.g> d;
    private boolean f;
    private boolean g;
    private long h;

    public a(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r3);
        this.d = new LinkedHashMap();
        this.h = 1;
    }

    @Override // com.yy.hiyo.channel.base.service.g
    @Nullable
    public com.yy.hiyo.channel.base.bean.g Sc(long r4) {
        Map<Long, com.yy.hiyo.channel.base.bean.g> r0 = this.d;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.containsKey(Long.valueOf(r4)) == true) goto L9;
        return null;
    L9:
        return this.d.get(Long.valueOf(r4));
    }

    @Override // com.yy.hiyo.channel.base.service.g
    public void W4(boolean r3, int r4) {
        com.yy.hiyo.plugintools.base.a r0 = (com.yy.hiyo.plugintools.base.a) ServiceManagerProxy.getService(com.yy.hiyo.plugintools.base.a.class);
        int r1 = RoomPluginType.RPT_COUNTER.getValue();
        if (r3 == false) goto L5;
        r0.iG(r1);
    L6:
        this.f = r3;
        this.h = com.yy.hiyo.channel.base.bean.g.o.a(r4, r3);
        return;
    L5:
        r0.fm(r1);
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.g
    public boolean Xb() {
        return this.g;
    }

    @Override // com.yy.hiyo.channel.base.service.g
    public void Z9() {
        Map<Long, com.yy.hiyo.channel.base.bean.g> r0 = this.d;
        if (r0 == null) goto L6;
        r0.clear();
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.g
    public boolean d0() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.base.service.g
    public void i9(@NotNull ArrayList<com.yy.hiyo.channel.base.bean.g> r5) {
        Intrinsics.checkNotNullParameter(r5, "charmList");
        Iterator<com.yy.hiyo.channel.base.bean.g> r6 = r5.iterator();
        Intrinsics.checkNotNullExpressionValue(r6, "charmList.iterator()");
    L4:
        if (r6.hasNext() == false) goto L6;
        com.yy.hiyo.channel.base.bean.g r0 = r6.next();
        Map<Long, com.yy.hiyo.channel.base.bean.g> r1 = this.d;
        Long r2 = Long.valueOf(r0.e());
        Intrinsics.checkNotNullExpressionValue(r0, "charmItemValue");
        r1.put(r2, r0);
        goto L4
    }

    @Override // com.yy.hiyo.channel.base.service.g
    public long kb() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.base.service.g
    public void setHatOpen(boolean r1) {
        this.g = r1;
    }
}
