package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class KtvBbsMsg extends BaseImMsg {

    @Nullable
    private String mPostId;

    @Nullable
    private String mSongName;

    public KtvBbsMsg() {
        this.mSongName = "";
        this.mPostId = "";
    }

    public KtvBbsMsg(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, "imMsg");
        super(r2);
        this.mSongName = "";
        this.mPostId = "";
    }

    @Nullable
    public final String getPostId() {
        return this.mPostId;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    @Nullable
    public final String getSongName() {
        return this.mSongName;
    }

    public final void setPostId(@Nullable String r1) {
        this.mPostId = r1;
    }

    public final void setSongName(@Nullable String r1) {
        this.mSongName = r1;
    }
}
