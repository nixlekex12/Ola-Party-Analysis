package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AwardWinnerInfoReq extends AndroidMessage<AwardWinnerInfoReq, Builder> {
    public static final ProtoAdapter<AwardWinnerInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<AwardWinnerInfoReq> CREATOR = null;
    public static final String DEFAULT_ADDRESS = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_OPERATOR = "";
    public static final String DEFAULT_PHONE_NUMBER = "";
    public static final Integer DEFAULT_TREASURE_ID = null;
    public static final Long DEFAULT_ZIP_CODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String address;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseReq#ADAPTER", tag = 1)
    public final BaseReq base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String phone_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer treasure_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long zip_code;

    public static final class Builder extends Message.Builder<AwardWinnerInfoReq, Builder> {
        public String address;
        public BaseReq base;
        public String name;
        public String operator;
        public String phone_number;
        public int treasure_id;
        public long zip_code;

        public Builder() {
        }

        public Builder address(String r1) {
            this.address = r1;
            return this;
        }

        public Builder base(BaseReq r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AwardWinnerInfoReq build() {
            return new AwardWinnerInfoReq(this.base, Integer.valueOf(this.treasure_id), this.name, this.phone_number, Long.valueOf(this.zip_code), this.address, this.operator, super.buildUnknownFields());
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
            return this;
        }

        public Builder phone_number(String r1) {
            this.phone_number = r1;
            return this;
        }

        public Builder treasure_id(Integer r1) {
            this.treasure_id = r1.intValue();
            return this;
        }

        public Builder zip_code(Long r3) {
            this.zip_code = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AwardWinnerInfoReq> r0 = ProtoAdapter.newMessageAdapter(AwardWinnerInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TREASURE_ID = 0;
        DEFAULT_ZIP_CODE = 0L;
    }

    public AwardWinnerInfoReq(BaseReq r10, Integer r11, String r12, String r13, Long r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public AwardWinnerInfoReq(BaseReq r2, Integer r3, String r4, String r5, Long r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.base = r2;
        this.treasure_id = r3;
        this.name = r4;
        this.phone_number = r5;
        this.zip_code = r6;
        this.address = r7;
        this.operator = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AwardWinnerInfoReq) == true) goto L8;
        return false;
    L8:
        AwardWinnerInfoReq r6 = (AwardWinnerInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L25;
        if (Internal.equals(this.treasure_id, r6.treasure_id) == false) goto L25;
        if (Internal.equals(this.name, r6.name) == false) goto L25;
        if (Internal.equals(this.phone_number, r6.phone_number) == false) goto L25;
        if (Internal.equals(this.zip_code, r6.zip_code) == false) goto L25;
        if (Internal.equals(this.address, r6.address) == false) goto L25;
        if (Internal.equals(this.operator, r6.operator) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        BaseReq r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.treasure_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.phone_number;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.zip_code;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.address;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.operator;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.base = this.base;
        r0.treasure_id = this.treasure_id.intValue();
        r0.name = this.name;
        r0.phone_number = this.phone_number;
        r0.zip_code = this.zip_code.longValue();
        r0.address = this.address;
        r0.operator = this.operator;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
