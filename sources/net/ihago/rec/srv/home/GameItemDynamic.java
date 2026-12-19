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
public final class GameItemDynamic extends AndroidMessage<GameItemDynamic, Builder> {
    public static final ProtoAdapter<GameItemDynamic> ADAPTER = null;
    public static final Parcelable.Creator<GameItemDynamic> CREATOR = null;
    public static final String DEFAULT_ACTSVGA = "";
    public static final String DEFAULT_BANNERIMGURL = "";
    public static final String DEFAULT_CHANGAMEDESC = "";
    public static final String DEFAULT_DOWNLOADTXT = "";
    public static final Long DEFAULT_FLAGS = null;
    public static final String DEFAULT_FLAGSURL = "";
    public static final Boolean DEFAULT_GOLDMODE = null;
    public static final Boolean DEFAULT_HIDE = null;
    public static final Boolean DEFAULT_ISBANNER = null;
    public static final Long DEFAULT_NPCOUNT = null;
    public static final Boolean DEFAULT_SHOWFORRANDROOM = null;
    public static final String DEFAULT_UPDATETIME = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ActSVGA;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String ChanGameDesc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long Flags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String FlagsURL;

    @WireField(adapter = "net.ihago.rec.srv.home.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<UserInfo> FriendAvatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean GoldMode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean Hide;

    @WireField(adapter = "net.ihago.rec.srv.home.CommonLabel#ADAPTER", tag = 50)
    public final CommonLabel Label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long NPCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 51)
    public final Boolean ShowForRandRoom;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 54)
    public final String bannerImgUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 55)
    public final String downLoadTxt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 53)
    public final Boolean isBanner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 52)
    public final String updateTime;

    public static final class Builder extends Message.Builder<GameItemDynamic, Builder> {
        public String ActSVGA;
        public String ChanGameDesc;
        public long Flags;
        public String FlagsURL;
        public List<UserInfo> FriendAvatar;
        public boolean GoldMode;
        public boolean Hide;
        public CommonLabel Label;
        public long NPCount;
        public boolean ShowForRandRoom;
        public String bannerImgUrl;
        public String downLoadTxt;
        public boolean isBanner;
        public String updateTime;

        public Builder() {
            this.FriendAvatar = Internal.newMutableList();
        }

        public Builder ActSVGA(String r1) {
            this.ActSVGA = r1;
            return this;
        }

        public Builder ChanGameDesc(String r1) {
            this.ChanGameDesc = r1;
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

        public Builder FriendAvatar(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.FriendAvatar = r1;
            return this;
        }

        public Builder GoldMode(Boolean r1) {
            this.GoldMode = r1.booleanValue();
            return this;
        }

        public Builder Hide(Boolean r1) {
            this.Hide = r1.booleanValue();
            return this;
        }

        public Builder Label(CommonLabel r1) {
            this.Label = r1;
            return this;
        }

        public Builder NPCount(Long r3) {
            this.NPCount = r3.longValue();
            return this;
        }

        public Builder ShowForRandRoom(Boolean r1) {
            this.ShowForRandRoom = r1.booleanValue();
            return this;
        }

        public Builder bannerImgUrl(String r1) {
            this.bannerImgUrl = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameItemDynamic build() {
            return new GameItemDynamic(Long.valueOf(this.Flags), this.FlagsURL, Boolean.valueOf(this.Hide), Boolean.valueOf(this.GoldMode), this.FriendAvatar, Long.valueOf(this.NPCount), this.ActSVGA, this.ChanGameDesc, this.Label, Boolean.valueOf(this.ShowForRandRoom), this.updateTime, Boolean.valueOf(this.isBanner), this.bannerImgUrl, this.downLoadTxt, super.buildUnknownFields());
        }

        public Builder downLoadTxt(String r1) {
            this.downLoadTxt = r1;
            return this;
        }

        public Builder isBanner(Boolean r1) {
            this.isBanner = r1.booleanValue();
            return this;
        }

        public Builder updateTime(String r1) {
            this.updateTime = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GameItemDynamic> r0 = ProtoAdapter.newMessageAdapter(GameItemDynamic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FLAGS = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HIDE = r1;
        DEFAULT_GOLDMODE = r1;
        DEFAULT_NPCOUNT = 0L;
        DEFAULT_SHOWFORRANDROOM = r1;
        DEFAULT_ISBANNER = r1;
    }

    public GameItemDynamic(Long r17, String r18, Boolean r19, Boolean r20, List<UserInfo> r21, Long r22, String r23, String r24, CommonLabel r25, Boolean r26, String r27, Boolean r28, String r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public GameItemDynamic(Long r4, String r5, Boolean r6, Boolean r7, List<UserInfo> r8, Long r9, String r10, String r11, CommonLabel r12, Boolean r13, String r14, Boolean r15, String r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.Flags = r4;
        this.FlagsURL = r5;
        this.Hide = r6;
        this.GoldMode = r7;
        this.FriendAvatar = Internal.immutableCopyOf("FriendAvatar", r8);
        this.NPCount = r9;
        this.ActSVGA = r10;
        this.ChanGameDesc = r11;
        this.Label = r12;
        this.ShowForRandRoom = r13;
        this.updateTime = r14;
        this.isBanner = r15;
        this.bannerImgUrl = r16;
        this.downLoadTxt = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameItemDynamic) == true) goto L8;
        return false;
    L8:
        GameItemDynamic r6 = (GameItemDynamic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.Flags, r6.Flags) == false) goto L39;
        if (Internal.equals(this.FlagsURL, r6.FlagsURL) == false) goto L39;
        if (Internal.equals(this.Hide, r6.Hide) == false) goto L39;
        if (Internal.equals(this.GoldMode, r6.GoldMode) == false) goto L39;
        if (this.FriendAvatar.equals(r6.FriendAvatar) == false) goto L39;
        if (Internal.equals(this.NPCount, r6.NPCount) == false) goto L39;
        if (Internal.equals(this.ActSVGA, r6.ActSVGA) == false) goto L39;
        if (Internal.equals(this.ChanGameDesc, r6.ChanGameDesc) == false) goto L39;
        if (Internal.equals(this.Label, r6.Label) == false) goto L39;
        if (Internal.equals(this.ShowForRandRoom, r6.ShowForRandRoom) == false) goto L39;
        if (Internal.equals(this.updateTime, r6.updateTime) == false) goto L39;
        if (Internal.equals(this.isBanner, r6.isBanner) == false) goto L39;
        if (Internal.equals(this.bannerImgUrl, r6.bannerImgUrl) == false) goto L39;
        if (Internal.equals(this.downLoadTxt, r6.downLoadTxt) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.Flags;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.FlagsURL;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.Hide;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.GoldMode;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.FriendAvatar.hashCode()) * 37;
        Long r15 = this.NPCount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.ActSVGA;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.ChanGameDesc;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        CommonLabel r24 = this.Label;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.ShowForRandRoom;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.updateTime;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.isBanner;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.bannerImgUrl;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.downLoadTxt;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.Flags = this.Flags.longValue();
        r0.FlagsURL = this.FlagsURL;
        r0.Hide = this.Hide.booleanValue();
        r0.GoldMode = this.GoldMode.booleanValue();
        r0.FriendAvatar = Internal.copyOf(this.FriendAvatar);
        r0.NPCount = this.NPCount.longValue();
        r0.ActSVGA = this.ActSVGA;
        r0.ChanGameDesc = this.ChanGameDesc;
        r0.Label = this.Label;
        r0.ShowForRandRoom = this.ShowForRandRoom.booleanValue();
        r0.updateTime = this.updateTime;
        r0.isBanner = this.isBanner.booleanValue();
        r0.bannerImgUrl = this.bannerImgUrl;
        r0.downLoadTxt = this.downLoadTxt;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
