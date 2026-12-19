package com.yy.hiyo.emotion.base.hotemoji;

import java.util.List;
import net.ihago.im.srv.emoji.HotEmoji;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public String a;
    public int b;
    public String c;
    public String d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public String j;
    public List<String> k;

    public a() {
    }

    public static a a(HotEmoji r3) {
        a r0 = new a();
        r0.a = r3.favorID;
        r0.b = r3.source.intValue();
        r0.c = r3.url;
        r0.d = r3.name;
        r0.e = r3.width.intValue();
        r0.f = r3.height.intValue();
        r0.g = r3.favorSize.intValue();
        r0.h = r3.rank.intValue();
        r0.i = r3.creator.longValue();
        r0.j = r3.createTime;
        r0.k = r3.tags;
        return r0;
    }
}
