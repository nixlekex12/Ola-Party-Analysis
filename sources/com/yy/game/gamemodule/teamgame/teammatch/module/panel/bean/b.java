package com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean;

import biz.PluginInfo;

/* JADX INFO: loaded from: classes5.dex */
public class b extends a implements Comparable<b> {
    public f b;

    public b(f r1) {
        this.b = r1;
    }

    public boolean a() {
        f r0 = this.b;
        if (r0 == null) goto L9;
        PluginInfo r1 = r0.f;
        if (r1 == null) goto L9;
        if (r1.type.intValue() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    public int b(b r3) {
        if (r3 == null) goto L14;
        f r0 = r3.b;
        if (r0 == null) goto L16;
        f r1 = this.b;
        if (r1 != null) goto L8;
        return 0;
    L8:
        if (r0.f == null) goto L18;
        PluginInfo r2 = r1.f;
        if (r2 != null) goto L13;
        return 0;
    L13:
        return r2.type.intValue() - r3.b.f.type.intValue();
    L18:
        return 0;
    L16:
        return 0;
    L14:
        return 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(b r1) {
        return b(r1);
    }
}
