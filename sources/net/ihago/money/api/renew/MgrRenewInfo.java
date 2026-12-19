package net.ihago.money.api.renew;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MgrRenewInfo extends AndroidMessage<MgrRenewInfo, Builder> {
    public static final ProtoAdapter<MgrRenewInfo> ADAPTER = null;
    public static final Parcelable.Creator<MgrRenewInfo> CREATOR = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final Boolean DEFAULT_OPEN_RENEW = null;
    public static final Long DEFAULT_PRICE = null;
    public static final Long DEFAULT_RENEW_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean open_renew;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long renew_id;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 3)
    public final Reward reward;

    public static final class Builder extends Message.Builder<MgrRenewInfo, Builder> {
        public long expire_time;
        public boolean open_renew;
        public long price;
        public long renew_id;
        public Reward reward;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MgrRenewInfo build() {
            return new MgrRenewInfo(Boolean.valueOf(this.open_renew), Long.valueOf(this.renew_id), this.reward, Long.valueOf(this.price), Long.valueOf(this.expire_time), super.buildUnknownFields());
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder open_renew(Boolean r1) {
            this.open_renew = r1.booleanValue();
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }

        public Builder renew_id(Long r3) {
            this.renew_id = r3.longValue();
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MgrRenewInfo> r0 = ProtoAdapter.newMessageAdapter(MgrRenewInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN_RENEW = Boolean.FALSE;
        DEFAULT_RENEW_ID = 0L;
        DEFAULT_PRICE = 0L;
        DEFAULT_EXPIRE_TIME = 0L;
    }

    public MgrRenewInfo(Boolean r8, Long r9, Reward r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MgrRenewInfo(Boolean r2, Long r3, Reward r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.open_renew = r2;
        this.renew_id = r3;
        this.reward = r4;
        this.price = r5;
        this.expire_time = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MgrRenewInfo) == true) goto L8;
        return false;
    L8:
        MgrRenewInfo r6 = (MgrRenewInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.open_renew, r6.open_renew) == false) goto L21;
        if (Internal.equals(this.renew_id, r6.renew_id) == false) goto L21;
        if (Internal.equals(this.reward, r6.reward) == false) goto L21;
        if (Internal.equals(this.price, r6.price) == false) goto L21;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.open_renew;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.renew_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Reward r9 = this.reward;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.price;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.expire_time;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.open_renew = this.open_renew.booleanValue();
        r0.renew_id = this.renew_id.longValue();
        r0.reward = this.reward;
        r0.price = this.price.longValue();
        r0.expire_time = this.expire_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
