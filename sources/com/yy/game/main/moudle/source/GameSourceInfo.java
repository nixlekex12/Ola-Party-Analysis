package com.yy.game.main.moudle.source;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class GameSourceInfo extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;
    private final double fileSize;

    @NotNull
    private final String gid;

    @NotNull
    private final String iconUrl;

    @NotNull
    private final String name;

    @KvoFieldAnnotation(name = "playCount")
    private int playCount;
    private final long playStamp;

    @NotNull
    private final String playTime;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public GameSourceInfo(@NotNull String r2, @NotNull String r3, @NotNull String r4, long r5, @NotNull String r7, double r8, int r10) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "iconUrl");
        Intrinsics.checkNotNullParameter(r4, "name");
        Intrinsics.checkNotNullParameter(r7, "playTime");
        this.gid = r2;
        this.iconUrl = r3;
        this.name = r4;
        this.playStamp = r5;
        this.playTime = r7;
        this.fileSize = r8;
        this.playCount = r10;
    }

    public final double getFileSize() {
        return this.fileSize;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPlayCount() {
        return this.playCount;
    }

    public final long getPlayStamp() {
        return this.playStamp;
    }

    @NotNull
    public final String getPlayTime() {
        return this.playTime;
    }

    public final void setPlayCount(int r2) {
        setValue("playCount", Integer.valueOf(r2));
    }
}
