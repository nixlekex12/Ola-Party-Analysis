package com.yy.hiyo.channel.base.bean;

import androidx.annotation.Nullable;
import com.yy.hiyo.channel.base.ChannelDefine;

/* JADX INFO: loaded from: classes6.dex */
public class v0 {
    private long a;

    @Nullable
    private byte[] b;

    public v0() {
    }

    public static v0 c(byte[] r1, long r2) {
        v0 r0 = new v0();
        r0.a = r2;
        r0.b = r1;
        return r0;
    }

    public long a() {
        return this.a;
    }

    @Nullable
    public byte[] b() {
        return this.b;
    }

    public String toString() {
        if (ChannelDefine.a == false) goto L6;
        return "";
    L6:
        StringBuilder r0 = new StringBuilder();
        r0.append("MediaTokenInfo{expireAt='");
        r0.append(this.a);
        r0.append('\'');
        r0.append(", token='");
        byte[] r2 = this.b;
        if (r2 == null) goto L9;
        int r3 = r2.length;
    L10:
        r0.append(r3);
        r0.append('\'');
        r0.append('}');
        return r0.toString();
    L9:
        r3 = 0;
        goto L10
    }
}
