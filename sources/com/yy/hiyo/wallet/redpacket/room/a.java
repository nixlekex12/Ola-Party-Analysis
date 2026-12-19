package com.yy.hiyo.wallet.redpacket.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.wallet.base.q;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.b;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import com.yy.hiyo.wallet.redpacket.room.handler.e;

/* JADX INFO: loaded from: classes9.dex */
public class a implements q {
    private e a;

    public a() {
        this.a = new e();
    }

    @Override // com.yy.hiyo.wallet.base.q
    @Nullable
    public b Cm(String r2) {
        return this.a.d(r2);
    }

    @Override // com.yy.hiyo.wallet.base.q
    public b vG(@NonNull d r2) {
        return this.a.c(r2);
    }
}
