package com.yy.hiyo.channel.component.bigface;

import com.yy.base.utils.p1;
import net.ihago.room.api.bigemoji.EmojiPush;

/* JADX INFO: loaded from: classes6.dex */
public class g extends com.yy.hiyo.mvp.base.b<EmojiPush> {
    private String h;

    public g() {
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.room.api.bigemoji";
    }

    @Override // com.yy.hiyo.mvp.base.b
    protected /* bridge */ /* synthetic */ boolean i(EmojiPush r1) {
        return j(r1);
    }

    protected boolean j(EmojiPush r2) {
        return p1.k(this.h, r2.header.roomid);
    }

    public void k(String r1) {
        this.h = r1;
    }
}
