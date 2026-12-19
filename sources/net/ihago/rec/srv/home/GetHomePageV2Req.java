package net.ihago.rec.srv.home;

import android.os.Parcelable;
import biz.ClientHardware;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetHomePageV2Req extends AndroidMessage<GetHomePageV2Req, Builder> {
    public static final ProtoAdapter<GetHomePageV2Req> ADAPTER = null;
    public static final Parcelable.Creator<GetHomePageV2Req> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final String DEFAULT_CAMPAIGN = "";
    public static final String DEFAULT_CHANNEL = "";
    public static final Integer DEFAULT_DAYSFORNOACTION = null;
    public static final String DEFAULT_DEEPLINK = "";
    public static final Long DEFAULT_FIRUSETIME = null;
    public static final Integer DEFAULT_GAMEGROUP = null;
    public static final String DEFAULT_GAMELANG = "";
    public static final Long DEFAULT_GCLASSIFYTS = null;
    public static final Long DEFAULT_GVER = null;
    public static final String DEFAULT_INSTALLCHANNEL = "";
    public static final Boolean DEFAULT_ISCHAN = null;
    public static final Boolean DEFAULT_ISDUMP = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final Long DEFAULT_PAGESOURCE = null;
    public static final Integer DEFAULT_REQUEST = null;
    public static final Integer DEFAULT_SEX = null;
    public static final Integer DEFAULT_START = null;
    public static final Long DEFAULT_TOTALVER = null;
    public static final Integer DEFAULT_WEEKINCHANDAYS = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer Age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String Campaign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String Channel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String DeepLink;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long FirUseTime;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long GClassifyTs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Map<Integer, Long> GRankTsMap;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Map<Long, Long> GStaVers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long GVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer GameGroup;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String GameLang;

    @WireField(adapter = "biz.ClientHardware#ADAPTER", tag = 18)
    public final ClientHardware Hardware;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String InstallChannel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean IsChan;

    @WireField(adapter = "net.ihago.rec.srv.home.RefreshRecParam#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final RefreshRecParam RefreshRec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer Request;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer Sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer Start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Map<Integer, Integer> TSort;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer WeekInChanDays;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 23)
    public final Integer daysForNoAction;

    @WireField(adapter = "net.ihago.rec.srv.home.FamilyRec#ADAPTER", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final FamilyRec familyRec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Boolean isDump;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Float lng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long pageSource;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long totalVer;

    public static final class Builder extends Message.Builder<GetHomePageV2Req, Builder> {
        public int Age;
        public String Campaign;
        public String Channel;
        public String DeepLink;
        public long FirUseTime;
        public long GClassifyTs;
        public Map<Integer, Long> GRankTsMap;
        public Map<Long, Long> GStaVers;
        public long GVer;
        public int GameGroup;
        public String GameLang;
        public ClientHardware Hardware;
        public String InstallChannel;
        public boolean IsChan;
        public RefreshRecParam RefreshRec;
        public int Request;
        public int Sex;
        public int Start;
        public Map<Integer, Integer> TSort;
        public int WeekInChanDays;
        public int daysForNoAction;
        public FamilyRec familyRec;
        public boolean isDump;
        public float lat;
        public float lng;
        public long pageSource;
        public long totalVer;

        public Builder() {
            this.TSort = Internal.newMutableMap();
            this.GStaVers = Internal.newMutableMap();
            this.GRankTsMap = Internal.newMutableMap();
        }

        public Builder Age(Integer r1) {
            this.Age = r1.intValue();
            return this;
        }

        public Builder Campaign(String r1) {
            this.Campaign = r1;
            return this;
        }

        public Builder Channel(String r1) {
            this.Channel = r1;
            return this;
        }

        public Builder DeepLink(String r1) {
            this.DeepLink = r1;
            return this;
        }

        public Builder FirUseTime(Long r3) {
            this.FirUseTime = r3.longValue();
            return this;
        }

        public Builder GClassifyTs(Long r3) {
            this.GClassifyTs = r3.longValue();
            return this;
        }

        public Builder GRankTsMap(Map<Integer, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.GRankTsMap = r1;
            return this;
        }

        public Builder GStaVers(Map<Long, Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.GStaVers = r1;
            return this;
        }

        public Builder GVer(Long r3) {
            this.GVer = r3.longValue();
            return this;
        }

        public Builder GameGroup(Integer r1) {
            this.GameGroup = r1.intValue();
            return this;
        }

        public Builder GameLang(String r1) {
            this.GameLang = r1;
            return this;
        }

        public Builder Hardware(ClientHardware r1) {
            this.Hardware = r1;
            return this;
        }

        public Builder InstallChannel(String r1) {
            this.InstallChannel = r1;
            return this;
        }

        public Builder IsChan(Boolean r1) {
            this.IsChan = r1.booleanValue();
            return this;
        }

        public Builder RefreshRec(RefreshRecParam r1) {
            this.RefreshRec = r1;
            return this;
        }

        public Builder Request(Integer r1) {
            this.Request = r1.intValue();
            return this;
        }

        public Builder Sex(Integer r1) {
            this.Sex = r1.intValue();
            return this;
        }

        public Builder Start(Integer r1) {
            this.Start = r1.intValue();
            return this;
        }

        public Builder TSort(Map<Integer, Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.TSort = r1;
            return this;
        }

        public Builder WeekInChanDays(Integer r1) {
            this.WeekInChanDays = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomePageV2Req build() {
            return new GetHomePageV2Req(this, super.buildUnknownFields());
        }

        public Builder daysForNoAction(Integer r1) {
            this.daysForNoAction = r1.intValue();
            return this;
        }

        public Builder familyRec(FamilyRec r1) {
            this.familyRec = r1;
            return this;
        }

        public Builder isDump(Boolean r1) {
            this.isDump = r1.booleanValue();
            return this;
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder pageSource(Long r3) {
            this.pageSource = r3.longValue();
            return this;
        }

        public Builder totalVer(Long r3) {
            this.totalVer = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomePageV2Req> r0 = ProtoAdapter.newMessageAdapter(GetHomePageV2Req.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START = 0;
        DEFAULT_REQUEST = 0;
        DEFAULT_GVER = 0L;
        DEFAULT_SEX = 0;
        DEFAULT_AGE = 0;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_ISCHAN = r2;
        DEFAULT_GAMEGROUP = 0;
        DEFAULT_FIRUSETIME = 0L;
        DEFAULT_WEEKINCHANDAYS = 0;
        DEFAULT_TOTALVER = 0L;
        DEFAULT_GCLASSIFYTS = 0L;
        DEFAULT_ISDUMP = r2;
        DEFAULT_DAYSFORNOACTION = 0;
        DEFAULT_PAGESOURCE = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LAT = r1;
        DEFAULT_LNG = r1;
    }

    public GetHomePageV2Req(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.Start = Integer.valueOf(r3.Start);
        this.Request = Integer.valueOf(r3.Request);
        this.GVer = Long.valueOf(r3.GVer);
        this.DeepLink = r3.DeepLink;
        this.Sex = Integer.valueOf(r3.Sex);
        this.Age = Integer.valueOf(r3.Age);
        this.IsChan = Boolean.valueOf(r3.IsChan);
        this.GameLang = r3.GameLang;
        this.GameGroup = Integer.valueOf(r3.GameGroup);
        this.Channel = r3.Channel;
        this.FirUseTime = Long.valueOf(r3.FirUseTime);
        this.WeekInChanDays = Integer.valueOf(r3.WeekInChanDays);
        this.Campaign = r3.Campaign;
        this.totalVer = Long.valueOf(r3.totalVer);
        this.TSort = Internal.immutableCopyOf("TSort", r3.TSort);
        this.GStaVers = Internal.immutableCopyOf("GStaVers", r3.GStaVers);
        this.InstallChannel = r3.InstallChannel;
        this.Hardware = r3.Hardware;
        this.RefreshRec = r3.RefreshRec;
        this.GRankTsMap = Internal.immutableCopyOf("GRankTsMap", r3.GRankTsMap);
        this.GClassifyTs = Long.valueOf(r3.GClassifyTs);
        this.isDump = Boolean.valueOf(r3.isDump);
        this.daysForNoAction = Integer.valueOf(r3.daysForNoAction);
        this.pageSource = Long.valueOf(r3.pageSource);
        this.familyRec = r3.familyRec;
        this.lat = Float.valueOf(r3.lat);
        this.lng = Float.valueOf(r3.lng);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomePageV2Req) == true) goto L8;
        return false;
    L8:
        GetHomePageV2Req r6 = (GetHomePageV2Req) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L65:
        return false;
    L11:
        if (Internal.equals(this.Start, r6.Start) == false) goto L65;
        if (Internal.equals(this.Request, r6.Request) == false) goto L65;
        if (Internal.equals(this.GVer, r6.GVer) == false) goto L65;
        if (Internal.equals(this.DeepLink, r6.DeepLink) == false) goto L65;
        if (Internal.equals(this.Sex, r6.Sex) == false) goto L65;
        if (Internal.equals(this.Age, r6.Age) == false) goto L65;
        if (Internal.equals(this.IsChan, r6.IsChan) == false) goto L65;
        if (Internal.equals(this.GameLang, r6.GameLang) == false) goto L65;
        if (Internal.equals(this.GameGroup, r6.GameGroup) == false) goto L65;
        if (Internal.equals(this.Channel, r6.Channel) == false) goto L65;
        if (Internal.equals(this.FirUseTime, r6.FirUseTime) == false) goto L65;
        if (Internal.equals(this.WeekInChanDays, r6.WeekInChanDays) == false) goto L65;
        if (Internal.equals(this.Campaign, r6.Campaign) == false) goto L65;
        if (Internal.equals(this.totalVer, r6.totalVer) == false) goto L65;
        if (this.TSort.equals(r6.TSort) == false) goto L65;
        if (this.GStaVers.equals(r6.GStaVers) == false) goto L65;
        if (Internal.equals(this.InstallChannel, r6.InstallChannel) == false) goto L65;
        if (Internal.equals(this.Hardware, r6.Hardware) == false) goto L65;
        if (Internal.equals(this.RefreshRec, r6.RefreshRec) == false) goto L65;
        if (this.GRankTsMap.equals(r6.GRankTsMap) == false) goto L65;
        if (Internal.equals(this.GClassifyTs, r6.GClassifyTs) == false) goto L65;
        if (Internal.equals(this.isDump, r6.isDump) == false) goto L65;
        if (Internal.equals(this.daysForNoAction, r6.daysForNoAction) == false) goto L65;
        if (Internal.equals(this.pageSource, r6.pageSource) == false) goto L65;
        if (Internal.equals(this.familyRec, r6.familyRec) == false) goto L65;
        if (Internal.equals(this.lat, r6.lat) == false) goto L65;
        if (Internal.equals(this.lng, r6.lng) == false) goto L65;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L101;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.Start;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.Request;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.GVer;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.DeepLink;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.Sex;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.Age;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.IsChan;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.GameLang;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.GameGroup;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.Channel;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.FirUseTime;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.WeekInChanDays;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.Campaign;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.totalVer;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (((((r41 + r43) * 37) + this.TSort.hashCode()) * 37) + this.GStaVers.hashCode()) * 37;
        String r45 = this.InstallChannel;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        ClientHardware r48 = this.Hardware;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        RefreshRecParam r51 = this.RefreshRec;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (((r50 + r52) * 37) + this.GRankTsMap.hashCode()) * 37;
        Long r54 = this.GClassifyTs;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Boolean r57 = this.isDump;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Integer r60 = this.daysForNoAction;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Long r63 = this.pageSource;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        FamilyRec r66 = this.familyRec;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Float r69 = this.lat;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Float r72 = this.lng;
        if (r72 == null) goto L99;
        r3 = r72.hashCode();
    L99:
        int r73 = r71 + r3;
        this.hashCode = r73;
        return r73;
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
    L101:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.Start = this.Start.intValue();
        r0.Request = this.Request.intValue();
        r0.GVer = this.GVer.longValue();
        r0.DeepLink = this.DeepLink;
        r0.Sex = this.Sex.intValue();
        r0.Age = this.Age.intValue();
        r0.IsChan = this.IsChan.booleanValue();
        r0.GameLang = this.GameLang;
        r0.GameGroup = this.GameGroup.intValue();
        r0.Channel = this.Channel;
        r0.FirUseTime = this.FirUseTime.longValue();
        r0.WeekInChanDays = this.WeekInChanDays.intValue();
        r0.Campaign = this.Campaign;
        r0.totalVer = this.totalVer.longValue();
        r0.TSort = Internal.copyOf(this.TSort);
        r0.GStaVers = Internal.copyOf(this.GStaVers);
        r0.InstallChannel = this.InstallChannel;
        r0.Hardware = this.Hardware;
        r0.RefreshRec = this.RefreshRec;
        r0.GRankTsMap = Internal.copyOf(this.GRankTsMap);
        r0.GClassifyTs = this.GClassifyTs.longValue();
        r0.isDump = this.isDump.booleanValue();
        r0.daysForNoAction = this.daysForNoAction.intValue();
        r0.pageSource = this.pageSource.longValue();
        r0.familyRec = this.familyRec;
        r0.lat = this.lat.floatValue();
        r0.lng = this.lng.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
