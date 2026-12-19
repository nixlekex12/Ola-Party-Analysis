package com.yy.hiyo.share.hagoshare.data;

import android.os.Parcelable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface CardData extends Parcelable {
    @NotNull
    String getId();

    @NotNull
    String getInput();

    @NotNull
    String getInvitationCode();

    @NotNull
    String getSmallUrl();

    int getSource();

    @NotNull
    String getToChannelId();

    long getToUid();

    @NotNull
    String getType();

    void setId(@NotNull String r1);

    void setInput(@NotNull String r1);

    void setInvitationCode(@NotNull String r1);

    void setSmallUrl(@NotNull String r1);

    void setToChannelId(@NotNull String r1);

    void setToUid(long r1);
}
