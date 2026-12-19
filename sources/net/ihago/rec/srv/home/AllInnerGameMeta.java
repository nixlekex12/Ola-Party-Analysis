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
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class AllInnerGameMeta extends AndroidMessage<AllInnerGameMeta, Builder> {
    public static final ProtoAdapter<AllInnerGameMeta> ADAPTER = null;
    public static final Parcelable.Creator<AllInnerGameMeta> CREATOR = null;
    public static final String DEFAULT_APPKEY = "";
    public static final String DEFAULT_BOTTOMCOLOR = "";
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_GAMECHANNEL = "";
    public static final String DEFAULT_GAMEID = "";
    public static final Integer DEFAULT_GAMEMODE = null;
    public static final Integer DEFAULT_GAMESHOWTYPE = null;
    public static final Integer DEFAULT_GAMETYPE = null;
    public static final Boolean DEFAULT_GOLDCOINENABLE = null;
    public static final Integer DEFAULT_GOLDDAYENDTIME = null;
    public static final Integer DEFAULT_GOLDDAYSTARTTIME = null;
    public static final Long DEFAULT_GOLDENDTIME = null;
    public static final Long DEFAULT_GOLDGRAYCOUNT = null;
    public static final Long DEFAULT_GOLDGRAYMINUID = null;
    public static final Long DEFAULT_GOLDSTARTTIME = null;
    public static final Long DEFAULT_GRAY_MAX_UID = null;
    public static final Long DEFAULT_GRAY_MIN_UID = null;
    public static final String DEFAULT_ICONURL = "";
    public static final String DEFAULT_IMBANNERURL = "";
    public static final String DEFAULT_IMICONURL = "";
    public static final Boolean DEFAULT_IS_GRAY = null;
    public static final String DEFAULT_LANG = "";
    public static final String DEFAULT_NAME = "";
    public static final Boolean DEFAULT_NEEDGUIDE = null;
    public static final Integer DEFAULT_PLAYERCOUNT = null;
    public static final Long DEFAULT_RET = null;
    public static final String DEFAULT_SQUAREIMG = "";
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_STOP_TIME = null;
    public static final String DEFAULT_UNIT = "";
    public static final Integer DEFAULT_VERSIONLIMIT = null;
    public static final Integer DEFAULT_WINTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String appKey;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final String bottomColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String gameChannel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gameId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer gameMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Integer gameShowType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer gameType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 18)
    public final Boolean goldCoinEnable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer goldDayEndTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Integer goldDayStartTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long goldEndTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long goldGrayCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long goldGrayMinUid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long goldStartTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 34)
    public final Long gray_max_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 33)
    public final Long gray_min_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String iconUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String imBannerUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String imIconUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Map<Integer, String> indieMods;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 35)
    public final Boolean is_gray;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String lang;

    @WireField(adapter = "net.ihago.rec.srv.home.MultiModeInfo#ADAPTER", tag = 16)
    public final MultiModeInfo multiModeInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.HMS_IS_SPOOF)
    public final Boolean needGuide;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer playerCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ret;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final String squareImg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 36)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 37)
    public final Long stop_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 17)
    public final List<Integer> supportEntrances;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final Map<String, String> tagMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String unit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Integer versionLimit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer winType;

    public static final class Builder extends Message.Builder<AllInnerGameMeta, Builder> {
        public String appKey;
        public String bottomColor;
        public String desc;
        public String gameChannel;
        public String gameId;
        public int gameMode;
        public int gameShowType;
        public int gameType;
        public boolean goldCoinEnable;
        public int goldDayEndTime;
        public int goldDayStartTime;
        public long goldEndTime;
        public long goldGrayCount;
        public long goldGrayMinUid;
        public long goldStartTime;
        public long gray_max_uid;
        public long gray_min_uid;
        public String iconUrl;
        public String imBannerUrl;
        public String imIconUrl;
        public Map<Integer, String> indieMods;
        public boolean is_gray;
        public String lang;
        public MultiModeInfo multiModeInfo;
        public String name;
        public boolean needGuide;
        public int playerCount;
        public long ret;
        public String squareImg;
        public long start_time;
        public int status;
        public long stop_time;
        public List<Integer> supportEntrances;
        public Map<String, String> tagMap;
        public String unit;
        public int versionLimit;
        public int winType;

        public Builder() {
            this.indieMods = Internal.newMutableMap();
            this.supportEntrances = Internal.newMutableList();
            this.tagMap = Internal.newMutableMap();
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
        public AllInnerGameMeta build() {
            return new AllInnerGameMeta(this, super.buildUnknownFields());
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder gameChannel(String r1) {
            this.gameChannel = r1;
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

        public Builder goldCoinEnable(Boolean r1) {
            this.goldCoinEnable = r1.booleanValue();
            return this;
        }

        public Builder goldDayEndTime(Integer r1) {
            this.goldDayEndTime = r1.intValue();
            return this;
        }

        public Builder goldDayStartTime(Integer r1) {
            this.goldDayStartTime = r1.intValue();
            return this;
        }

        public Builder goldEndTime(Long r3) {
            this.goldEndTime = r3.longValue();
            return this;
        }

        public Builder goldGrayCount(Long r3) {
            this.goldGrayCount = r3.longValue();
            return this;
        }

        public Builder goldGrayMinUid(Long r3) {
            this.goldGrayMinUid = r3.longValue();
            return this;
        }

        public Builder goldStartTime(Long r3) {
            this.goldStartTime = r3.longValue();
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

        public Builder iconUrl(String r1) {
            this.iconUrl = r1;
            return this;
        }

        public Builder imBannerUrl(String r1) {
            this.imBannerUrl = r1;
            return this;
        }

        public Builder imIconUrl(String r1) {
            this.imIconUrl = r1;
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

        public Builder lang(String r1) {
            this.lang = r1;
            return this;
        }

        public Builder multiModeInfo(MultiModeInfo r1) {
            this.multiModeInfo = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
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

        public Builder ret(Long r3) {
            this.ret = r3.longValue();
            return this;
        }

        public Builder squareImg(String r1) {
            this.squareImg = r1;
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

        public Builder supportEntrances(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.supportEntrances = r1;
            return this;
        }

        public Builder tagMap(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tagMap = r1;
            return this;
        }

        public Builder unit(String r1) {
            this.unit = r1;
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
        ProtoAdapter<AllInnerGameMeta> r0 = ProtoAdapter.newMessageAdapter(AllInnerGameMeta.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RET = 0L;
        DEFAULT_GAMETYPE = 0;
        DEFAULT_GAMEMODE = 0;
        DEFAULT_PLAYERCOUNT = 0;
        DEFAULT_WINTYPE = 0;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_GOLDCOINENABLE = r2;
        DEFAULT_GOLDDAYSTARTTIME = 0;
        DEFAULT_GOLDDAYENDTIME = 0;
        DEFAULT_GOLDSTARTTIME = 0L;
        DEFAULT_GOLDENDTIME = 0L;
        DEFAULT_GOLDGRAYMINUID = 0L;
        DEFAULT_GOLDGRAYCOUNT = 0L;
        DEFAULT_GAMESHOWTYPE = 0;
        DEFAULT_NEEDGUIDE = r2;
        DEFAULT_STATUS = 0;
        DEFAULT_VERSIONLIMIT = 0;
        DEFAULT_GRAY_MIN_UID = 0L;
        DEFAULT_GRAY_MAX_UID = 0L;
        DEFAULT_IS_GRAY = r2;
        DEFAULT_START_TIME = 0L;
        DEFAULT_STOP_TIME = 0L;
    }

    public AllInnerGameMeta(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.ret = Long.valueOf(r3.ret);
        this.gameId = r3.gameId;
        this.lang = r3.lang;
        this.name = r3.name;
        this.iconUrl = r3.iconUrl;
        this.gameChannel = r3.gameChannel;
        this.appKey = r3.appKey;
        this.gameType = Integer.valueOf(r3.gameType);
        this.gameMode = Integer.valueOf(r3.gameMode);
        this.playerCount = Integer.valueOf(r3.playerCount);
        this.winType = Integer.valueOf(r3.winType);
        this.unit = r3.unit;
        this.imIconUrl = r3.imIconUrl;
        this.imBannerUrl = r3.imBannerUrl;
        this.indieMods = Internal.immutableCopyOf("indieMods", r3.indieMods);
        this.multiModeInfo = r3.multiModeInfo;
        this.supportEntrances = Internal.immutableCopyOf("supportEntrances", r3.supportEntrances);
        this.goldCoinEnable = Boolean.valueOf(r3.goldCoinEnable);
        this.goldDayStartTime = Integer.valueOf(r3.goldDayStartTime);
        this.goldDayEndTime = Integer.valueOf(r3.goldDayEndTime);
        this.goldStartTime = Long.valueOf(r3.goldStartTime);
        this.goldEndTime = Long.valueOf(r3.goldEndTime);
        this.goldGrayMinUid = Long.valueOf(r3.goldGrayMinUid);
        this.goldGrayCount = Long.valueOf(r3.goldGrayCount);
        this.gameShowType = Integer.valueOf(r3.gameShowType);
        this.bottomColor = r3.bottomColor;
        this.desc = r3.desc;
        this.squareImg = r3.squareImg;
        this.needGuide = Boolean.valueOf(r3.needGuide);
        this.status = Integer.valueOf(r3.status);
        this.versionLimit = Integer.valueOf(r3.versionLimit);
        this.tagMap = Internal.immutableCopyOf("tagMap", r3.tagMap);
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
        if ((r5 instanceof AllInnerGameMeta) == true) goto L8;
        return false;
    L8:
        AllInnerGameMeta r6 = (AllInnerGameMeta) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L85:
        return false;
    L11:
        if (Internal.equals(this.ret, r6.ret) == false) goto L85;
        if (Internal.equals(this.gameId, r6.gameId) == false) goto L85;
        if (Internal.equals(this.lang, r6.lang) == false) goto L85;
        if (Internal.equals(this.name, r6.name) == false) goto L85;
        if (Internal.equals(this.iconUrl, r6.iconUrl) == false) goto L85;
        if (Internal.equals(this.gameChannel, r6.gameChannel) == false) goto L85;
        if (Internal.equals(this.appKey, r6.appKey) == false) goto L85;
        if (Internal.equals(this.gameType, r6.gameType) == false) goto L85;
        if (Internal.equals(this.gameMode, r6.gameMode) == false) goto L85;
        if (Internal.equals(this.playerCount, r6.playerCount) == false) goto L85;
        if (Internal.equals(this.winType, r6.winType) == false) goto L85;
        if (Internal.equals(this.unit, r6.unit) == false) goto L85;
        if (Internal.equals(this.imIconUrl, r6.imIconUrl) == false) goto L85;
        if (Internal.equals(this.imBannerUrl, r6.imBannerUrl) == false) goto L85;
        if (this.indieMods.equals(r6.indieMods) == false) goto L85;
        if (Internal.equals(this.multiModeInfo, r6.multiModeInfo) == false) goto L85;
        if (this.supportEntrances.equals(r6.supportEntrances) == false) goto L85;
        if (Internal.equals(this.goldCoinEnable, r6.goldCoinEnable) == false) goto L85;
        if (Internal.equals(this.goldDayStartTime, r6.goldDayStartTime) == false) goto L85;
        if (Internal.equals(this.goldDayEndTime, r6.goldDayEndTime) == false) goto L85;
        if (Internal.equals(this.goldStartTime, r6.goldStartTime) == false) goto L85;
        if (Internal.equals(this.goldEndTime, r6.goldEndTime) == false) goto L85;
        if (Internal.equals(this.goldGrayMinUid, r6.goldGrayMinUid) == false) goto L85;
        if (Internal.equals(this.goldGrayCount, r6.goldGrayCount) == false) goto L85;
        if (Internal.equals(this.gameShowType, r6.gameShowType) == false) goto L85;
        if (Internal.equals(this.bottomColor, r6.bottomColor) == false) goto L85;
        if (Internal.equals(this.desc, r6.desc) == false) goto L85;
        if (Internal.equals(this.squareImg, r6.squareImg) == false) goto L85;
        if (Internal.equals(this.needGuide, r6.needGuide) == false) goto L85;
        if (Internal.equals(this.status, r6.status) == false) goto L85;
        if (Internal.equals(this.versionLimit, r6.versionLimit) == false) goto L85;
        if (this.tagMap.equals(r6.tagMap) == false) goto L85;
        if (Internal.equals(this.gray_min_uid, r6.gray_min_uid) == false) goto L85;
        if (Internal.equals(this.gray_max_uid, r6.gray_max_uid) == false) goto L85;
        if (Internal.equals(this.is_gray, r6.is_gray) == false) goto L85;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L85;
        if (Internal.equals(this.stop_time, r6.stop_time) == false) goto L85;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L141;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ret;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gameId;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.lang;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.iconUrl;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.gameChannel;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.appKey;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.gameType;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.gameMode;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.playerCount;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.winType;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.unit;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.imIconUrl;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.imBannerUrl;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (((r41 + r43) * 37) + this.indieMods.hashCode()) * 37;
        MultiModeInfo r45 = this.multiModeInfo;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (((r44 + r46) * 37) + this.supportEntrances.hashCode()) * 37;
        Boolean r48 = this.goldCoinEnable;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Integer r51 = this.goldDayStartTime;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Integer r54 = this.goldDayEndTime;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Long r57 = this.goldStartTime;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Long r60 = this.goldEndTime;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Long r63 = this.goldGrayMinUid;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Long r66 = this.goldGrayCount;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Integer r69 = this.gameShowType;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        String r72 = this.bottomColor;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        String r75 = this.desc;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        String r78 = this.squareImg;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        Boolean r81 = this.needGuide;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        Integer r84 = this.status;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        Integer r87 = this.versionLimit;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (((r86 + r88) * 37) + this.tagMap.hashCode()) * 37;
        Long r90 = this.gray_min_uid;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        Long r93 = this.gray_max_uid;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (r92 + r94) * 37;
        Boolean r96 = this.is_gray;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        Long r99 = this.start_time;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        Long r102 = this.stop_time;
        if (r102 == null) goto L139;
        r3 = r102.hashCode();
    L139:
        int r103 = r101 + r3;
        this.hashCode = r103;
        return r103;
    L135:
        r100 = 0;
        goto L136
    L131:
        r97 = 0;
        goto L132
    L127:
        r94 = 0;
        goto L128
    L123:
        r91 = 0;
        goto L124
    L119:
        r88 = 0;
        goto L120
    L115:
        r85 = 0;
        goto L116
    L111:
        r82 = 0;
        goto L112
    L107:
        r79 = 0;
        goto L108
    L103:
        r76 = 0;
        goto L104
    L99:
        r73 = 0;
        goto L100
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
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
    L141:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.ret = this.ret.longValue();
        r0.gameId = this.gameId;
        r0.lang = this.lang;
        r0.name = this.name;
        r0.iconUrl = this.iconUrl;
        r0.gameChannel = this.gameChannel;
        r0.appKey = this.appKey;
        r0.gameType = this.gameType.intValue();
        r0.gameMode = this.gameMode.intValue();
        r0.playerCount = this.playerCount.intValue();
        r0.winType = this.winType.intValue();
        r0.unit = this.unit;
        r0.imIconUrl = this.imIconUrl;
        r0.imBannerUrl = this.imBannerUrl;
        r0.indieMods = Internal.copyOf(this.indieMods);
        r0.multiModeInfo = this.multiModeInfo;
        r0.supportEntrances = Internal.copyOf(this.supportEntrances);
        r0.goldCoinEnable = this.goldCoinEnable.booleanValue();
        r0.goldDayStartTime = this.goldDayStartTime.intValue();
        r0.goldDayEndTime = this.goldDayEndTime.intValue();
        r0.goldStartTime = this.goldStartTime.longValue();
        r0.goldEndTime = this.goldEndTime.longValue();
        r0.goldGrayMinUid = this.goldGrayMinUid.longValue();
        r0.goldGrayCount = this.goldGrayCount.longValue();
        r0.gameShowType = this.gameShowType.intValue();
        r0.bottomColor = this.bottomColor;
        r0.desc = this.desc;
        r0.squareImg = this.squareImg;
        r0.needGuide = this.needGuide.booleanValue();
        r0.status = this.status.intValue();
        r0.versionLimit = this.versionLimit.intValue();
        r0.tagMap = Internal.copyOf(this.tagMap);
        r0.gray_min_uid = this.gray_min_uid.longValue();
        r0.gray_max_uid = this.gray_max_uid.longValue();
        r0.is_gray = this.is_gray.booleanValue();
        r0.start_time = this.start_time.longValue();
        r0.stop_time = this.stop_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
