package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.adapter.internal.AvailableCode;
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
public final class GameItemStatic extends AndroidMessage<GameItemStatic, Builder> {
    public static final ProtoAdapter<GameItemStatic> ADAPTER = null;
    public static final Parcelable.Creator<GameItemStatic> CREATOR = null;
    public static final String DEFAULT_BANNERLOWING = "";
    public static final Boolean DEFAULT_BARRAGE = null;
    public static final String DEFAULT_BCOLOR = "";
    public static final String DEFAULT_BDESC = "";
    public static final String DEFAULT_BIGGERBGURL = "";
    public static final Long DEFAULT_CONTYPE = null;
    public static final Long DEFAULT_FLAGS = null;
    public static final String DEFAULT_FLAGSURL = "";
    public static final String DEFAULT_GAMEBACKGROUNDIMG = "";
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_GITYPE = null;
    public static final Long DEFAULT_GOLDDET = null;
    public static final Long DEFAULT_GOLDDST = null;
    public static final Boolean DEFAULT_HORIZONTAL = null;
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_ISAR = null;
    public static final Boolean DEFAULT_ISFIRSTLAUNCH = null;
    public static final Boolean DEFAULT_ISOUTTERGAME = null;
    public static final Boolean DEFAULT_ISPOPUPGAME = null;
    public static final Boolean DEFAULT_KEYNOTEDESC = null;
    public static final Long DEFAULT_MINAPPVER = null;
    public static final Long DEFAULT_MINPCOUNT = null;
    public static final Long DEFAULT_MODE = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_NET_IHAGO_REC_SRV_HOME_VOICEGAMEMODE = null;
    public static final Long DEFAULT_PCOUNT = null;
    public static final String DEFAULT_POPUPSPROPORTION = "";
    public static final Boolean DEFAULT_QUICKJOIN = null;
    public static final Boolean DEFAULT_QUICKMATCH = null;
    public static final Long DEFAULT_ROOMTEMPLATE = null;
    public static final String DEFAULT_RULEBGURL = "";
    public static final String DEFAULT_RURL = "";
    public static final Long DEFAULT_SUBMODE = null;
    public static final Boolean DEFAULT_SUPPORTFULLSCREEN = null;
    public static final String DEFAULT_SURL = "";
    public static final String DEFAULT_SVGAURL2 = "";
    public static final String DEFAULT_SVGAURL3 = "";
    public static final String DEFAULT_TPREURL = "";
    public static final String DEFAULT_TTMPDYURL = "";
    public static final String DEFAULT_TTMPSTURL = "";
    public static final Long DEFAULT_VER = null;
    public static final Long DEFAULT_VTYPE = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String BColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String BDesc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 106)
    public final String BannerLowIng;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean Barrage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 115)
    public final String BiggerBgUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ModuleDescriptor.MODULE_VERSION)
    public final Long ConType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 109)
    public final Long Flags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 110)
    public final String FlagsURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String GID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long GIType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 108)
    public final String GameBackGroundImg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long GoldDET;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long GoldDST;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 75)
    public final Boolean Horizontal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long ID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = LocationRequest.PRIORITY_NO_POWER)
    public final Boolean IsAr;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 112)
    public final Boolean IsFirstLaunch;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 116)
    public final Boolean IsOutterGame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 118)
    public final Boolean IsPopupGame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = LocationRequest.PRIORITY_LOW_POWER)
    public final Boolean KeyNoteDesc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 74)
    public final Long MinAppVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long MinPCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 76)
    public final Long Mode;

    @WireField(adapter = "net.ihago.rec.srv.home.MultiModeInfo#ADAPTER", tag = 101)
    public final MultiModeInfo MultiMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String Name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 72)
    public final Long PCount;

    @WireField(adapter = "net.ihago.rec.srv.home.GamePkgInfo#ADAPTER", tag = 100)
    public final GamePkgInfo Pkg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 119)
    public final String PopupsProportion;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 117)
    public final Boolean QuickJoin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 78)
    public final Boolean QuickMatch;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String RURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 71)
    public final Long RoomTemplate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String RuleBgURL;

    @WireField(adapter = "net.ihago.rec.srv.home.GameRule#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GameRule> Rules;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String SURL;

    @WireField(adapter = "net.ihago.rec.srv.home.SingleGameExt#ADAPTER", tag = 107)
    public final SingleGameExt SingleGameExtInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 77)
    public final Long SubMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 111)
    public final Boolean SupportFullScreen;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String SvgaURL2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String SvgaURL3;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String TPreURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String TTmpDyURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String TTmpStURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 73)
    public final Long VType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long Ver;

    @WireField(adapter = "net.ihago.rec.srv.home.VideoEntConf#ADAPTER", tag = 113)
    public final VideoEntConf VideoCoverEnt;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameAbInfo#ADAPTER", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final GameAbInfo gameAbInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 120)
    public final Integer net_ihago_rec_srv_home_VoiceGameMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 103)
    public final Map<String, String> tagMaps;

    public static final class Builder extends Message.Builder<GameItemStatic, Builder> {
        public String BColor;
        public String BDesc;
        public String BannerLowIng;
        public boolean Barrage;
        public String BiggerBgUrl;
        public long ConType;
        public long Flags;
        public String FlagsURL;
        public String GID;
        public long GIType;
        public String GameBackGroundImg;
        public long GoldDET;
        public long GoldDST;
        public boolean Horizontal;
        public long ID;
        public boolean IsAr;
        public boolean IsFirstLaunch;
        public boolean IsOutterGame;
        public boolean IsPopupGame;
        public boolean KeyNoteDesc;
        public long MinAppVer;
        public long MinPCount;
        public long Mode;
        public MultiModeInfo MultiMode;
        public String Name;
        public long PCount;
        public GamePkgInfo Pkg;
        public String PopupsProportion;
        public boolean QuickJoin;
        public boolean QuickMatch;
        public String RURL;
        public long RoomTemplate;
        public String RuleBgURL;
        public List<GameRule> Rules;
        public String SURL;
        public SingleGameExt SingleGameExtInfo;
        public long SubMode;
        public boolean SupportFullScreen;
        public String SvgaURL2;
        public String SvgaURL3;
        public String TPreURL;
        public String TTmpDyURL;
        public String TTmpStURL;
        public long VType;
        public long Ver;
        public VideoEntConf VideoCoverEnt;
        public GameAbInfo gameAbInfo;
        public int net_ihago_rec_srv_home_VoiceGameMode;
        public Map<String, String> tagMaps;

        public Builder() {
            this.Rules = Internal.newMutableList();
            this.tagMaps = Internal.newMutableMap();
        }

        public Builder BColor(String r1) {
            this.BColor = r1;
            return this;
        }

        public Builder BDesc(String r1) {
            this.BDesc = r1;
            return this;
        }

        public Builder BannerLowIng(String r1) {
            this.BannerLowIng = r1;
            return this;
        }

        public Builder Barrage(Boolean r1) {
            this.Barrage = r1.booleanValue();
            return this;
        }

        public Builder BiggerBgUrl(String r1) {
            this.BiggerBgUrl = r1;
            return this;
        }

        public Builder ConType(Long r3) {
            this.ConType = r3.longValue();
            return this;
        }

        public Builder Flags(Long r3) {
            this.Flags = r3.longValue();
            return this;
        }

        public Builder FlagsURL(String r1) {
            this.FlagsURL = r1;
            return this;
        }

        public Builder GID(String r1) {
            this.GID = r1;
            return this;
        }

        public Builder GIType(Long r3) {
            this.GIType = r3.longValue();
            return this;
        }

        public Builder GameBackGroundImg(String r1) {
            this.GameBackGroundImg = r1;
            return this;
        }

        public Builder GoldDET(Long r3) {
            this.GoldDET = r3.longValue();
            return this;
        }

        public Builder GoldDST(Long r3) {
            this.GoldDST = r3.longValue();
            return this;
        }

        public Builder Horizontal(Boolean r1) {
            this.Horizontal = r1.booleanValue();
            return this;
        }

        public Builder ID(Long r3) {
            this.ID = r3.longValue();
            return this;
        }

        public Builder IsAr(Boolean r1) {
            this.IsAr = r1.booleanValue();
            return this;
        }

        public Builder IsFirstLaunch(Boolean r1) {
            this.IsFirstLaunch = r1.booleanValue();
            return this;
        }

        public Builder IsOutterGame(Boolean r1) {
            this.IsOutterGame = r1.booleanValue();
            return this;
        }

        public Builder IsPopupGame(Boolean r1) {
            this.IsPopupGame = r1.booleanValue();
            return this;
        }

        public Builder KeyNoteDesc(Boolean r1) {
            this.KeyNoteDesc = r1.booleanValue();
            return this;
        }

        public Builder MinAppVer(Long r3) {
            this.MinAppVer = r3.longValue();
            return this;
        }

        public Builder MinPCount(Long r3) {
            this.MinPCount = r3.longValue();
            return this;
        }

        public Builder Mode(Long r3) {
            this.Mode = r3.longValue();
            return this;
        }

        public Builder MultiMode(MultiModeInfo r1) {
            this.MultiMode = r1;
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        public Builder PCount(Long r3) {
            this.PCount = r3.longValue();
            return this;
        }

        public Builder Pkg(GamePkgInfo r1) {
            this.Pkg = r1;
            return this;
        }

        public Builder PopupsProportion(String r1) {
            this.PopupsProportion = r1;
            return this;
        }

        public Builder QuickJoin(Boolean r1) {
            this.QuickJoin = r1.booleanValue();
            return this;
        }

        public Builder QuickMatch(Boolean r1) {
            this.QuickMatch = r1.booleanValue();
            return this;
        }

        public Builder RURL(String r1) {
            this.RURL = r1;
            return this;
        }

        public Builder RoomTemplate(Long r3) {
            this.RoomTemplate = r3.longValue();
            return this;
        }

        public Builder RuleBgURL(String r1) {
            this.RuleBgURL = r1;
            return this;
        }

        public Builder Rules(List<GameRule> r1) {
            Internal.checkElementsNotNull(r1);
            this.Rules = r1;
            return this;
        }

        public Builder SURL(String r1) {
            this.SURL = r1;
            return this;
        }

        public Builder SingleGameExtInfo(SingleGameExt r1) {
            this.SingleGameExtInfo = r1;
            return this;
        }

        public Builder SubMode(Long r3) {
            this.SubMode = r3.longValue();
            return this;
        }

        public Builder SupportFullScreen(Boolean r1) {
            this.SupportFullScreen = r1.booleanValue();
            return this;
        }

        public Builder SvgaURL2(String r1) {
            this.SvgaURL2 = r1;
            return this;
        }

        public Builder SvgaURL3(String r1) {
            this.SvgaURL3 = r1;
            return this;
        }

        public Builder TPreURL(String r1) {
            this.TPreURL = r1;
            return this;
        }

        public Builder TTmpDyURL(String r1) {
            this.TTmpDyURL = r1;
            return this;
        }

        public Builder TTmpStURL(String r1) {
            this.TTmpStURL = r1;
            return this;
        }

        public Builder VType(Long r3) {
            this.VType = r3.longValue();
            return this;
        }

        public Builder Ver(Long r3) {
            this.Ver = r3.longValue();
            return this;
        }

        public Builder VideoCoverEnt(VideoEntConf r1) {
            this.VideoCoverEnt = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameItemStatic build() {
            return new GameItemStatic(this, super.buildUnknownFields());
        }

        public Builder gameAbInfo(GameAbInfo r1) {
            this.gameAbInfo = r1;
            return this;
        }

        public Builder net_ihago_rec_srv_home_VoiceGameMode(Integer r1) {
            this.net_ihago_rec_srv_home_VoiceGameMode = r1.intValue();
            return this;
        }

        public Builder tagMaps(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tagMaps = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameItemStatic> r0 = ProtoAdapter.newMessageAdapter(GameItemStatic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_GITYPE = 0L;
        DEFAULT_VER = 0L;
        DEFAULT_MINPCOUNT = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_BARRAGE = r1;
        DEFAULT_GOLDDST = 0L;
        DEFAULT_GOLDDET = 0L;
        DEFAULT_CONTYPE = 0L;
        DEFAULT_ROOMTEMPLATE = 0L;
        DEFAULT_PCOUNT = 0L;
        DEFAULT_VTYPE = 0L;
        DEFAULT_MINAPPVER = 0L;
        DEFAULT_HORIZONTAL = r1;
        DEFAULT_MODE = 0L;
        DEFAULT_SUBMODE = 0L;
        DEFAULT_QUICKMATCH = r1;
        DEFAULT_KEYNOTEDESC = r1;
        DEFAULT_ISAR = r1;
        DEFAULT_FLAGS = 0L;
        DEFAULT_SUPPORTFULLSCREEN = r1;
        DEFAULT_ISFIRSTLAUNCH = r1;
        DEFAULT_ISOUTTERGAME = r1;
        DEFAULT_QUICKJOIN = r1;
        DEFAULT_ISPOPUPGAME = r1;
        DEFAULT_NET_IHAGO_REC_SRV_HOME_VOICEGAMEMODE = 0;
    }

    public GameItemStatic(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.ID = Long.valueOf(r3.ID);
        this.GIType = Long.valueOf(r3.GIType);
        this.Ver = Long.valueOf(r3.Ver);
        this.GID = r3.GID;
        this.Name = r3.Name;
        this.SURL = r3.SURL;
        this.RURL = r3.RURL;
        this.BColor = r3.BColor;
        this.BDesc = r3.BDesc;
        this.Rules = Internal.immutableCopyOf("Rules", r3.Rules);
        this.MinPCount = Long.valueOf(r3.MinPCount);
        this.Barrage = Boolean.valueOf(r3.Barrage);
        this.RuleBgURL = r3.RuleBgURL;
        this.SvgaURL2 = r3.SvgaURL2;
        this.SvgaURL3 = r3.SvgaURL3;
        this.TPreURL = r3.TPreURL;
        this.TTmpDyURL = r3.TTmpDyURL;
        this.TTmpStURL = r3.TTmpStURL;
        this.GoldDST = Long.valueOf(r3.GoldDST);
        this.GoldDET = Long.valueOf(r3.GoldDET);
        this.ConType = Long.valueOf(r3.ConType);
        this.RoomTemplate = Long.valueOf(r3.RoomTemplate);
        this.PCount = Long.valueOf(r3.PCount);
        this.VType = Long.valueOf(r3.VType);
        this.MinAppVer = Long.valueOf(r3.MinAppVer);
        this.Horizontal = Boolean.valueOf(r3.Horizontal);
        this.Mode = Long.valueOf(r3.Mode);
        this.SubMode = Long.valueOf(r3.SubMode);
        this.QuickMatch = Boolean.valueOf(r3.QuickMatch);
        this.Pkg = r3.Pkg;
        this.MultiMode = r3.MultiMode;
        this.gameAbInfo = r3.gameAbInfo;
        this.tagMaps = Internal.immutableCopyOf("tagMaps", r3.tagMaps);
        this.KeyNoteDesc = Boolean.valueOf(r3.KeyNoteDesc);
        this.IsAr = Boolean.valueOf(r3.IsAr);
        this.BannerLowIng = r3.BannerLowIng;
        this.SingleGameExtInfo = r3.SingleGameExtInfo;
        this.GameBackGroundImg = r3.GameBackGroundImg;
        this.Flags = Long.valueOf(r3.Flags);
        this.FlagsURL = r3.FlagsURL;
        this.SupportFullScreen = Boolean.valueOf(r3.SupportFullScreen);
        this.IsFirstLaunch = Boolean.valueOf(r3.IsFirstLaunch);
        this.VideoCoverEnt = r3.VideoCoverEnt;
        this.BiggerBgUrl = r3.BiggerBgUrl;
        this.IsOutterGame = Boolean.valueOf(r3.IsOutterGame);
        this.QuickJoin = Boolean.valueOf(r3.QuickJoin);
        this.IsPopupGame = Boolean.valueOf(r3.IsPopupGame);
        this.PopupsProportion = r3.PopupsProportion;
        this.net_ihago_rec_srv_home_VoiceGameMode = Integer.valueOf(r3.net_ihago_rec_srv_home_VoiceGameMode);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameItemStatic) == true) goto L8;
        return false;
    L8:
        GameItemStatic r6 = (GameItemStatic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L109:
        return false;
    L11:
        if (Internal.equals(this.ID, r6.ID) == false) goto L109;
        if (Internal.equals(this.GIType, r6.GIType) == false) goto L109;
        if (Internal.equals(this.Ver, r6.Ver) == false) goto L109;
        if (Internal.equals(this.GID, r6.GID) == false) goto L109;
        if (Internal.equals(this.Name, r6.Name) == false) goto L109;
        if (Internal.equals(this.SURL, r6.SURL) == false) goto L109;
        if (Internal.equals(this.RURL, r6.RURL) == false) goto L109;
        if (Internal.equals(this.BColor, r6.BColor) == false) goto L109;
        if (Internal.equals(this.BDesc, r6.BDesc) == false) goto L109;
        if (this.Rules.equals(r6.Rules) == false) goto L109;
        if (Internal.equals(this.MinPCount, r6.MinPCount) == false) goto L109;
        if (Internal.equals(this.Barrage, r6.Barrage) == false) goto L109;
        if (Internal.equals(this.RuleBgURL, r6.RuleBgURL) == false) goto L109;
        if (Internal.equals(this.SvgaURL2, r6.SvgaURL2) == false) goto L109;
        if (Internal.equals(this.SvgaURL3, r6.SvgaURL3) == false) goto L109;
        if (Internal.equals(this.TPreURL, r6.TPreURL) == false) goto L109;
        if (Internal.equals(this.TTmpDyURL, r6.TTmpDyURL) == false) goto L109;
        if (Internal.equals(this.TTmpStURL, r6.TTmpStURL) == false) goto L109;
        if (Internal.equals(this.GoldDST, r6.GoldDST) == false) goto L109;
        if (Internal.equals(this.GoldDET, r6.GoldDET) == false) goto L109;
        if (Internal.equals(this.ConType, r6.ConType) == false) goto L109;
        if (Internal.equals(this.RoomTemplate, r6.RoomTemplate) == false) goto L109;
        if (Internal.equals(this.PCount, r6.PCount) == false) goto L109;
        if (Internal.equals(this.VType, r6.VType) == false) goto L109;
        if (Internal.equals(this.MinAppVer, r6.MinAppVer) == false) goto L109;
        if (Internal.equals(this.Horizontal, r6.Horizontal) == false) goto L109;
        if (Internal.equals(this.Mode, r6.Mode) == false) goto L109;
        if (Internal.equals(this.SubMode, r6.SubMode) == false) goto L109;
        if (Internal.equals(this.QuickMatch, r6.QuickMatch) == false) goto L109;
        if (Internal.equals(this.Pkg, r6.Pkg) == false) goto L109;
        if (Internal.equals(this.MultiMode, r6.MultiMode) == false) goto L109;
        if (Internal.equals(this.gameAbInfo, r6.gameAbInfo) == false) goto L109;
        if (this.tagMaps.equals(r6.tagMaps) == false) goto L109;
        if (Internal.equals(this.KeyNoteDesc, r6.KeyNoteDesc) == false) goto L109;
        if (Internal.equals(this.IsAr, r6.IsAr) == false) goto L109;
        if (Internal.equals(this.BannerLowIng, r6.BannerLowIng) == false) goto L109;
        if (Internal.equals(this.SingleGameExtInfo, r6.SingleGameExtInfo) == false) goto L109;
        if (Internal.equals(this.GameBackGroundImg, r6.GameBackGroundImg) == false) goto L109;
        if (Internal.equals(this.Flags, r6.Flags) == false) goto L109;
        if (Internal.equals(this.FlagsURL, r6.FlagsURL) == false) goto L109;
        if (Internal.equals(this.SupportFullScreen, r6.SupportFullScreen) == false) goto L109;
        if (Internal.equals(this.IsFirstLaunch, r6.IsFirstLaunch) == false) goto L109;
        if (Internal.equals(this.VideoCoverEnt, r6.VideoCoverEnt) == false) goto L109;
        if (Internal.equals(this.BiggerBgUrl, r6.BiggerBgUrl) == false) goto L109;
        if (Internal.equals(this.IsOutterGame, r6.IsOutterGame) == false) goto L109;
        if (Internal.equals(this.QuickJoin, r6.QuickJoin) == false) goto L109;
        if (Internal.equals(this.IsPopupGame, r6.IsPopupGame) == false) goto L109;
        if (Internal.equals(this.PopupsProportion, r6.PopupsProportion) == false) goto L109;
        if (Internal.equals(this.net_ihago_rec_srv_home_VoiceGameMode, r6.net_ihago_rec_srv_home_VoiceGameMode) == false) goto L109;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L193;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.ID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.GIType;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.Ver;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.GID;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.Name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.SURL;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.RURL;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.BColor;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.BDesc;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.Rules.hashCode()) * 37;
        Long r30 = this.MinPCount;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.Barrage;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.RuleBgURL;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.SvgaURL2;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.SvgaURL3;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.TPreURL;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.TTmpDyURL;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.TTmpStURL;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.GoldDST;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Long r57 = this.GoldDET;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Long r60 = this.ConType;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Long r63 = this.RoomTemplate;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Long r66 = this.PCount;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Long r69 = this.VType;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Long r72 = this.MinAppVer;
        if (r72 == null) goto L99;
        int r73 = r72.hashCode();
    L100:
        int r74 = (r71 + r73) * 37;
        Boolean r75 = this.Horizontal;
        if (r75 == null) goto L103;
        int r76 = r75.hashCode();
    L104:
        int r77 = (r74 + r76) * 37;
        Long r78 = this.Mode;
        if (r78 == null) goto L107;
        int r79 = r78.hashCode();
    L108:
        int r80 = (r77 + r79) * 37;
        Long r81 = this.SubMode;
        if (r81 == null) goto L111;
        int r82 = r81.hashCode();
    L112:
        int r83 = (r80 + r82) * 37;
        Boolean r84 = this.QuickMatch;
        if (r84 == null) goto L115;
        int r85 = r84.hashCode();
    L116:
        int r86 = (r83 + r85) * 37;
        GamePkgInfo r87 = this.Pkg;
        if (r87 == null) goto L119;
        int r88 = r87.hashCode();
    L120:
        int r89 = (r86 + r88) * 37;
        MultiModeInfo r90 = this.MultiMode;
        if (r90 == null) goto L123;
        int r91 = r90.hashCode();
    L124:
        int r92 = (r89 + r91) * 37;
        GameAbInfo r93 = this.gameAbInfo;
        if (r93 == null) goto L127;
        int r94 = r93.hashCode();
    L128:
        int r95 = (((r92 + r94) * 37) + this.tagMaps.hashCode()) * 37;
        Boolean r96 = this.KeyNoteDesc;
        if (r96 == null) goto L131;
        int r97 = r96.hashCode();
    L132:
        int r98 = (r95 + r97) * 37;
        Boolean r99 = this.IsAr;
        if (r99 == null) goto L135;
        int r100 = r99.hashCode();
    L136:
        int r101 = (r98 + r100) * 37;
        String r102 = this.BannerLowIng;
        if (r102 == null) goto L139;
        int r103 = r102.hashCode();
    L140:
        int r104 = (r101 + r103) * 37;
        SingleGameExt r105 = this.SingleGameExtInfo;
        if (r105 == null) goto L143;
        int r106 = r105.hashCode();
    L144:
        int r107 = (r104 + r106) * 37;
        String r108 = this.GameBackGroundImg;
        if (r108 == null) goto L147;
        int r109 = r108.hashCode();
    L148:
        int r110 = (r107 + r109) * 37;
        Long r111 = this.Flags;
        if (r111 == null) goto L151;
        int r112 = r111.hashCode();
    L152:
        int r113 = (r110 + r112) * 37;
        String r114 = this.FlagsURL;
        if (r114 == null) goto L155;
        int r115 = r114.hashCode();
    L156:
        int r116 = (r113 + r115) * 37;
        Boolean r117 = this.SupportFullScreen;
        if (r117 == null) goto L159;
        int r118 = r117.hashCode();
    L160:
        int r119 = (r116 + r118) * 37;
        Boolean r120 = this.IsFirstLaunch;
        if (r120 == null) goto L163;
        int r121 = r120.hashCode();
    L164:
        int r122 = (r119 + r121) * 37;
        VideoEntConf r123 = this.VideoCoverEnt;
        if (r123 == null) goto L167;
        int r124 = r123.hashCode();
    L168:
        int r125 = (r122 + r124) * 37;
        String r126 = this.BiggerBgUrl;
        if (r126 == null) goto L171;
        int r127 = r126.hashCode();
    L172:
        int r128 = (r125 + r127) * 37;
        Boolean r129 = this.IsOutterGame;
        if (r129 == null) goto L175;
        int r130 = r129.hashCode();
    L176:
        int r131 = (r128 + r130) * 37;
        Boolean r132 = this.QuickJoin;
        if (r132 == null) goto L179;
        int r133 = r132.hashCode();
    L180:
        int r134 = (r131 + r133) * 37;
        Boolean r135 = this.IsPopupGame;
        if (r135 == null) goto L183;
        int r136 = r135.hashCode();
    L184:
        int r137 = (r134 + r136) * 37;
        String r138 = this.PopupsProportion;
        if (r138 == null) goto L187;
        int r139 = r138.hashCode();
    L188:
        int r140 = (r137 + r139) * 37;
        Integer r141 = this.net_ihago_rec_srv_home_VoiceGameMode;
        if (r141 == null) goto L191;
        r3 = r141.hashCode();
    L191:
        int r142 = r140 + r3;
        this.hashCode = r142;
        return r142;
    L187:
        r139 = 0;
        goto L188
    L183:
        r136 = 0;
        goto L184
    L179:
        r133 = 0;
        goto L180
    L175:
        r130 = 0;
        goto L176
    L171:
        r127 = 0;
        goto L172
    L167:
        r124 = 0;
        goto L168
    L163:
        r121 = 0;
        goto L164
    L159:
        r118 = 0;
        goto L160
    L155:
        r115 = 0;
        goto L156
    L151:
        r112 = 0;
        goto L152
    L147:
        r109 = 0;
        goto L148
    L143:
        r106 = 0;
        goto L144
    L139:
        r103 = 0;
        goto L140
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
    L193:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.ID = this.ID.longValue();
        r0.GIType = this.GIType.longValue();
        r0.Ver = this.Ver.longValue();
        r0.GID = this.GID;
        r0.Name = this.Name;
        r0.SURL = this.SURL;
        r0.RURL = this.RURL;
        r0.BColor = this.BColor;
        r0.BDesc = this.BDesc;
        r0.Rules = Internal.copyOf(this.Rules);
        r0.MinPCount = this.MinPCount.longValue();
        r0.Barrage = this.Barrage.booleanValue();
        r0.RuleBgURL = this.RuleBgURL;
        r0.SvgaURL2 = this.SvgaURL2;
        r0.SvgaURL3 = this.SvgaURL3;
        r0.TPreURL = this.TPreURL;
        r0.TTmpDyURL = this.TTmpDyURL;
        r0.TTmpStURL = this.TTmpStURL;
        r0.GoldDST = this.GoldDST.longValue();
        r0.GoldDET = this.GoldDET.longValue();
        r0.ConType = this.ConType.longValue();
        r0.RoomTemplate = this.RoomTemplate.longValue();
        r0.PCount = this.PCount.longValue();
        r0.VType = this.VType.longValue();
        r0.MinAppVer = this.MinAppVer.longValue();
        r0.Horizontal = this.Horizontal.booleanValue();
        r0.Mode = this.Mode.longValue();
        r0.SubMode = this.SubMode.longValue();
        r0.QuickMatch = this.QuickMatch.booleanValue();
        r0.Pkg = this.Pkg;
        r0.MultiMode = this.MultiMode;
        r0.gameAbInfo = this.gameAbInfo;
        r0.tagMaps = Internal.copyOf(this.tagMaps);
        r0.KeyNoteDesc = this.KeyNoteDesc.booleanValue();
        r0.IsAr = this.IsAr.booleanValue();
        r0.BannerLowIng = this.BannerLowIng;
        r0.SingleGameExtInfo = this.SingleGameExtInfo;
        r0.GameBackGroundImg = this.GameBackGroundImg;
        r0.Flags = this.Flags.longValue();
        r0.FlagsURL = this.FlagsURL;
        r0.SupportFullScreen = this.SupportFullScreen.booleanValue();
        r0.IsFirstLaunch = this.IsFirstLaunch.booleanValue();
        r0.VideoCoverEnt = this.VideoCoverEnt;
        r0.BiggerBgUrl = this.BiggerBgUrl;
        r0.IsOutterGame = this.IsOutterGame.booleanValue();
        r0.QuickJoin = this.QuickJoin.booleanValue();
        r0.IsPopupGame = this.IsPopupGame.booleanValue();
        r0.PopupsProportion = this.PopupsProportion;
        r0.net_ihago_rec_srv_home_VoiceGameMode = this.net_ihago_rec_srv_home_VoiceGameMode.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
