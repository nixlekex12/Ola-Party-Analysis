package com.yy.hiyo.channel.plugins.multivideo.view;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements q {

    @Nullable
    private final com.yy.hiyo.voice.base.channelvoice.b a;

    public w(@Nullable com.yy.hiyo.voice.base.channelvoice.b r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.q
    public void a(long r2) {
        com.yy.hiyo.voice.base.channelvoice.b r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }
}
