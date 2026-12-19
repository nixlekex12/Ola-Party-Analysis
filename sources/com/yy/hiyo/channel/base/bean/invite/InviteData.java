package com.yy.hiyo.channel.base.bean.invite;

import androidx.annotation.Nullable;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.SameCityInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.g0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class InviteData {
    public Boolean A;
    public Boolean B;
    public d C;
    public String a;
    public int b;
    public String c;
    public String d;
    public String e;
    public long f;
    public long g;
    public long h;
    public b i;
    public e j;
    public boolean k;
    public SameCityInfo l;
    public String m;
    public boolean n;
    public int o;
    public g0 p;
    public int q;
    public int r;
    public String s;
    public String t;
    public List<Long> u;
    public int v;

    @Nullable
    public String w;

    @Nullable
    public String x;

    @Nullable
    public String y;
    public int z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RoomType {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SecondRoomType {
    }

    public InviteData() {
        this.d = "";
        this.e = "";
        this.s = "";
        this.t = "";
        this.u = Collections.emptyList();
        this.v = 0;
        this.w = "";
        this.x = "";
        this.y = "";
        this.C = new d();
    }

    public void a(int r3) {
        if (r3 != 14) goto L7;
        int r4 = 2;
    L5:
        this.q = r4;
        return;
    L7:
        if (r3 != 1) goto L10;
        r4 = 3;
        goto L5
    L10:
        if (r3 != 400) goto L12;
        r4 = 4;
        goto L5
    L12:
        this.q = 1;
    }

    public void b(ChannelPluginData r3) {
        int r0 = r3.mode;
        if (r0 != 11) goto L7;
        int r4 = 3;
    L5:
        this.r = r4;
        return;
    L7:
        if (r0 != 14) goto L13;
        if (r3.isVideoMode() == false) goto L11;
        r4 = 6;
        goto L5
    L11:
        r4 = 7;
        goto L5
    L13:
        if (r0 != 15) goto L16;
        r4 = 5;
        goto L5
    L16:
        if (ChannelDefine.e(r0) == false) goto L19;
        r4 = 2;
        goto L5
    L19:
        if (r3.mode != 13) goto L21;
        r4 = 4;
        goto L5
    L21:
        r4 = 1;
        goto L5
    }
}
