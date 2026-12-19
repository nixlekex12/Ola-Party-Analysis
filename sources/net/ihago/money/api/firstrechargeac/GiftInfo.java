package net.ihago.money.api.firstrechargeac;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftInfo extends AndroidMessage<GiftInfo, Builder> {
    public static final ProtoAdapter<GiftInfo> ADAPTER = null;
    public static final Parcelable.Creator<GiftInfo> CREATOR = null;
    public static final Long DEFAULT_BUY_LIMIT = null;
    public static final Long DEFAULT_GIFT_ID = null;
    public static final Long DEFAULT_LEFT_BUY_LIMIT = null;
    public static final Long DEFAULT_POSITION = null;
    public static final Boolean DEFAULT_VISIBLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long buy_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long left_buy_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean visible;

    public static final class Builder extends Message.Builder<GiftInfo, Builder> {
        public long buy_limit;
        public long gift_id;
        public long left_buy_limit;
        public long position;
        public boolean visible;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftInfo build() {
            return new GiftInfo(Long.valueOf(this.gift_id), Long.valueOf(this.buy_limit), Long.valueOf(this.left_buy_limit), Boolean.valueOf(this.visible), Long.valueOf(this.position), super.buildUnknownFields());
        }

        public Builder buy_limit(Long r3) {
            this.buy_limit = r3.longValue();
            return this;
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder left_buy_limit(Long r3) {
            this.left_buy_limit = r3.longValue();
            return this;
        }

        public Builder position(Long r3) {
            this.position = r3.longValue();
            return this;
        }

        public Builder visible(Boolean r1) {
            this.visible = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftInfo> r0 = ProtoAdapter.newMessageAdapter(GiftInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_BUY_LIMIT = 0L;
        DEFAULT_LEFT_BUY_LIMIT = 0L;
        DEFAULT_VISIBLE = Boolean.FALSE;
        DEFAULT_POSITION = 0L;
    }

    public GiftInfo(Long r8, Long r9, Long r10, Boolean r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GiftInfo(Long r2, Long r3, Long r4, Boolean r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.gift_id = r2;
        this.buy_limit = r3;
        this.left_buy_limit = r4;
        this.visible = r5;
        this.position = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftInfo) == true) goto L8;
        return false;
    L8:
        GiftInfo r6 = (GiftInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L21;
        if (Internal.equals(this.buy_limit, r6.buy_limit) == false) goto L21;
        if (Internal.equals(this.left_buy_limit, r6.left_buy_limit) == false) goto L21;
        if (Internal.equals(this.visible, r6.visible) == false) goto L21;
        if (Internal.equals(this.position, r6.position) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.gift_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.buy_limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.left_buy_limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.visible;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.position;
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
        r0.gift_id = this.gift_id.longValue();
        r0.buy_limit = this.buy_limit.longValue();
        r0.left_buy_limit = this.left_buy_limit.longValue();
        r0.visible = this.visible.booleanValue();
        r0.position = this.position.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
