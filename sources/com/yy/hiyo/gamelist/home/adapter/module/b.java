package com.yy.hiyo.gamelist.home.adapter.module;

import android.view.View;
import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b<T extends AModuleData> extends com.yy.hiyo.gamelist.home.adapter.item.b<T> {
    private ModuleContainer f;

    public b(@NonNull ModuleContainer r2) {
        super(r2);
        this.f = r2;
        r2.setMoreClickListener(new a(this));
    }

    public static /* synthetic */ Void I(b r0, View r1, Boolean r2) {
        return r0.K(r1, r2);
    }

    private /* synthetic */ Void K(View r2, Boolean r3) {
        T r4 = w();
        if (r4 != null) goto L5;
        m.d("AModuleViewHolder", "mItemData is null", new Object[0]);
        return null;
    L5:
        if (r3.booleanValue() == false) goto L7;
        String r5 = "2";
    L8:
        r4.moreLocation = r5;
        C(r4);
        return null;
    L7:
        r5 = "1";
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void A(AItemData r1) {
        L((AModuleData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected /* bridge */ /* synthetic */ void D(AItemData r1) {
        M((AModuleData) r1);
    }

    public ModuleContainer J() {
        return this.f;
    }

    protected void L(T r2) {
        super.A(r2);
        this.f.k0(r2);
    }

    protected void M(T r1) {
        super.D(r1);
        this.f.E0();
        this.f.B0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void e() {
        super.e();
        if ((this instanceof e) == false) goto L6;
        com.yy.hiyo.gamelist.home.adapter.g.a((e) this);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.gamelist.home.adapter.item.b, com.yy.hiyo.gamelist.home.adapter.d
    public void h() {
        super.e();
        if ((this instanceof e) == false) goto L6;
        com.yy.hiyo.gamelist.home.adapter.g.b((e) this);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    protected boolean x() {
        return true;
    }
}
