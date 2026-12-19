package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GamePkgInfo extends AndroidMessage<GamePkgInfo, Builder> {
    public static final ProtoAdapter<GamePkgInfo> ADAPTER = null;
    public static final Parcelable.Creator<GamePkgInfo> CREATOR = null;
    public static final String DEFAULT_DEFLANG = "";
    public static final Long DEFAULT_DEVTYPE = null;
    public static final Boolean DEFAULT_GRAYENABLE = null;
    public static final String DEFAULT_MD5 = "";
    public static final Long DEFAULT_MINCOMPATIBLEVER = null;
    public static final String DEFAULT_PKGURL = "";
    public static final String DEFAULT_VER = "";
    public static final String DEFAULT_VERNAME = "";
    public static final String DEFAULT_YUNGAMEPKGNAME = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String DefLang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long DevType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean GrayEnAble;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> LangList;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String MD5;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long MinCompatibleVer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String PkgURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String Ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String VerName;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String YunGamePkgName;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> YunGamePkgNames;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> common_pack_gids;

    public static final class Builder extends Message.Builder<GamePkgInfo, Builder> {
        public String DefLang;
        public long DevType;
        public boolean GrayEnAble;
        public List<String> LangList;
        public String MD5;
        public long MinCompatibleVer;
        public String PkgURL;
        public String Ver;
        public String VerName;
        public String YunGamePkgName;
        public List<String> YunGamePkgNames;
        public List<String> common_pack_gids;

        public Builder() {
            this.LangList = Internal.newMutableList();
            this.YunGamePkgNames = Internal.newMutableList();
            this.common_pack_gids = Internal.newMutableList();
        }

        public Builder DefLang(String r1) {
            this.DefLang = r1;
            return this;
        }

        public Builder DevType(Long r3) {
            this.DevType = r3.longValue();
            return this;
        }

        public Builder GrayEnAble(Boolean r1) {
            this.GrayEnAble = r1.booleanValue();
            return this;
        }

        public Builder LangList(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.LangList = r1;
            return this;
        }

        public Builder MD5(String r1) {
            this.MD5 = r1;
            return this;
        }

        public Builder MinCompatibleVer(Long r3) {
            this.MinCompatibleVer = r3.longValue();
            return this;
        }

        public Builder PkgURL(String r1) {
            this.PkgURL = r1;
            return this;
        }

        public Builder Ver(String r1) {
            this.Ver = r1;
            return this;
        }

        public Builder VerName(String r1) {
            this.VerName = r1;
            return this;
        }

        public Builder YunGamePkgName(String r1) {
            this.YunGamePkgName = r1;
            return this;
        }

        public Builder YunGamePkgNames(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.YunGamePkgNames = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GamePkgInfo build() {
            return new GamePkgInfo(Long.valueOf(this.DevType), this.PkgURL, this.Ver, this.MD5, this.DefLang, this.LangList, Boolean.valueOf(this.GrayEnAble), this.YunGamePkgName, Long.valueOf(this.MinCompatibleVer), this.YunGamePkgNames, this.VerName, this.common_pack_gids, super.buildUnknownFields());
        }

        public Builder common_pack_gids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.common_pack_gids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GamePkgInfo> r0 = ProtoAdapter.newMessageAdapter(GamePkgInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DEVTYPE = 0L;
        DEFAULT_GRAYENABLE = Boolean.FALSE;
        DEFAULT_MINCOMPATIBLEVER = 0L;
    }

    public GamePkgInfo(Long r15, String r16, String r17, String r18, String r19, List<String> r20, Boolean r21, String r22, Long r23, List<String> r24, String r25, List<String> r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public GamePkgInfo(Long r2, String r3, String r4, String r5, String r6, List<String> r7, Boolean r8, String r9, Long r10, List<String> r11, String r12, List<String> r13, ByteString r14) {
        super(ADAPTER, r14);
        this.DevType = r2;
        this.PkgURL = r3;
        this.Ver = r4;
        this.MD5 = r5;
        this.DefLang = r6;
        this.LangList = Internal.immutableCopyOf("LangList", r7);
        this.GrayEnAble = r8;
        this.YunGamePkgName = r9;
        this.MinCompatibleVer = r10;
        this.YunGamePkgNames = Internal.immutableCopyOf("YunGamePkgNames", r11);
        this.VerName = r12;
        this.common_pack_gids = Internal.immutableCopyOf("common_pack_gids", r13);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GamePkgInfo) == true) goto L8;
        return false;
    L8:
        GamePkgInfo r6 = (GamePkgInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.DevType, r6.DevType) == false) goto L35;
        if (Internal.equals(this.PkgURL, r6.PkgURL) == false) goto L35;
        if (Internal.equals(this.Ver, r6.Ver) == false) goto L35;
        if (Internal.equals(this.MD5, r6.MD5) == false) goto L35;
        if (Internal.equals(this.DefLang, r6.DefLang) == false) goto L35;
        if (this.LangList.equals(r6.LangList) == false) goto L35;
        if (Internal.equals(this.GrayEnAble, r6.GrayEnAble) == false) goto L35;
        if (Internal.equals(this.YunGamePkgName, r6.YunGamePkgName) == false) goto L35;
        if (Internal.equals(this.MinCompatibleVer, r6.MinCompatibleVer) == false) goto L35;
        if (this.YunGamePkgNames.equals(r6.YunGamePkgNames) == false) goto L35;
        if (Internal.equals(this.VerName, r6.VerName) == false) goto L35;
        if (this.common_pack_gids.equals(r6.common_pack_gids) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.DevType;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.PkgURL;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.Ver;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.MD5;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.DefLang;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.LangList.hashCode()) * 37;
        Boolean r18 = this.GrayEnAble;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.YunGamePkgName;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.MinCompatibleVer;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.YunGamePkgNames.hashCode()) * 37;
        String r27 = this.VerName;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = ((r26 + r3) * 37) + this.common_pack_gids.hashCode();
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.DevType = this.DevType.longValue();
        r0.PkgURL = this.PkgURL;
        r0.Ver = this.Ver;
        r0.MD5 = this.MD5;
        r0.DefLang = this.DefLang;
        r0.LangList = Internal.copyOf(this.LangList);
        r0.GrayEnAble = this.GrayEnAble.booleanValue();
        r0.YunGamePkgName = this.YunGamePkgName;
        r0.MinCompatibleVer = this.MinCompatibleVer.longValue();
        r0.YunGamePkgNames = Internal.copyOf(this.YunGamePkgNames);
        r0.VerName = this.VerName;
        r0.common_pack_gids = Internal.copyOf(this.common_pack_gids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
