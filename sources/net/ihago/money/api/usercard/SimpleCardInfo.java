package net.ihago.money.api.usercard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SimpleCardInfo extends AndroidMessage<SimpleCardInfo, Builder> {
    public static final ProtoAdapter<SimpleCardInfo> ADAPTER = null;
    public static final Parcelable.Creator<SimpleCardInfo> CREATOR = null;
    public static final Integer DEFAULT_CARD_TYPE = null;
    public static final String DEFAULT_DIY_TXT = "";
    public static final String DEFAULT_FID = "";
    public static final Integer DEFAULT_LEVEL = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_NOBLE_TYPE = null;
    public static final String DEFAULT_SUB_TYPE = "";
    public static final Integer DEFAULT_TRUE_LEVEL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer card_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String diy_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer noble_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer true_level;

    public static final class Builder extends Message.Builder<SimpleCardInfo, Builder> {
        public int card_type;
        public String diy_txt;
        public String fid;
        public int level;
        public String name;
        public int noble_type;
        public String sub_type;
        public int true_level;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SimpleCardInfo build() {
            return new SimpleCardInfo(Integer.valueOf(this.card_type), Integer.valueOf(this.level), this.sub_type, this.name, Integer.valueOf(this.true_level), this.diy_txt, Integer.valueOf(this.noble_type), this.fid, super.buildUnknownFields());
        }

        public Builder card_type(Integer r1) {
            this.card_type = r1.intValue();
            return this;
        }

        public Builder diy_txt(String r1) {
            this.diy_txt = r1;
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder noble_type(Integer r1) {
            this.noble_type = r1.intValue();
            return this;
        }

        public Builder sub_type(String r1) {
            this.sub_type = r1;
            return this;
        }

        public Builder true_level(Integer r1) {
            this.true_level = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SimpleCardInfo> r0 = ProtoAdapter.newMessageAdapter(SimpleCardInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CARD_TYPE = 0;
        DEFAULT_LEVEL = 0;
        DEFAULT_TRUE_LEVEL = 0;
        DEFAULT_NOBLE_TYPE = 0;
    }

    public SimpleCardInfo(Integer r11, Integer r12, String r13, String r14, Integer r15, String r16, Integer r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public SimpleCardInfo(Integer r2, Integer r3, String r4, String r5, Integer r6, String r7, Integer r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.card_type = r2;
        this.level = r3;
        this.sub_type = r4;
        this.name = r5;
        this.true_level = r6;
        this.diy_txt = r7;
        this.noble_type = r8;
        this.fid = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SimpleCardInfo) == true) goto L8;
        return false;
    L8:
        SimpleCardInfo r6 = (SimpleCardInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.card_type, r6.card_type) == false) goto L27;
        if (Internal.equals(this.level, r6.level) == false) goto L27;
        if (Internal.equals(this.sub_type, r6.sub_type) == false) goto L27;
        if (Internal.equals(this.name, r6.name) == false) goto L27;
        if (Internal.equals(this.true_level, r6.true_level) == false) goto L27;
        if (Internal.equals(this.diy_txt, r6.diy_txt) == false) goto L27;
        if (Internal.equals(this.noble_type, r6.noble_type) == false) goto L27;
        if (Internal.equals(this.fid, r6.fid) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.card_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.sub_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.true_level;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.diy_txt;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.noble_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.fid;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.card_type = this.card_type.intValue();
        r0.level = this.level.intValue();
        r0.sub_type = this.sub_type;
        r0.name = this.name;
        r0.true_level = this.true_level.intValue();
        r0.diy_txt = this.diy_txt;
        r0.noble_type = this.noble_type.intValue();
        r0.fid = this.fid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
