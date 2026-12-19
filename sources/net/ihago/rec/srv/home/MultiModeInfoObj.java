package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MultiModeInfoObj extends AndroidMessage<MultiModeInfoObj, Builder> {
    public static final ProtoAdapter<MultiModeInfoObj> ADAPTER = null;
    public static final Parcelable.Creator<MultiModeInfoObj> CREATOR = null;
    public static final String DEFAULT_CARDIMGURL = "";
    public static final String DEFAULT_DESC = "";
    public static final Integer DEFAULT_GUIDETYPE = null;
    public static final String DEFAULT_IMBGURL = "";
    public static final String DEFAULT_MATCHIMGURL = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_PLAYERCOUNT = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_TEMPLATE = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String Desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String Name;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cardImgUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer guideType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String imBgUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String matchImgUrl;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer playerCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer template;

    public static final class Builder extends Message.Builder<MultiModeInfoObj, Builder> {
        public String Desc;
        public String Name;
        public String cardImgUrl;
        public int guideType;
        public String imBgUrl;
        public String matchImgUrl;
        public int playerCount;
        public int status;
        public int template;

        public Builder() {
        }

        public Builder Desc(String r1) {
            this.Desc = r1;
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MultiModeInfoObj build() {
            return new MultiModeInfoObj(this.matchImgUrl, this.imBgUrl, Integer.valueOf(this.template), Integer.valueOf(this.playerCount), this.Name, this.Desc, this.cardImgUrl, Integer.valueOf(this.guideType), Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder cardImgUrl(String r1) {
            this.cardImgUrl = r1;
            return this;
        }

        public Builder guideType(Integer r1) {
            this.guideType = r1.intValue();
            return this;
        }

        public Builder imBgUrl(String r1) {
            this.imBgUrl = r1;
            return this;
        }

        public Builder matchImgUrl(String r1) {
            this.matchImgUrl = r1;
            return this;
        }

        public Builder playerCount(Integer r1) {
            this.playerCount = r1.intValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder template(Integer r1) {
            this.template = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MultiModeInfoObj> r0 = ProtoAdapter.newMessageAdapter(MultiModeInfoObj.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEMPLATE = 0;
        DEFAULT_PLAYERCOUNT = 0;
        DEFAULT_GUIDETYPE = 0;
        DEFAULT_STATUS = 0;
    }

    public MultiModeInfoObj(String r12, String r13, Integer r14, Integer r15, String r16, String r17, String r18, Integer r19, Integer r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public MultiModeInfoObj(String r2, String r3, Integer r4, Integer r5, String r6, String r7, String r8, Integer r9, Integer r10, ByteString r11) {
        super(ADAPTER, r11);
        this.matchImgUrl = r2;
        this.imBgUrl = r3;
        this.template = r4;
        this.playerCount = r5;
        this.Name = r6;
        this.Desc = r7;
        this.cardImgUrl = r8;
        this.guideType = r9;
        this.status = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MultiModeInfoObj) == true) goto L8;
        return false;
    L8:
        MultiModeInfoObj r6 = (MultiModeInfoObj) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.matchImgUrl, r6.matchImgUrl) == false) goto L29;
        if (Internal.equals(this.imBgUrl, r6.imBgUrl) == false) goto L29;
        if (Internal.equals(this.template, r6.template) == false) goto L29;
        if (Internal.equals(this.playerCount, r6.playerCount) == false) goto L29;
        if (Internal.equals(this.Name, r6.Name) == false) goto L29;
        if (Internal.equals(this.Desc, r6.Desc) == false) goto L29;
        if (Internal.equals(this.cardImgUrl, r6.cardImgUrl) == false) goto L29;
        if (Internal.equals(this.guideType, r6.guideType) == false) goto L29;
        if (Internal.equals(this.status, r6.status) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.matchImgUrl;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.imBgUrl;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.template;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.playerCount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.Name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.Desc;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cardImgUrl;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.guideType;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.status;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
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
        r0.matchImgUrl = this.matchImgUrl;
        r0.imBgUrl = this.imBgUrl;
        r0.template = this.template.intValue();
        r0.playerCount = this.playerCount.intValue();
        r0.Name = this.Name;
        r0.Desc = this.Desc;
        r0.cardImgUrl = this.cardImgUrl;
        r0.guideType = this.guideType.intValue();
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
