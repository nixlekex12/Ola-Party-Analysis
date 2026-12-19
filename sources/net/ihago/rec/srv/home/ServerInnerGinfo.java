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
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerInnerGinfo extends AndroidMessage<ServerInnerGinfo, Builder> {
    public static final ProtoAdapter<ServerInnerGinfo> ADAPTER = null;
    public static final Parcelable.Creator<ServerInnerGinfo> CREATOR = null;
    public static final String DEFAULT_APPKEY = "";
    public static final String DEFAULT_BOTTOMCOLOR = "";
    public static final Long DEFAULT_ENDTIME = null;
    public static final String DEFAULT_GAMECHANNEL = "";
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
    public static final String DEFAULT_ICONURL = "";
    public static final String DEFAULT_IMBANNERURL = "";
    public static final String DEFAULT_IMICONURL = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_PLAYERCOUNT = null;
    public static final String DEFAULT_SQUAREICON = "";
    public static final Long DEFAULT_STARTTIME = null;
    public static final String DEFAULT_UNIT = "";
    public static final Integer DEFAULT_WINTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String appKey;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String bottomColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Long endTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String gameChannel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer gameMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer gameShowType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer gameType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 15)
    public final Boolean goldCoinEnable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 17)
    public final Integer goldDayEndTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer goldDayStartTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long goldEndTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long goldGrayCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long goldGrayMinUid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long goldStartTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String iconUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String imBannerUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String imIconUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer playerCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final String squareIcon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long startTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 14)
    public final List<Integer> supportEntrances;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String unit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer winType;

    public static final class Builder extends Message.Builder<ServerInnerGinfo, Builder> {
        public String appKey;
        public String bottomColor;
        public long endTime;
        public String gameChannel;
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
        public String iconUrl;
        public String imBannerUrl;
        public String imIconUrl;
        public String name;
        public int playerCount;
        public String squareIcon;
        public long startTime;
        public List<Integer> supportEntrances;
        public String unit;
        public int winType;

        public Builder() {
            this.supportEntrances = Internal.newMutableList();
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
        public ServerInnerGinfo build() {
            return new ServerInnerGinfo(this, super.buildUnknownFields());
        }

        public Builder endTime(Long r3) {
            this.endTime = r3.longValue();
            return this;
        }

        public Builder gameChannel(String r1) {
            this.gameChannel = r1;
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

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder playerCount(Integer r1) {
            this.playerCount = r1.intValue();
            return this;
        }

        public Builder squareIcon(String r1) {
            this.squareIcon = r1;
            return this;
        }

        public Builder startTime(Long r3) {
            this.startTime = r3.longValue();
            return this;
        }

        public Builder supportEntrances(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.supportEntrances = r1;
            return this;
        }

        public Builder unit(String r1) {
            this.unit = r1;
            return this;
        }

        public Builder winType(Integer r1) {
            this.winType = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ServerInnerGinfo> r0 = ProtoAdapter.newMessageAdapter(ServerInnerGinfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAMETYPE = 0;
        DEFAULT_GAMEMODE = 0;
        DEFAULT_PLAYERCOUNT = 0;
        DEFAULT_WINTYPE = 0;
        DEFAULT_GOLDCOINENABLE = Boolean.FALSE;
        DEFAULT_GOLDDAYSTARTTIME = 0;
        DEFAULT_GOLDDAYENDTIME = 0;
        DEFAULT_GOLDSTARTTIME = 0L;
        DEFAULT_GOLDENDTIME = 0L;
        DEFAULT_GOLDGRAYMINUID = 0L;
        DEFAULT_GOLDGRAYCOUNT = 0L;
        DEFAULT_GAMESHOWTYPE = 0;
        DEFAULT_STARTTIME = 0L;
        DEFAULT_ENDTIME = 0L;
    }

    public ServerInnerGinfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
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
        this.startTime = Long.valueOf(r3.startTime);
        this.endTime = Long.valueOf(r3.endTime);
        this.squareIcon = r3.squareIcon;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerInnerGinfo) == true) goto L8;
        return false;
    L8:
        ServerInnerGinfo r6 = (ServerInnerGinfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L59:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L59;
        if (Internal.equals(this.iconUrl, r6.iconUrl) == false) goto L59;
        if (Internal.equals(this.gameChannel, r6.gameChannel) == false) goto L59;
        if (Internal.equals(this.appKey, r6.appKey) == false) goto L59;
        if (Internal.equals(this.gameType, r6.gameType) == false) goto L59;
        if (Internal.equals(this.gameMode, r6.gameMode) == false) goto L59;
        if (Internal.equals(this.playerCount, r6.playerCount) == false) goto L59;
        if (Internal.equals(this.winType, r6.winType) == false) goto L59;
        if (Internal.equals(this.unit, r6.unit) == false) goto L59;
        if (Internal.equals(this.imIconUrl, r6.imIconUrl) == false) goto L59;
        if (Internal.equals(this.imBannerUrl, r6.imBannerUrl) == false) goto L59;
        if (this.supportEntrances.equals(r6.supportEntrances) == false) goto L59;
        if (Internal.equals(this.goldCoinEnable, r6.goldCoinEnable) == false) goto L59;
        if (Internal.equals(this.goldDayStartTime, r6.goldDayStartTime) == false) goto L59;
        if (Internal.equals(this.goldDayEndTime, r6.goldDayEndTime) == false) goto L59;
        if (Internal.equals(this.goldStartTime, r6.goldStartTime) == false) goto L59;
        if (Internal.equals(this.goldEndTime, r6.goldEndTime) == false) goto L59;
        if (Internal.equals(this.goldGrayMinUid, r6.goldGrayMinUid) == false) goto L59;
        if (Internal.equals(this.goldGrayCount, r6.goldGrayCount) == false) goto L59;
        if (Internal.equals(this.gameShowType, r6.gameShowType) == false) goto L59;
        if (Internal.equals(this.bottomColor, r6.bottomColor) == false) goto L59;
        if (Internal.equals(this.startTime, r6.startTime) == false) goto L59;
        if (Internal.equals(this.endTime, r6.endTime) == false) goto L59;
        if (Internal.equals(this.squareIcon, r6.squareIcon) == false) goto L59;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L97;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.iconUrl;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gameChannel;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.appKey;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.gameType;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.gameMode;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.playerCount;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.winType;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.unit;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.imIconUrl;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.imBannerUrl;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (((r32 + r34) * 37) + this.supportEntrances.hashCode()) * 37;
        Boolean r36 = this.goldCoinEnable;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.goldDayStartTime;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.goldDayEndTime;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.goldStartTime;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.goldEndTime;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.goldGrayMinUid;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.goldGrayCount;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Integer r57 = this.gameShowType;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.bottomColor;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Long r63 = this.startTime;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Long r66 = this.endTime;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        String r69 = this.squareIcon;
        if (r69 == null) goto L95;
        r3 = r69.hashCode();
    L95:
        int r70 = r68 + r3;
        this.hashCode = r70;
        return r70;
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
    L97:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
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
        r0.startTime = this.startTime.longValue();
        r0.endTime = this.endTime.longValue();
        r0.squareIcon = this.squareIcon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
