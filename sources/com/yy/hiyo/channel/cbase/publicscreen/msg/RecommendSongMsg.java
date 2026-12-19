package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class RecommendSongMsg extends BaseImMsg implements d {

    @Nullable
    private CharSequence content;

    @Nullable
    private KTVMusicInfo info;

    public RecommendSongMsg() {
    }

    @Nullable
    public final CharSequence getContent() {
        return this.content;
    }

    @Nullable
    public final KTVMusicInfo getInfo() {
        return this.info;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final void setContent(@Nullable CharSequence r1) {
        this.content = r1;
    }

    public final void setInfo(@Nullable KTVMusicInfo r1) {
        this.info = r1;
    }
}
