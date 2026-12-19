package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameChannelImgMsg extends BaseImMsg {

    @Nullable
    private a contentData;
    private boolean downloading;
    private boolean expired;

    public GameChannelImgMsg() {
    }

    public GameChannelImgMsg(@Nullable BaseImMsg r1) {
        super(r1);
    }

    @Nullable
    public final a getContentData() {
        return this.contentData;
    }

    public final boolean getDownloading() {
        return this.downloading;
    }

    public final boolean getExpired() {
        return this.expired;
    }

    public final void setContentData(@Nullable a r1) {
        this.contentData = r1;
    }

    public final void setDownloading(boolean r1) {
        this.downloading = r1;
    }

    public final void setExpired(boolean r1) {
        this.expired = r1;
    }
}
