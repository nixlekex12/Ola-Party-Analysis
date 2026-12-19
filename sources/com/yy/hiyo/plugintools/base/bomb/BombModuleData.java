package com.yy.hiyo.plugintools.base.bomb;

import biz.UserInfo;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.plugintools.base.common.ToolSeatData;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.hitbymouth.NumberConfig;
import net.ihago.money.api.hitbymouth.WordConfig;
import net.ihago.money.api.hitbymouth.WordItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class BombModuleData extends e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "key_bomb_first_seat")
    private long firstSeatUid;

    @KvoFieldAnnotation(name = "key_bomb_group_text")
    @NotNull
    private String groupText;

    @KvoFieldAnnotation(name = "key_bomb_user")
    @Nullable
    private UserInfo hitUser;

    @KvoFieldAnnotation(name = "key_bomb_manger")
    private boolean isManager;

    @KvoFieldAnnotation(name = "key_my_rank")
    @NotNull
    private com.yy.hiyo.plugintools.base.bomb.a myRank;

    @KvoFieldAnnotation(name = "key_num_range_type")
    private int numRange;

    @KvoFieldAnnotation(name = "key_bomb_number")
    private long number;

    @KvoFieldAnnotation(name = "key_num_config")
    @Nullable
    private NumberConfig numberConfig;

    @KvoFieldAnnotation(name = "key_bomb_number_max")
    private long numberMax;

    @KvoFieldAnnotation(name = "key_bomb_number_min")
    private long numberMin;

    @KvoFieldAnnotation(name = "key_bomb_punishment")
    @NotNull
    private String punishment;

    @NotNull
    private String randomWord;

    @KvoFieldAnnotation(name = "key_rank_list")
    @NotNull
    private List<com.yy.hiyo.plugintools.base.bomb.a> rankList;

    @NotNull
    private final ToolSeatData seatData;
    private long selectIndex;

    @KvoFieldAnnotation(name = "key_select_seat_uid")
    private long selectUid;

    @KvoFieldAnnotation(name = "key_select_word_group")
    @Nullable
    private WordItem selectWord;

    @KvoFieldAnnotation(name = "key_bomb_status")
    private int status;

    @KvoFieldAnnotation(name = "key_temp_select_word_group")
    @Nullable
    private WordItem tempSelectWord;

    @KvoFieldAnnotation(name = "key_bomb_play_type")
    private int type;

    @KvoFieldAnnotation(name = "key_bomb_word")
    @NotNull
    private String word;

    @KvoFieldAnnotation(name = "key_word_config")
    @Nullable
    private WordConfig wordConfig;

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

    public BombModuleData() {
        this.status = STATUS.NONE.getValue();
        this.type = PLAYTYPE.NUM.getValue();
        this.firstSeatUid = -1;
        this.punishment = "";
        this.numberMin = -1;
        this.numberMax = -1;
        this.number = -1;
        this.groupText = "";
        this.word = "";
        this.randomWord = "";
        this.numRange = NumRange.INDEX0.getValue();
        this.selectIndex = -1;
        this.seatData = new ToolSeatData();
        this.rankList = r.m();
        this.myRank = new com.yy.hiyo.plugintools.base.bomb.a();
    }

    public final void clean() {
        setStatus(STATUS.NONE.getValue());
        setType(PLAYTYPE.NUM.getValue());
        setHitUser(null);
        setPunishment("");
        setNumberMin(-1);
        setNumberMax(-1);
        setNumber(-1);
        setSelectUid(0);
        setGroupText("");
        setManager(false);
        setWord("");
        setWordConfig(null);
        setNumberConfig(null);
        setSelectWord(null);
        this.randomWord = "";
        setTempSelectWord(null);
        setMyRank(new com.yy.hiyo.plugintools.base.bomb.a());
    }

    public final long getFirstSeatUid() {
        return this.firstSeatUid;
    }

    @NotNull
    public final String getGroupText() {
        return this.groupText;
    }

    @Nullable
    public final UserInfo getHitUser() {
        return this.hitUser;
    }

    @NotNull
    public final com.yy.hiyo.plugintools.base.bomb.a getMyRank() {
        return this.myRank;
    }

    public final int getNumRange() {
        return this.numRange;
    }

    public final long getNumber() {
        return this.number;
    }

    @Nullable
    public final NumberConfig getNumberConfig() {
        return this.numberConfig;
    }

    public final long getNumberMax() {
        return this.numberMax;
    }

    public final long getNumberMin() {
        return this.numberMin;
    }

    @NotNull
    public final String getPunishment() {
        return this.punishment;
    }

    @NotNull
    public final String getRandomWord() {
        return this.randomWord;
    }

    @NotNull
    public final List<com.yy.hiyo.plugintools.base.bomb.a> getRankList() {
        return this.rankList;
    }

    @NotNull
    public final ToolSeatData getSeatData() {
        return this.seatData;
    }

    public final long getSelectIndex() {
        return this.selectIndex;
    }

    public final long getSelectUid() {
        return this.selectUid;
    }

    @Nullable
    public final WordItem getSelectWord() {
        return this.selectWord;
    }

    public final int getStatus() {
        return this.status;
    }

    @Nullable
    public final WordItem getTempSelectWord() {
        return this.tempSelectWord;
    }

    public final int getType() {
        return this.type;
    }

    @NotNull
    public final String getWord() {
        return this.word;
    }

    @Nullable
    public final WordConfig getWordConfig() {
        return this.wordConfig;
    }

    public final boolean isManager() {
        return this.isManager;
    }

    public final void setFirstSeatUid(long r1) {
        setValue("key_bomb_first_seat", Long.valueOf(r1));
    }

    public final void setGroupText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_bomb_group_text", r2);
    }

    public final void setHitUser(@Nullable UserInfo r2) {
        setValue("key_bomb_user", r2);
    }

    public final void setManager(boolean r2) {
        setValue("key_bomb_manger", Boolean.valueOf(r2));
    }

    public final void setMyRank(@NotNull com.yy.hiyo.plugintools.base.bomb.a r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_my_rank", r2);
    }

    public final void setNumRange(int r2) {
        setValue("key_num_range_type", Integer.valueOf(r2));
    }

    public final void setNumber(long r1) {
        setValue("key_bomb_number", Long.valueOf(r1));
    }

    public final void setNumberConfig(@Nullable NumberConfig r2) {
        setValue("key_num_config", r2);
    }

    public final void setNumberMax(long r1) {
        setValue("key_bomb_number_max", Long.valueOf(r1));
    }

    public final void setNumberMin(long r1) {
        setValue("key_bomb_number_min", Long.valueOf(r1));
    }

    public final void setPunishment(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_bomb_punishment", r2);
    }

    public final void setRandomWord(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.randomWord = r2;
    }

    public final void setRankList(@NotNull List<com.yy.hiyo.plugintools.base.bomb.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_rank_list", r2);
    }

    public final void setSelectIndex(long r1) {
        this.selectIndex = r1;
    }

    public final void setSelectUid(long r1) {
        setValue("key_select_seat_uid", Long.valueOf(r1));
    }

    public final void setSelectWord(@Nullable WordItem r2) {
        setValue("key_select_word_group", r2);
    }

    public final void setStatus(int r2) {
        setValue("key_bomb_status", Integer.valueOf(r2));
    }

    public final void setTempSelectWord(@Nullable WordItem r2) {
        setValue("key_temp_select_word_group", r2);
    }

    public final void setType(int r2) {
        setValue("key_bomb_play_type", Integer.valueOf(r2));
    }

    public final void setWord(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("key_bomb_word", r2);
    }

    public final void setWordConfig(@Nullable WordConfig r2) {
        setValue("key_word_config", r2);
    }

    @NotNull
    public String toString() {
        return "status:" + this.status + ", type:" + this.type + ", numberMax:" + this.numberMax + ", numberMin:" + this.numberMin + ", groupText:" + this.groupText + ", word:" + this.word + ", isManager:" + this.isManager + " firstSeatUid ：" + this.firstSeatUid;
    }
}
