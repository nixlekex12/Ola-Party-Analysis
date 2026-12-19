package com.yy.hiyo.im.session.recommend;

import com.yy.appbase.unifyconfig.config.e6;
import net.ihago.room.api.rrec.ImRecomType;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements d {
    public f() {
    }

    private final boolean d() {
        if (e6.d.a() == true) goto L5;
    L11:
        return false;
    L5:
        if (c() == true) goto L11;
        a r0 = a.a;
        if (r0.e(19) == false) goto L9;
    L10:
        return true;
    L9:
        if (r0.f() == false) goto L11;
        goto L10
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public boolean a() {
        return d();
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public void b() {
        d.a.a(this);
    }

    public boolean c() {
        return d.a.b(this);
    }

    @Override // com.yy.hiyo.im.session.recommend.d
    public int getType() {
        return ImRecomType.IM_RECOM_TYPE_3D.getValue();
    }
}
