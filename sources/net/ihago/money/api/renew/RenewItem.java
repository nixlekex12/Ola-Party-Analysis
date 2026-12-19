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
public final class RenewItem extends AndroidMessage<RenewItem, Builder> {
    public static final ProtoAdapter<RenewItem> ADAPTER = null;
    public static final Parcelable.Creator<RenewItem> CREATOR = null;
    public static final Boolean DEFAULT_IS_FIRST_OFF = null;
    public static final Long DEFAULT_PRICE = null;
    public static final Long DEFAULT_RENEW_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_first_off;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long renew_id;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 3)
    public final Reward reward;

    public static final class Builder extends Message.Builder<RenewItem, Builder> {
        public boolean is_first_off;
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
        public RenewItem build() {
            return new RenewItem(Long.valueOf(this.renew_id), Boolean.valueOf(this.is_first_off), this.reward, Long.valueOf(this.price), super.buildUnknownFields());
        }

        public Builder is_first_off(Boolean r1) {
            this.is_first_off = r1.booleanValue();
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
        ProtoAdapter<RenewItem> r0 = ProtoAdapter.newMessageAdapter(RenewItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RENEW_ID = 0L;
        DEFAULT_IS_FIRST_OFF = Boolean.FALSE;
        DEFAULT_PRICE = 0L;
    }

    public RenewItem(Long r7, Boolean r8, Reward r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public RenewItem(Long r2, Boolean r3, Reward r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.renew_id = r2;
        this.is_first_off = r3;
        this.reward = r4;
        this.price = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RenewItem) == true) goto L8;
        return false;
    L8:
        RenewItem r6 = (RenewItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.renew_id, r6.renew_id) == false) goto L19;
        if (Internal.equals(this.is_first_off, r6.is_first_off) == false) goto L19;
        if (Internal.equals(this.reward, r6.reward) == false) goto L19;
        if (Internal.equals(this.price, r6.price) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.renew_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_first_off;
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
        r0.renew_id = this.renew_id.longValue();
        r0.is_first_off = this.is_first_off.booleanValue();
        r0.reward = this.reward;
        r0.price = this.price.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
