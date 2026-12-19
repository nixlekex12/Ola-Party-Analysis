package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RenewInfo extends AndroidMessage<RenewInfo, Builder> {
    public static final ProtoAdapter<RenewInfo> ADAPTER = null;
    public static final Parcelable.Creator<RenewInfo> CREATOR = null;
    public static final Long DEFAULT_FIRST_DISCOUNT = null;
    public static final Boolean DEFAULT_FIRST_RENEW = null;
    public static final Boolean DEFAULT_OPEN = null;
    public static final Long DEFAULT_RENEW_ID = null;
    public static final Long DEFAULT_RENEW_TIMES = null;
    public static final Long DEFAULT_REWARD_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long first_discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean first_renew;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long renew_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long renew_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long reward_type;

    public static final class Builder extends Message.Builder<RenewInfo, Builder> {
        public long first_discount;
        public boolean first_renew;
        public boolean open;
        public long renew_id;
        public long renew_times;
        public long reward_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RenewInfo build() {
            return new RenewInfo(Long.valueOf(this.renew_id), Long.valueOf(this.reward_type), Boolean.valueOf(this.first_renew), Long.valueOf(this.first_discount), Boolean.valueOf(this.open), Long.valueOf(this.renew_times), super.buildUnknownFields());
        }

        public Builder first_discount(Long r3) {
            this.first_discount = r3.longValue();
            return this;
        }

        public Builder first_renew(Boolean r1) {
            this.first_renew = r1.booleanValue();
            return this;
        }

        public Builder open(Boolean r1) {
            this.open = r1.booleanValue();
            return this;
        }

        public Builder renew_id(Long r3) {
            this.renew_id = r3.longValue();
            return this;
        }

        public Builder renew_times(Long r3) {
            this.renew_times = r3.longValue();
            return this;
        }

        public Builder reward_type(Long r3) {
            this.reward_type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RenewInfo> r0 = ProtoAdapter.newMessageAdapter(RenewInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RENEW_ID = 0L;
        DEFAULT_REWARD_TYPE = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_FIRST_RENEW = r1;
        DEFAULT_FIRST_DISCOUNT = 0L;
        DEFAULT_OPEN = r1;
        DEFAULT_RENEW_TIMES = 0L;
    }

    public RenewInfo(Long r9, Long r10, Boolean r11, Long r12, Boolean r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public RenewInfo(Long r2, Long r3, Boolean r4, Long r5, Boolean r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.renew_id = r2;
        this.reward_type = r3;
        this.first_renew = r4;
        this.first_discount = r5;
        this.open = r6;
        this.renew_times = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RenewInfo) == true) goto L8;
        return false;
    L8:
        RenewInfo r6 = (RenewInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.renew_id, r6.renew_id) == false) goto L23;
        if (Internal.equals(this.reward_type, r6.reward_type) == false) goto L23;
        if (Internal.equals(this.first_renew, r6.first_renew) == false) goto L23;
        if (Internal.equals(this.first_discount, r6.first_discount) == false) goto L23;
        if (Internal.equals(this.open, r6.open) == false) goto L23;
        if (Internal.equals(this.renew_times, r6.renew_times) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.renew_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.reward_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.first_renew;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.first_discount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.open;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.renew_times;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.renew_id = this.renew_id.longValue();
        r0.reward_type = this.reward_type.longValue();
        r0.first_renew = this.first_renew.booleanValue();
        r0.first_discount = this.first_discount.longValue();
        r0.open = this.open.booleanValue();
        r0.renew_times = this.renew_times.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
