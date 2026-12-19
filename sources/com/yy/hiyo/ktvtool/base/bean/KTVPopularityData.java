package com.yy.hiyo.ktvtool.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.srv.popularity.PopLevelInfo;
import net.ihago.ktv.srv.popularity.RoomPopStageInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class KTVPopularityData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final HashMap<Long, PopLevelInfo> lastLevelInfo;

    @KvoFieldAnnotation(name = "kvo_levelDown")
    private int levelDownVersion;

    @NotNull
    private final HashMap<Long, PopLevelInfo> levelInfo;

    @KvoFieldAnnotation(name = "kvo_levelUp")
    @NotNull
    private i levelUpVersion;

    @KvoFieldAnnotation(name = "kvo_popLevelInfo")
    @Nullable
    private PopLevelInfo notifyLevelInfo;

    @KvoFieldAnnotation(name = "kvo_roomPopStageInfo")
    @Nullable
    private RoomPopStageInfo notifyStageInfo;

    @KvoFieldAnnotation(name = "kvo_singEnd")
    @NotNull
    private j singEndVersion;

    @NotNull
    private final HashMap<String, RoomPopStageInfo> stageInfo;

    @KvoFieldAnnotation(name = "kvo_stageUp")
    private int stageUpVersion;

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

    public KTVPopularityData() {
        this.stageInfo = new HashMap();
        this.levelInfo = new HashMap();
        this.lastLevelInfo = new HashMap();
        this.singEndVersion = new j();
        this.levelUpVersion = new i();
    }

    public final void clear() {
        this.stageInfo.clear();
        this.levelInfo.clear();
        this.lastLevelInfo.clear();
    }

    public final void clearStageInfoByUid(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "songId");
        String r3 = getStageInfoKey(r2, r4);
        if (this.stageInfo.containsKey(r3) == false) goto L6;
        this.stageInfo.remove(r3);
        return;
    }

    @NotNull
    public final HashMap<Long, PopLevelInfo> getLastLevelInfo() {
        return this.lastLevelInfo;
    }

    public final int getLevelDownVersion() {
        return this.levelDownVersion;
    }

    @NotNull
    public final HashMap<Long, PopLevelInfo> getLevelInfo() {
        return this.levelInfo;
    }

    @NotNull
    public final i getLevelUpVersion() {
        return this.levelUpVersion;
    }

    @Nullable
    public final PopLevelInfo getNotifyLevelInfo() {
        return this.notifyLevelInfo;
    }

    @Nullable
    public final RoomPopStageInfo getNotifyStageInfo() {
        return this.notifyStageInfo;
    }

    @NotNull
    public final j getSingEndVersion() {
        return this.singEndVersion;
    }

    @NotNull
    public final HashMap<String, RoomPopStageInfo> getStageInfo() {
        return this.stageInfo;
    }

    @NotNull
    public final String getStageInfoKey(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "songId");
        return r2 + '_' + r4;
    }

    public final int getStageUpVersion() {
        return this.stageUpVersion;
    }

    public final void putStageInfo(@NotNull RoomPopStageInfo r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        Long r0 = r5.uid;
        Intrinsics.checkNotNullExpressionValue(r0, "info.uid");
        long r1 = r0.longValue();
        String r2 = r5.song_id;
        Intrinsics.checkNotNullExpressionValue(r2, "info.song_id");
        String r3 = getStageInfoKey(r1, r2);
        this.stageInfo.put(r3, r5);
    }

    public final void setLevelDownVersion(int r1) {
        this.levelDownVersion = r1;
    }

    public final void setLevelUpVersion(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.levelUpVersion = r2;
    }

    public final void setNotifyLevelInfo(@Nullable PopLevelInfo r1) {
        this.notifyLevelInfo = r1;
    }

    public final void setNotifyStageInfo(@Nullable RoomPopStageInfo r1) {
        this.notifyStageInfo = r1;
    }

    public final void setSingEndVersion(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.singEndVersion = r2;
    }

    public final void setStageUpVersion(int r1) {
        this.stageUpVersion = r1;
    }
}
