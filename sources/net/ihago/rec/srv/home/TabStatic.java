package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TabStatic extends AndroidMessage<TabStatic, Builder> {
    public static final ProtoAdapter<TabStatic> ADAPTER = null;
    public static final Parcelable.Creator<TabStatic> CREATOR = null;
    public static final Long DEFAULT_AD_LOC_ID = null;
    public static final String DEFAULT_BGCOLOR = "";
    public static final String DEFAULT_BGURL = "";
    public static final Integer DEFAULT_CONTENT_TYPE = null;
    public static final Boolean DEFAULT_CROSSSLIP = null;
    public static final String DEFAULT_DESC = "";
    public static final String DEFAULT_GOLDPREBGURL = "";
    public static final String DEFAULT_GOLDPREICON = "";
    public static final String DEFAULT_GOLDPRENAME = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_IMGURL = "";
    public static final Boolean DEFAULT_ISGOLD = null;
    public static final Long DEFAULT_ITEMPERROW = null;
    public static final String DEFAULT_JUMPURL = "";
    public static final Long DEFAULT_MAXCOLUMN = null;
    public static final Long DEFAULT_MAXROW = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_PAGESOURCE = null;
    public static final Long DEFAULT_SPECIALCETYPE = null;
    public static final String DEFAULT_SVGA = "";
    public static final TabTypeEnum DEFAULT_TABTYPE = null;
    public static final Long DEFAULT_TID = null;
    public static final Long DEFAULT_UITYPE = null;
    public static final Boolean DEFAULT_USE_ALGO = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String BgColor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String BgURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String Desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String GoldPreBgURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String GoldPreIcon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String GoldPreName;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String Icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String ImgUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean IsGold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long ItemPerRow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long MaxColumn;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long MaxRow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String Name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long SpecialCEType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String Svga;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long TID;

    @WireField(adapter = "net.ihago.rec.srv.home.TabTypeEnum#ADAPTER", tag = 16)
    public final TabTypeEnum TabType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long UIType;
    private int _TabType_value;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long ad_loc_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 23)
    public final Integer content_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean crossSlip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String jumpUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long pageSource;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 24)
    public final Boolean use_algo;

    public static final class Builder extends Message.Builder<TabStatic, Builder> {
        public String BgColor;
        public String BgURL;
        public String Desc;
        public String GoldPreBgURL;
        public String GoldPreIcon;
        public String GoldPreName;
        public String Icon;
        public String ImgUrl;
        public boolean IsGold;
        public long ItemPerRow;
        public long MaxColumn;
        public long MaxRow;
        public String Name;
        public long SpecialCEType;
        public String Svga;
        public long TID;
        public TabTypeEnum TabType;
        public long UIType;
        private int _TabType_value;
        public long ad_loc_id;
        public int content_type;
        public boolean crossSlip;
        public String jumpUrl;
        public long pageSource;
        public boolean use_algo;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._TabType_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._TabType_value = r1;
            return r1;
        }

        public Builder BgColor(String r1) {
            this.BgColor = r1;
            return this;
        }

        public Builder BgURL(String r1) {
            this.BgURL = r1;
            return this;
        }

        public Builder Desc(String r1) {
            this.Desc = r1;
            return this;
        }

        public Builder GoldPreBgURL(String r1) {
            this.GoldPreBgURL = r1;
            return this;
        }

        public Builder GoldPreIcon(String r1) {
            this.GoldPreIcon = r1;
            return this;
        }

        public Builder GoldPreName(String r1) {
            this.GoldPreName = r1;
            return this;
        }

        public Builder Icon(String r1) {
            this.Icon = r1;
            return this;
        }

        public Builder ImgUrl(String r1) {
            this.ImgUrl = r1;
            return this;
        }

        public Builder IsGold(Boolean r1) {
            this.IsGold = r1.booleanValue();
            return this;
        }

        public Builder ItemPerRow(Long r3) {
            this.ItemPerRow = r3.longValue();
            return this;
        }

        public Builder MaxColumn(Long r3) {
            this.MaxColumn = r3.longValue();
            return this;
        }

        public Builder MaxRow(Long r3) {
            this.MaxRow = r3.longValue();
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        public Builder SpecialCEType(Long r3) {
            this.SpecialCEType = r3.longValue();
            return this;
        }

        public Builder Svga(String r1) {
            this.Svga = r1;
            return this;
        }

        public Builder TID(Long r3) {
            this.TID = r3.longValue();
            return this;
        }

        public Builder TabType(TabTypeEnum r2) {
            this.TabType = r2;
            if (r2 == TabTypeEnum.UNRECOGNIZED) goto L5;
            this._TabType_value = r2.getValue();
        L5:
            return this;
        }

        public Builder UIType(Long r3) {
            this.UIType = r3.longValue();
            return this;
        }

        public Builder ad_loc_id(Long r3) {
            this.ad_loc_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TabStatic build() {
            return new TabStatic(this, super.buildUnknownFields());
        }

        public Builder content_type(Integer r1) {
            this.content_type = r1.intValue();
            return this;
        }

        public Builder crossSlip(Boolean r1) {
            this.crossSlip = r1.booleanValue();
            return this;
        }

        public Builder jumpUrl(String r1) {
            this.jumpUrl = r1;
            return this;
        }

        public Builder pageSource(Long r3) {
            this.pageSource = r3.longValue();
            return this;
        }

        public Builder use_algo(Boolean r1) {
            this.use_algo = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TabStatic> r0 = ProtoAdapter.newMessageAdapter(TabStatic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TID = 0L;
        DEFAULT_UITYPE = 0L;
        DEFAULT_ITEMPERROW = 0L;
        DEFAULT_MAXROW = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ISGOLD = r1;
        DEFAULT_TABTYPE = TabTypeEnum.TabNone;
        DEFAULT_MAXCOLUMN = 0L;
        DEFAULT_SPECIALCETYPE = 0L;
        DEFAULT_PAGESOURCE = 0L;
        DEFAULT_CROSSSLIP = r1;
        DEFAULT_AD_LOC_ID = 0L;
        DEFAULT_CONTENT_TYPE = 0;
        DEFAULT_USE_ALGO = r1;
    }

    public TabStatic(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._TabType_value = DEFAULT_TABTYPE.getValue();
        this.TID = Long.valueOf(r3.TID);
        this.UIType = Long.valueOf(r3.UIType);
        this.Name = r3.Name;
        this.Desc = r3.Desc;
        this.Icon = r3.Icon;
        this.BgURL = r3.BgURL;
        this.BgColor = r3.BgColor;
        this.ItemPerRow = Long.valueOf(r3.ItemPerRow);
        this.MaxRow = Long.valueOf(r3.MaxRow);
        this.ImgUrl = r3.ImgUrl;
        this.Svga = r3.Svga;
        this.IsGold = Boolean.valueOf(r3.IsGold);
        this.GoldPreName = r3.GoldPreName;
        this.GoldPreIcon = r3.GoldPreIcon;
        this.GoldPreBgURL = r3.GoldPreBgURL;
        this.TabType = r3.TabType;
        this._TabType_value = Builder.access$000(r3);
        this.MaxColumn = Long.valueOf(r3.MaxColumn);
        this.SpecialCEType = Long.valueOf(r3.SpecialCEType);
        this.pageSource = Long.valueOf(r3.pageSource);
        this.crossSlip = Boolean.valueOf(r3.crossSlip);
        this.jumpUrl = r3.jumpUrl;
        this.ad_loc_id = Long.valueOf(r3.ad_loc_id);
        this.content_type = Integer.valueOf(r3.content_type);
        this.use_algo = Boolean.valueOf(r3.use_algo);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TabStatic) == true) goto L8;
        return false;
    L8:
        TabStatic r6 = (TabStatic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L61:
        return false;
    L11:
        if (Internal.equals(this.TID, r6.TID) == false) goto L61;
        if (Internal.equals(this.UIType, r6.UIType) == false) goto L61;
        if (Internal.equals(this.Name, r6.Name) == false) goto L61;
        if (Internal.equals(this.Desc, r6.Desc) == false) goto L61;
        if (Internal.equals(this.Icon, r6.Icon) == false) goto L61;
        if (Internal.equals(this.BgURL, r6.BgURL) == false) goto L61;
        if (Internal.equals(this.BgColor, r6.BgColor) == false) goto L61;
        if (Internal.equals(this.ItemPerRow, r6.ItemPerRow) == false) goto L61;
        if (Internal.equals(this.MaxRow, r6.MaxRow) == false) goto L61;
        if (Internal.equals(this.ImgUrl, r6.ImgUrl) == false) goto L61;
        if (Internal.equals(this.Svga, r6.Svga) == false) goto L61;
        if (Internal.equals(this.IsGold, r6.IsGold) == false) goto L61;
        if (Internal.equals(this.GoldPreName, r6.GoldPreName) == false) goto L61;
        if (Internal.equals(this.GoldPreIcon, r6.GoldPreIcon) == false) goto L61;
        if (Internal.equals(this.GoldPreBgURL, r6.GoldPreBgURL) == false) goto L61;
        if (Internal.equals(this.TabType, r6.TabType) == false) goto L61;
        if (Internal.equals(Integer.valueOf(this._TabType_value), Integer.valueOf(r6._TabType_value)) == false) goto L61;
        if (Internal.equals(this.MaxColumn, r6.MaxColumn) == false) goto L61;
        if (Internal.equals(this.SpecialCEType, r6.SpecialCEType) == false) goto L61;
        if (Internal.equals(this.pageSource, r6.pageSource) == false) goto L61;
        if (Internal.equals(this.crossSlip, r6.crossSlip) == false) goto L61;
        if (Internal.equals(this.jumpUrl, r6.jumpUrl) == false) goto L61;
        if (Internal.equals(this.ad_loc_id, r6.ad_loc_id) == false) goto L61;
        if (Internal.equals(this.content_type, r6.content_type) == false) goto L61;
        if (Internal.equals(this.use_algo, r6.use_algo) == false) goto L61;
        return true;
    }

    public final int getTabTypeValue() {
        return this._TabType_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L101;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.TID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.UIType;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.Name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.Desc;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.Icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.BgURL;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.BgColor;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.ItemPerRow;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.MaxRow;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.ImgUrl;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.Svga;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.IsGold;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.GoldPreName;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.GoldPreIcon;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.GoldPreBgURL;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        TabTypeEnum r48 = this.TabType;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (((r47 + r49) * 37) + this._TabType_value) * 37;
        Long r51 = this.MaxColumn;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.SpecialCEType;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Long r57 = this.pageSource;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Boolean r60 = this.crossSlip;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.jumpUrl;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Long r66 = this.ad_loc_id;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Integer r69 = this.content_type;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Boolean r72 = this.use_algo;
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
        r0.TID = this.TID.longValue();
        r0.UIType = this.UIType.longValue();
        r0.Name = this.Name;
        r0.Desc = this.Desc;
        r0.Icon = this.Icon;
        r0.BgURL = this.BgURL;
        r0.BgColor = this.BgColor;
        r0.ItemPerRow = this.ItemPerRow.longValue();
        r0.MaxRow = this.MaxRow.longValue();
        r0.ImgUrl = this.ImgUrl;
        r0.Svga = this.Svga;
        r0.IsGold = this.IsGold.booleanValue();
        r0.GoldPreName = this.GoldPreName;
        r0.GoldPreIcon = this.GoldPreIcon;
        r0.GoldPreBgURL = this.GoldPreBgURL;
        r0.TabType = this.TabType;
        Builder.access$002(r0, this._TabType_value);
        r0.MaxColumn = this.MaxColumn.longValue();
        r0.SpecialCEType = this.SpecialCEType.longValue();
        r0.pageSource = this.pageSource.longValue();
        r0.crossSlip = this.crossSlip.booleanValue();
        r0.jumpUrl = this.jumpUrl;
        r0.ad_loc_id = this.ad_loc_id.longValue();
        r0.content_type = this.content_type.intValue();
        r0.use_algo = this.use_algo.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
