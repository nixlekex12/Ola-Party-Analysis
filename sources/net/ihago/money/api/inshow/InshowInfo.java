package net.ihago.money.api.inshow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InshowInfo extends AndroidMessage<InshowInfo, Builder> {
    public static final ProtoAdapter<InshowInfo> ADAPTER = null;
    public static final Parcelable.Creator<InshowInfo> CREATOR = null;
    public static final Integer DEFAULT_AMOUNT = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Long DEFAULT_EXPIRE_SECS = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final Integer DEFAULT_INSHOW_ID = null;
    public static final InshowType DEFAULT_INSHOW_TYPE = null;
    public static final Integer DEFAULT_IS_WEAR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _inshow_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long expire_secs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer inshow_id;

    @WireField(adapter = "net.ihago.money.api.inshow.InshowType#ADAPTER", tag = 2)
    public final InshowType inshow_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer is_wear;

    public static final class Builder extends Message.Builder<InshowInfo, Builder> {
        private int _inshow_type_value;
        public int amount;
        public long create_time;
        public long expire_secs;
        public long expire_time;
        public int inshow_id;
        public InshowType inshow_type;
        public int is_wear;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._inshow_type_value = r1;
            return r1;
        }

        public Builder amount(Integer r1) {
            this.amount = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InshowInfo build() {
            return new InshowInfo(Integer.valueOf(this.inshow_id), this.inshow_type, this._inshow_type_value, Integer.valueOf(this.amount), Long.valueOf(this.create_time), Long.valueOf(this.expire_time), Integer.valueOf(this.is_wear), Long.valueOf(this.expire_secs), super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder expire_secs(Long r3) {
            this.expire_secs = r3.longValue();
            return this;
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder inshow_id(Integer r1) {
            this.inshow_id = r1.intValue();
            return this;
        }

        public Builder inshow_type(InshowType r2) {
            this.inshow_type = r2;
            if (r2 == InshowType.UNRECOGNIZED) goto L5;
            this._inshow_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder is_wear(Integer r1) {
            this.is_wear = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InshowInfo> r0 = ProtoAdapter.newMessageAdapter(InshowInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INSHOW_ID = 0;
        DEFAULT_INSHOW_TYPE = InshowType.NONE;
        DEFAULT_AMOUNT = 0;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_EXPIRE_TIME = 0L;
        DEFAULT_IS_WEAR = 0;
        DEFAULT_EXPIRE_SECS = 0L;
    }

    public InshowInfo(Integer r11, InshowType r12, int r13, Integer r14, Long r15, Long r16, Integer r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public InshowInfo(Integer r2, InshowType r3, int r4, Integer r5, Long r6, Long r7, Integer r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_INSHOW_TYPE.getValue();
        this.inshow_id = r2;
        this.inshow_type = r3;
        this._inshow_type_value = r4;
        this.amount = r5;
        this.create_time = r6;
        this.expire_time = r7;
        this.is_wear = r8;
        this.expire_secs = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InshowInfo) == true) goto L8;
        return false;
    L8:
        InshowInfo r6 = (InshowInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.inshow_id, r6.inshow_id) == false) goto L27;
        if (Internal.equals(this.inshow_type, r6.inshow_type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._inshow_type_value), Integer.valueOf(r6._inshow_type_value)) == false) goto L27;
        if (Internal.equals(this.amount, r6.amount) == false) goto L27;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L27;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L27;
        if (Internal.equals(this.is_wear, r6.is_wear) == false) goto L27;
        if (Internal.equals(this.expire_secs, r6.expire_secs) == false) goto L27;
        return true;
    }

    public final int getInshow_typeValue() {
        return this._inshow_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.inshow_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        InshowType r6 = this.inshow_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._inshow_type_value) * 37;
        Integer r9 = this.amount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.create_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.expire_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.is_wear;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.expire_secs;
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
        r0.inshow_id = this.inshow_id.intValue();
        r0.inshow_type = this.inshow_type;
        Builder.access$002(r0, this._inshow_type_value);
        r0.amount = this.amount.intValue();
        r0.create_time = this.create_time.longValue();
        r0.expire_time = this.expire_time.longValue();
        r0.is_wear = this.is_wear.intValue();
        r0.expire_secs = this.expire_secs.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
