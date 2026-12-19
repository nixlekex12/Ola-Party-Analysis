package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MultiModeConf extends AndroidMessage<MultiModeConf, Builder> {
    public static final ProtoAdapter<MultiModeConf> ADAPTER = null;
    public static final Parcelable.Creator<MultiModeConf> CREATOR = null;
    public static final String DEFAULT_BGURL = "";
    public static final String DEFAULT_CARDIMGURL = "";
    public static final String DEFAULT_DESC = "";
    public static final Integer DEFAULT_GUIDETYPE = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_PLAYERCOUNT = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_TAGURL = "";
    public static final Integer DEFAULT_TEMPLATE = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String BgURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String CardImgURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String Desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer GuideType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String Icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String Name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer PlayerCount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer Status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String TagURL;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer Template;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<MultiModeConf, Builder> {
        public String BgURL;
        public String CardImgURL;
        public String Desc;
        public int GuideType;
        public String Icon;
        public String Name;
        public int PlayerCount;
        public int Status;
        public String TagURL;
        public int Template;

        public Builder() {
        }

        public Builder BgURL(String r1) {
            this.BgURL = r1;
            return this;
        }

        public Builder CardImgURL(String r1) {
            this.CardImgURL = r1;
            return this;
        }

        public Builder Desc(String r1) {
            this.Desc = r1;
            return this;
        }

        public Builder GuideType(Integer r1) {
            this.GuideType = r1.intValue();
            return this;
        }

        public Builder Icon(String r1) {
            this.Icon = r1;
            return this;
        }

        public Builder Name(String r1) {
            this.Name = r1;
            return this;
        }

        public Builder PlayerCount(Integer r1) {
            this.PlayerCount = r1.intValue();
            return this;
        }

        public Builder Status(Integer r1) {
            this.Status = r1.intValue();
            return this;
        }

        public Builder TagURL(String r1) {
            this.TagURL = r1;
            return this;
        }

        public Builder Template(Integer r1) {
            this.Template = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MultiModeConf build() {
            return new MultiModeConf(Integer.valueOf(this.Template), Integer.valueOf(this.PlayerCount), this.Name, this.Desc, this.CardImgURL, Integer.valueOf(this.GuideType), this.TagURL, Integer.valueOf(this.Status), this.BgURL, this.Icon, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<MultiModeConf> r0 = ProtoAdapter.newMessageAdapter(MultiModeConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEMPLATE = 0;
        DEFAULT_PLAYERCOUNT = 0;
        DEFAULT_GUIDETYPE = 0;
        DEFAULT_STATUS = 0;
    }

    public MultiModeConf(Integer r13, Integer r14, String r15, String r16, String r17, Integer r18, String r19, Integer r20, String r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public MultiModeConf(Integer r2, Integer r3, String r4, String r5, String r6, Integer r7, String r8, Integer r9, String r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.Template = r2;
        this.PlayerCount = r3;
        this.Name = r4;
        this.Desc = r5;
        this.CardImgURL = r6;
        this.GuideType = r7;
        this.TagURL = r8;
        this.Status = r9;
        this.BgURL = r10;
        this.Icon = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MultiModeConf) == true) goto L8;
        return false;
    L8:
        MultiModeConf r6 = (MultiModeConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.Template, r6.Template) == false) goto L31;
        if (Internal.equals(this.PlayerCount, r6.PlayerCount) == false) goto L31;
        if (Internal.equals(this.Name, r6.Name) == false) goto L31;
        if (Internal.equals(this.Desc, r6.Desc) == false) goto L31;
        if (Internal.equals(this.CardImgURL, r6.CardImgURL) == false) goto L31;
        if (Internal.equals(this.GuideType, r6.GuideType) == false) goto L31;
        if (Internal.equals(this.TagURL, r6.TagURL) == false) goto L31;
        if (Internal.equals(this.Status, r6.Status) == false) goto L31;
        if (Internal.equals(this.BgURL, r6.BgURL) == false) goto L31;
        if (Internal.equals(this.Icon, r6.Icon) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.Template;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.PlayerCount;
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
        String r15 = this.CardImgURL;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.GuideType;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.TagURL;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.Status;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.BgURL;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.Icon;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.Template = this.Template.intValue();
        r0.PlayerCount = this.PlayerCount.intValue();
        r0.Name = this.Name;
        r0.Desc = this.Desc;
        r0.CardImgURL = this.CardImgURL;
        r0.GuideType = this.GuideType.intValue();
        r0.TagURL = this.TagURL;
        r0.Status = this.Status.intValue();
        r0.BgURL = this.BgURL;
        r0.Icon = this.Icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
