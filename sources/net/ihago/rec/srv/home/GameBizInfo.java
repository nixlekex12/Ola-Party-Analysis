package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameBizInfo extends AndroidMessage<GameBizInfo, Builder> {
    public static final ProtoAdapter<GameBizInfo> ADAPTER = null;
    public static final Parcelable.Creator<GameBizInfo> CREATOR = null;
    public static final String DEFAULT_APPKEY = "";
    public static final String DEFAULT_BOTTOMCOLOR = "";
    public static final String DEFAULT_GAMECHANNEL = "";
    public static final String DEFAULT_GAMEID = "";
    public static final Integer DEFAULT_GAMEMODE = null;
    public static final Integer DEFAULT_GAMESHOWTYPE = null;
    public static final Integer DEFAULT_GAMETYPE = null;
    public static final Long DEFAULT_GRAY_MAX_UID = null;
    public static final Long DEFAULT_GRAY_MIN_UID = null;
    public static final Boolean DEFAULT_IS_GRAY = null;
    public static final Boolean DEFAULT_NEEDGUIDE = null;
    public static final Integer DEFAULT_PLAYERCOUNT = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_STOP_TIME = null;
    public static final Integer DEFAULT_VERSIONLIMIT = null;
    public static final Integer DEFAULT_WINTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String appKey;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String bottomColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> descLangMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String gameChannel;

    @WireField(adapter = "net.ihago.rec.srv.home.GameGoldConfig#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final Map<String, GameGoldConfig> gameGoldConfigLang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gameId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer gameMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 18)
    public final Integer gameShowType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer gameType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Long gray_max_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Long gray_min_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> iconLangUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final Map<String, String> imBannerUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final Map<String, String> imIconUrlLangMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Map<Integer, String> indieMods;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Boolean is_gray;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> lang;

    @WireField(adapter = "net.ihago.rec.srv.home.GameBizInfoMultiModInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final Map<String, GameBizInfoMultiModInfo> multiModeInfoMultiLang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> nameLangMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean needGuide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer playerCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final Map<String, String> squareImgMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.HMS_IS_SPOOF)
    public final Long stop_time;

    @WireField(adapter = "net.ihago.rec.srv.home.TagInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final Map<String, TagInfo> tagInfoMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, String> unitLangMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 23)
    public final Integer versionLimit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer winType;

    public static final class Builder extends Message.Builder<GameBizInfo, Builder> {
        public String appKey;
        public String bottomColor;
        public Map<String, String> descLangMap;
        public String gameChannel;
        public Map<String, GameGoldConfig> gameGoldConfigLang;
        public String gameId;
        public int gameMode;
        public int gameShowType;
        public int gameType;
        public long gray_max_uid;
        public long gray_min_uid;
        public Map<String, String> iconLangUrl;
        public Map<String, String> imBannerUrl;
        public Map<String, String> imIconUrlLangMap;
        public Map<Integer, String> indieMods;
        public boolean is_gray;
        public List<String> lang;
        public Map<String, GameBizInfoMultiModInfo> multiModeInfoMultiLang;
        public Map<String, String> nameLangMap;
        public boolean needGuide;
        public int playerCount;
        public Map<String, String> squareImgMap;
        public long start_time;
        public int status;
        public long stop_time;
        public Map<String, TagInfo> tagInfoMap;
        public Map<String, String> unitLangMap;
        public int versionLimit;
        public int winType;

        public Builder() {
            this.lang = Internal.newMutableList();
            this.nameLangMap = Internal.newMutableMap();
            this.descLangMap = Internal.newMutableMap();
            this.iconLangUrl = Internal.newMutableMap();
            this.unitLangMap = Internal.newMutableMap();
            this.imIconUrlLangMap = Internal.newMutableMap();
            this.imBannerUrl = Internal.newMutableMap();
            this.indieMods = Internal.newMutableMap();
            this.multiModeInfoMultiLang = Internal.newMutableMap();
            this.gameGoldConfigLang = Internal.newMutableMap();
            this.squareImgMap = Internal.newMutableMap();
            this.tagInfoMap = Internal.newMutableMap();
        }

        public Builder appKey(String r1) {
            this.appKey = r1;
            return this;
        }

        public Builder bottomColor(String r1) {
            this.bottomColor = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameBizInfo build() {
            return new GameBizInfo(this, super.buildUnknownFields());
        }

        public Builder descLangMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.descLangMap = r1;
            return this;
        }

        public Builder gameChannel(String r1) {
            this.gameChannel = r1;
            return this;
        }

        public Builder gameGoldConfigLang(Map<String, GameGoldConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.gameGoldConfigLang = r1;
            return this;
        }

        public Builder gameId(String r1) {
            this.gameId = r1;
            return this;
        }

        public Builder gameMode(Integer r1) {
            this.gameMode = r1.intValue();
            return this;
        }

        public Builder gameShowType(Integer r1) {
            this.gameShowType = r1.intValue();
            return this;
        }

        public Builder gameType(Integer r1) {
            this.gameType = r1.intValue();
            return this;
        }

        public Builder gray_max_uid(Long r3) {
            this.gray_max_uid = r3.longValue();
            return this;
        }

        public Builder gray_min_uid(Long r3) {
            this.gray_min_uid = r3.longValue();
            return this;
        }

        public Builder iconLangUrl(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.iconLangUrl = r1;
            return this;
        }

        public Builder imBannerUrl(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.imBannerUrl = r1;
            return this;
        }

        public Builder imIconUrlLangMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.imIconUrlLangMap = r1;
            return this;
        }

        public Builder indieMods(Map<Integer, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.indieMods = r1;
            return this;
        }

        public Builder is_gray(Boolean r1) {
            this.is_gray = r1.booleanValue();
            return this;
        }

        public Builder lang(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.lang = r1;
            return this;
        }

        public Builder multiModeInfoMultiLang(Map<String, GameBizInfoMultiModInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.multiModeInfoMultiLang = r1;
            return this;
        }

        public Builder nameLangMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.nameLangMap = r1;
            return this;
        }

        public Builder needGuide(Boolean r1) {
            this.needGuide = r1.booleanValue();
            return this;
        }

        public Builder playerCount(Integer r1) {
            this.playerCount = r1.intValue();
            return this;
        }

        public Builder squareImgMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.squareImgMap = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder stop_time(Long r3) {
            this.stop_time = r3.longValue();
            return this;
        }

        public Builder tagInfoMap(Map<String, TagInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.tagInfoMap = r1;
            return this;
        }

        public Builder unitLangMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.unitLangMap = r1;
            return this;
        }

        public Builder versionLimit(Integer r1) {
            this.versionLimit = r1.intValue();
            return this;
        }

        public Builder winType(Integer r1) {
            this.winType = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameBizInfo> r0 = ProtoAdapter.newMessageAdapter(GameBizInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAMETYPE = 0;
        DEFAULT_GAMEMODE = 0;
        DEFAULT_PLAYERCOUNT = 0;
        DEFAULT_WINTYPE = 0;
        DEFAULT_GAMESHOWTYPE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_NEEDGUIDE = r1;
        DEFAULT_STATUS = 0;
        DEFAULT_VERSIONLIMIT = 0;
        DEFAULT_GRAY_MIN_UID = 0L;
        DEFAULT_GRAY_MAX_UID = 0L;
        DEFAULT_IS_GRAY = r1;
        DEFAULT_START_TIME = 0L;
        DEFAULT_STOP_TIME = 0L;
    }

    public GameBizInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gameId = r3.gameId;
        this.lang = Internal.immutableCopyOf("lang", r3.lang);
        this.nameLangMap = Internal.immutableCopyOf("nameLangMap", r3.nameLangMap);
        this.descLangMap = Internal.immutableCopyOf("descLangMap", r3.descLangMap);
        this.iconLangUrl = Internal.immutableCopyOf("iconLangUrl", r3.iconLangUrl);
        this.gameChannel = r3.gameChannel;
        this.appKey = r3.appKey;
        this.gameType = Integer.valueOf(r3.gameType);
        this.gameMode = Integer.valueOf(r3.gameMode);
        this.playerCount = Integer.valueOf(r3.playerCount);
        this.winType = Integer.valueOf(r3.winType);
        this.unitLangMap = Internal.immutableCopyOf("unitLangMap", r3.unitLangMap);
        this.imIconUrlLangMap = Internal.immutableCopyOf("imIconUrlLangMap", r3.imIconUrlLangMap);
        this.imBannerUrl = Internal.immutableCopyOf("imBannerUrl", r3.imBannerUrl);
        this.indieMods = Internal.immutableCopyOf("indieMods", r3.indieMods);
        this.multiModeInfoMultiLang = Internal.immutableCopyOf("multiModeInfoMultiLang", r3.multiModeInfoMultiLang);
        this.gameGoldConfigLang = Internal.immutableCopyOf("gameGoldConfigLang", r3.gameGoldConfigLang);
        this.gameShowType = Integer.valueOf(r3.gameShowType);
        this.bottomColor = r3.bottomColor;
        this.squareImgMap = Internal.immutableCopyOf("squareImgMap", r3.squareImgMap);
        this.needGuide = Boolean.valueOf(r3.needGuide);
        this.status = Integer.valueOf(r3.status);
        this.versionLimit = Integer.valueOf(r3.versionLimit);
        this.tagInfoMap = Internal.immutableCopyOf("tagInfoMap", r3.tagInfoMap);
        this.gray_min_uid = Long.valueOf(r3.gray_min_uid);
        this.gray_max_uid = Long.valueOf(r3.gray_max_uid);
        this.is_gray = Boolean.valueOf(r3.is_gray);
        this.start_time = Long.valueOf(r3.start_time);
        this.stop_time = Long.valueOf(r3.stop_time);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameBizInfo) == true) goto L8;
        return false;
    L8:
        GameBizInfo r6 = (GameBizInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L69:
        return false;
    L11:
        if (Internal.equals(this.gameId, r6.gameId) == false) goto L69;
        if (this.lang.equals(r6.lang) == false) goto L69;
        if (this.nameLangMap.equals(r6.nameLangMap) == false) goto L69;
        if (this.descLangMap.equals(r6.descLangMap) == false) goto L69;
        if (this.iconLangUrl.equals(r6.iconLangUrl) == false) goto L69;
        if (Internal.equals(this.gameChannel, r6.gameChannel) == false) goto L69;
        if (Internal.equals(this.appKey, r6.appKey) == false) goto L69;
        if (Internal.equals(this.gameType, r6.gameType) == false) goto L69;
        if (Internal.equals(this.gameMode, r6.gameMode) == false) goto L69;
        if (Internal.equals(this.playerCount, r6.playerCount) == false) goto L69;
        if (Internal.equals(this.winType, r6.winType) == false) goto L69;
        if (this.unitLangMap.equals(r6.unitLangMap) == false) goto L69;
        if (this.imIconUrlLangMap.equals(r6.imIconUrlLangMap) == false) goto L69;
        if (this.imBannerUrl.equals(r6.imBannerUrl) == false) goto L69;
        if (this.indieMods.equals(r6.indieMods) == false) goto L69;
        if (this.multiModeInfoMultiLang.equals(r6.multiModeInfoMultiLang) == false) goto L69;
        if (this.gameGoldConfigLang.equals(r6.gameGoldConfigLang) == false) goto L69;
        if (Internal.equals(this.gameShowType, r6.gameShowType) == false) goto L69;
        if (Internal.equals(this.bottomColor, r6.bottomColor) == false) goto L69;
        if (this.squareImgMap.equals(r6.squareImgMap) == false) goto L69;
        if (Internal.equals(this.needGuide, r6.needGuide) == false) goto L69;
        if (Internal.equals(this.status, r6.status) == false) goto L69;
        if (Internal.equals(this.versionLimit, r6.versionLimit) == false) goto L69;
        if (this.tagInfoMap.equals(r6.tagInfoMap) == false) goto L69;
        if (Internal.equals(this.gray_min_uid, r6.gray_min_uid) == false) goto L69;
        if (Internal.equals(this.gray_max_uid, r6.gray_max_uid) == false) goto L69;
        if (Internal.equals(this.is_gray, r6.is_gray) == false) goto L69;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L69;
        if (Internal.equals(this.stop_time, r6.stop_time) == false) goto L69;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gameId;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((((r1 + r4) * 37) + this.lang.hashCode()) * 37) + this.nameLangMap.hashCode()) * 37) + this.descLangMap.hashCode()) * 37) + this.iconLangUrl.hashCode()) * 37;
        String r6 = this.gameChannel;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.appKey;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.gameType;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.gameMode;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.playerCount;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.winType;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((((((((((((r20 + r22) * 37) + this.unitLangMap.hashCode()) * 37) + this.imIconUrlLangMap.hashCode()) * 37) + this.imBannerUrl.hashCode()) * 37) + this.indieMods.hashCode()) * 37) + this.multiModeInfoMultiLang.hashCode()) * 37) + this.gameGoldConfigLang.hashCode()) * 37;
        Integer r24 = this.gameShowType;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.bottomColor;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.squareImgMap.hashCode()) * 37;
        Boolean r30 = this.needGuide;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.status;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.versionLimit;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (((r35 + r37) * 37) + this.tagInfoMap.hashCode()) * 37;
        Long r39 = this.gray_min_uid;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.gray_max_uid;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Boolean r45 = this.is_gray;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.start_time;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.stop_time;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = r50 + r3;
        this.hashCode = r52;
        return r52;
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L73:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gameId = this.gameId;
        r0.lang = Internal.copyOf(this.lang);
        r0.nameLangMap = Internal.copyOf(this.nameLangMap);
        r0.descLangMap = Internal.copyOf(this.descLangMap);
        r0.iconLangUrl = Internal.copyOf(this.iconLangUrl);
        r0.gameChannel = this.gameChannel;
        r0.appKey = this.appKey;
        r0.gameType = this.gameType.intValue();
        r0.gameMode = this.gameMode.intValue();
        r0.playerCount = this.playerCount.intValue();
        r0.winType = this.winType.intValue();
        r0.unitLangMap = Internal.copyOf(this.unitLangMap);
        r0.imIconUrlLangMap = Internal.copyOf(this.imIconUrlLangMap);
        r0.imBannerUrl = Internal.copyOf(this.imBannerUrl);
        r0.indieMods = Internal.copyOf(this.indieMods);
        r0.multiModeInfoMultiLang = Internal.copyOf(this.multiModeInfoMultiLang);
        r0.gameGoldConfigLang = Internal.copyOf(this.gameGoldConfigLang);
        r0.gameShowType = this.gameShowType.intValue();
        r0.bottomColor = this.bottomColor;
        r0.squareImgMap = Internal.copyOf(this.squareImgMap);
        r0.needGuide = this.needGuide.booleanValue();
        r0.status = this.status.intValue();
        r0.versionLimit = this.versionLimit.intValue();
        r0.tagInfoMap = Internal.copyOf(this.tagInfoMap);
        r0.gray_min_uid = this.gray_min_uid.longValue();
        r0.gray_max_uid = this.gray_max_uid.longValue();
        r0.is_gray = this.is_gray.booleanValue();
        r0.start_time = this.start_time.longValue();
        r0.stop_time = this.stop_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
