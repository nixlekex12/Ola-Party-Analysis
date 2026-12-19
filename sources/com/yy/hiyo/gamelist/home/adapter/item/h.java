package com.yy.hiyo.gamelist.home.adapter.item;

import com.yy.base.event.kvo.KvoMethodAnnotation;

/* JADX INFO: loaded from: classes8.dex */
class h {
    private AItemData a;
    private a b;

    interface a {
        void a();

        void b(com.yy.appbase.common.event.a r1);
    }

    h(a r1) {
        this.b = r1;
    }

    void a(AItemData r2) {
        AItemData r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 == r2) goto L7;
        com.yy.base.event.kvo.a.e(r0, this);
    L7:
        if (this.a == r2) goto L10;
        this.a = r2;
        com.yy.base.event.kvo.a.c(r2, this);
        return;
    }

    @KvoMethodAnnotation(name = "mChangeFlag", sourceClass = AItemData.class, thread = 1)
    public void onItemDataChanged(com.yy.base.event.kvo.b r1) {
        if (r1.i() == false) goto L5;
        return;
    L5:
        a r2 = this.b;
        if (r2 == null) goto L9;
        r2.a();
        return;
    }

    @KvoMethodAnnotation(name = "mEvent", sourceClass = AItemData.class, thread = 1)
    public void onReceiveEvent(com.yy.base.event.kvo.b r2) {
        if (r2.i() == false) goto L5;
        return;
    L5:
        a r0 = this.b;
        if (r0 == null) goto L9;
        r0.b((com.yy.appbase.common.event.a) r2.o());
        return;
    }
}
