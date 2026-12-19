package com.yy.hiyo.wallet.base.revenue.redpacket.room.bean;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    private final com.yy.hiyo.wallet.base.revenue.redpacket.room.a a;
    private final String b;
    private Map<String, Object> c;

    public d(@NonNull String r1, @NonNull com.yy.hiyo.wallet.base.revenue.redpacket.room.a r2) {
        this.a = r2;
        this.b = r1;
        a();
    }

    private void a() {
        if (this.a == null) goto L10;
        if (TextUtils.isEmpty(this.b) == true) goto L8;
        return;
    L8:
        throw new IllegalArgumentException("red packet room can not be empty");
    L10:
        throw new IllegalArgumentException("red packet behavior can not be null");
    }

    @NonNull
    public com.yy.hiyo.wallet.base.revenue.redpacket.room.a b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String toString() {
        return "RedPacketParam{mBehavior=" + this.a.hashCode() + ", mRoomId='" + this.b + "', extend=" + this.c + '}';
    }
}
