package com.yy.hiyo.teamup.list.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.teamupmatch.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class TeamUpPlayerBean {
    private long age;

    @NotNull
    private String avatar;

    @NotNull
    private String city;

    @Nullable
    private GameInfo gameInfo;

    @NotNull
    private String gid;
    private boolean isOnline;

    @NotNull
    private String nickname;

    @NotNull
    private String rankTitle;
    private int recentPlayTime;
    private int recentReservedCount;
    private long sex;
    private long uid;

    public TeamUpPlayerBean() {
        this.avatar = "";
        this.nickname = "";
        this.gid = "";
        this.rankTitle = "";
        this.city = "";
    }

    public final long getAge() {
        return this.age;
    }

    @NotNull
    public final String getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final GameInfo getGameInfo() {
        return this.gameInfo;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final String getNickname() {
        return this.nickname;
    }

    @NotNull
    public final String getRankTitle() {
        return this.rankTitle;
    }

    public final int getRecentPlayTime() {
        return this.recentPlayTime;
    }

    public final int getRecentReservedCount() {
        return this.recentReservedCount;
    }

    public final long getSex() {
        return this.sex;
    }

    public final long getUid() {
        return this.uid;
    }

    public final boolean isOnline() {
        return this.isOnline;
    }

    public final void setAge(long r1) {
        this.age = r1;
    }

    public final void setAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.avatar = r2;
    }

    public final void setCity(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.city = r2;
    }

    public final void setGameInfo(@Nullable GameInfo r1) {
        this.gameInfo = r1;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setNickname(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.nickname = r2;
    }

    public final void setOnline(boolean r1) {
        this.isOnline = r1;
    }

    public final void setRankTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.rankTitle = r2;
    }

    public final void setRecentPlayTime(int r1) {
        this.recentPlayTime = r1;
    }

    public final void setRecentReservedCount(int r1) {
        this.recentReservedCount = r1;
    }

    public final void setSex(long r1) {
        this.sex = r1;
    }

    public final void setUid(long r1) {
        this.uid = r1;
    }
}
