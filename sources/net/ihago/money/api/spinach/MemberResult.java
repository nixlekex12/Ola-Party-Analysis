package net.ihago.money.api.spinach;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MemberResult extends AndroidMessage<MemberResult, Builder> {
    public static final ProtoAdapter<MemberResult> ADAPTER = null;
    public static final Parcelable.Creator<MemberResult> CREATOR = null;
    public static final Integer DEFAULT_AMOUNT = null;
    public static final Integer DEFAULT_PRICE = null;
    public static final Integer DEFAULT_PROP_ID = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer prop_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<MemberResult, Builder> {
        public int amount;
        public int price;
        public int prop_id;
        public long uid;

        public Builder() {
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
        public MemberResult build() {
            return new MemberResult(Long.valueOf(this.uid), Integer.valueOf(this.prop_id), Integer.valueOf(this.amount), Integer.valueOf(this.price), super.buildUnknownFields());
        }

        public Builder price(Integer r1) {
            this.price = r1.intValue();
            return this;
        }

        public Builder prop_id(Integer r1) {
            this.prop_id = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MemberResult> r0 = ProtoAdapter.newMessageAdapter(MemberResult.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_PROP_ID = 0;
        DEFAULT_AMOUNT = 0;
        DEFAULT_PRICE = 0;
    }

    public MemberResult(Long r7, Integer r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public MemberResult(Long r2, Integer r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.prop_id = r3;
        this.amount = r4;
        this.price = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MemberResult) == true) goto L8;
        return false;
    L8:
        MemberResult r6 = (MemberResult) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.prop_id, r6.prop_id) == false) goto L19;
        if (Internal.equals(this.amount, r6.amount) == false) goto L19;
        if (Internal.equals(this.price, r6.price) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.prop_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.amount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.price;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.prop_id = this.prop_id.intValue();
        r0.amount = this.amount.intValue();
        r0.price = this.price.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
