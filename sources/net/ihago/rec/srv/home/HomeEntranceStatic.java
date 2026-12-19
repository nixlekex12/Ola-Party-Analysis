package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HomeEntranceStatic extends AndroidMessage<HomeEntranceStatic, Builder> {
    public static final ProtoAdapter<HomeEntranceStatic> ADAPTER = null;
    public static final Parcelable.Creator<HomeEntranceStatic> CREATOR = null;
    public static final String DEFAULT_BCOLOR = "";
    public static final String DEFAULT_BDESC = "";
    public static final String DEFAULT_BIGGERBGURL = "";
    public static final String DEFAULT_CHATICONURL = "";
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_GOLDDET = null;
    public static final Long DEFAULT_GOLDDST = null;
    public static final Long DEFAULT_ID = null;
    public static final Boolean DEFAULT_KEYNOTEDESC = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_RURL = "";
    public static final String DEFAULT_SURL = "";
    public static final String DEFAULT_SVGAURL2 = "";
    public static final String DEFAULT_SVGAURL3 = "";
    public static final Long DEFAULT_VER = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String BColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String BDesc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String BiggerBgUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String ChatIconURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String GID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long GoldDET;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long GoldDST;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long ID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean KeyNoteDesc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String Name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String RURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String SURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String SvgaURL2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String SvgaURL3;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long Ver;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GameAbInfo#ADAPTER", tag = 15)
    public final GameAbInfo gameAbInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, String> tagMaps;

    @WireField(adapter = "net.ihago.rec.srv.home.VideoEntConf#ADAPTER", tag = 18)
    public final VideoEntConf teachingVideo;

    @WireField(adapter = "net.ihago.rec.srv.home.VideoEntConf#ADAPTER", tag = 16)
    public final VideoEntConf videoEntConf;

    public static final class Builder extends Message.Builder<HomeEntranceStatic, Builder> {
        public String BColor;
        public String BDesc;
        public String BiggerBgUrl;
        public String ChatIconURL;
        public String GID;
        public long GoldDET;
        public long GoldDST;
        public long ID;
        public boolean KeyNoteDesc;
        public String Name;
        public String RURL;
        public String SURL;
        public String SvgaURL2;
        public String SvgaURL3;
        public long Ver;
        public GameAbInfo gameAbInfo;
        public Map<String, String> tagMaps;
        public VideoEntConf teachingVideo;
        public VideoEntConf videoEntConf;

        public Builder() {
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

        public Builder BiggerBgUrl(String r1) {
            this.BiggerBgUrl = r1;
            return this;
        }

        public Builder ChatIconURL(String r1) {
            this.ChatIconURL = r1;
            return this;
        }

        public Builder GID(String r1) {
            this.GID = r1;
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

        public Builder ID(Long r3) {
            this.ID = r3.longValue();
            return this;
        }

        public Builder KeyNoteDesc(Boolean r1) {
            this.KeyNoteDesc = r1.booleanValue();
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        public Builder RURL(String r1) {
            this.RURL = r1;
            return this;
        }

        public Builder SURL(String r1) {
            this.SURL = r1;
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

        public Builder Ver(Long r3) {
            this.Ver = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HomeEntranceStatic build() {
            return new HomeEntranceStatic(this, super.buildUnknownFields());
        }

        public Builder gameAbInfo(GameAbInfo r1) {
            this.gameAbInfo = r1;
            return this;
        }

        public Builder tagMaps(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tagMaps = r1;
            return this;
        }

        public Builder teachingVideo(VideoEntConf r1) {
            this.teachingVideo = r1;
            return this;
        }

        public Builder videoEntConf(VideoEntConf r1) {
            this.videoEntConf = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<HomeEntranceStatic> r0 = ProtoAdapter.newMessageAdapter(HomeEntranceStatic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GOLDDST = 0L;
        DEFAULT_GOLDDET = 0L;
        DEFAULT_ID = 0L;
        DEFAULT_VER = 0L;
        DEFAULT_KEYNOTEDESC = Boolean.FALSE;
    }

    public HomeEntranceStatic(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.GID = r3.GID;
        this.Name = r3.Name;
        this.SURL = r3.SURL;
        this.RURL = r3.RURL;
        this.BColor = r3.BColor;
        this.BDesc = r3.BDesc;
        this.SvgaURL2 = r3.SvgaURL2;
        this.SvgaURL3 = r3.SvgaURL3;
        this.GoldDST = Long.valueOf(r3.GoldDST);
        this.GoldDET = Long.valueOf(r3.GoldDET);
        this.tagMaps = Internal.immutableCopyOf("tagMaps", r3.tagMaps);
        this.ID = Long.valueOf(r3.ID);
        this.Ver = Long.valueOf(r3.Ver);
        this.KeyNoteDesc = Boolean.valueOf(r3.KeyNoteDesc);
        this.gameAbInfo = r3.gameAbInfo;
        this.videoEntConf = r3.videoEntConf;
        this.BiggerBgUrl = r3.BiggerBgUrl;
        this.teachingVideo = r3.teachingVideo;
        this.ChatIconURL = r3.ChatIconURL;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HomeEntranceStatic) == true) goto L8;
        return false;
    L8:
        HomeEntranceStatic r6 = (HomeEntranceStatic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L49:
        return false;
    L11:
        if (Internal.equals(this.GID, r6.GID) == false) goto L49;
        if (Internal.equals(this.Name, r6.Name) == false) goto L49;
        if (Internal.equals(this.SURL, r6.SURL) == false) goto L49;
        if (Internal.equals(this.RURL, r6.RURL) == false) goto L49;
        if (Internal.equals(this.BColor, r6.BColor) == false) goto L49;
        if (Internal.equals(this.BDesc, r6.BDesc) == false) goto L49;
        if (Internal.equals(this.SvgaURL2, r6.SvgaURL2) == false) goto L49;
        if (Internal.equals(this.SvgaURL3, r6.SvgaURL3) == false) goto L49;
        if (Internal.equals(this.GoldDST, r6.GoldDST) == false) goto L49;
        if (Internal.equals(this.GoldDET, r6.GoldDET) == false) goto L49;
        if (this.tagMaps.equals(r6.tagMaps) == false) goto L49;
        if (Internal.equals(this.ID, r6.ID) == false) goto L49;
        if (Internal.equals(this.Ver, r6.Ver) == false) goto L49;
        if (Internal.equals(this.KeyNoteDesc, r6.KeyNoteDesc) == false) goto L49;
        if (Internal.equals(this.gameAbInfo, r6.gameAbInfo) == false) goto L49;
        if (Internal.equals(this.videoEntConf, r6.videoEntConf) == false) goto L49;
        if (Internal.equals(this.BiggerBgUrl, r6.BiggerBgUrl) == false) goto L49;
        if (Internal.equals(this.teachingVideo, r6.teachingVideo) == false) goto L49;
        if (Internal.equals(this.ChatIconURL, r6.ChatIconURL) == false) goto L49;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L77;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.GID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.Name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.SURL;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.RURL;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.BColor;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.BDesc;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.SvgaURL2;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.SvgaURL3;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.GoldDST;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.GoldDET;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (((r29 + r31) * 37) + this.tagMaps.hashCode()) * 37;
        Long r33 = this.ID;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.Ver;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.KeyNoteDesc;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        GameAbInfo r42 = this.gameAbInfo;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        VideoEntConf r45 = this.videoEntConf;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.BiggerBgUrl;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        VideoEntConf r51 = this.teachingVideo;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.ChatIconURL;
        if (r54 == null) goto L75;
        r3 = r54.hashCode();
    L75:
        int r55 = r53 + r3;
        this.hashCode = r55;
        return r55;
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
    L77:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.GID = this.GID;
        r0.Name = this.Name;
        r0.SURL = this.SURL;
        r0.RURL = this.RURL;
        r0.BColor = this.BColor;
        r0.BDesc = this.BDesc;
        r0.SvgaURL2 = this.SvgaURL2;
        r0.SvgaURL3 = this.SvgaURL3;
        r0.GoldDST = this.GoldDST.longValue();
        r0.GoldDET = this.GoldDET.longValue();
        r0.tagMaps = Internal.copyOf(this.tagMaps);
        r0.ID = this.ID.longValue();
        r0.Ver = this.Ver.longValue();
        r0.KeyNoteDesc = this.KeyNoteDesc.booleanValue();
        r0.gameAbInfo = this.gameAbInfo;
        r0.videoEntConf = this.videoEntConf;
        r0.BiggerBgUrl = this.BiggerBgUrl;
        r0.teachingVideo = this.teachingVideo;
        r0.ChatIconURL = this.ChatIconURL;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
