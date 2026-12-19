package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftRank extends AndroidMessage<GiftRank, Builder> {
    public static final ProtoAdapter<GiftRank> ADAPTER = null;
    public static final Parcelable.Creator<GiftRank> CREATOR = null;
    public static final Long DEFAULT_RANK = null;
    public static final Long DEFAULT_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long rank;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 2)
    public final UserInfo user_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long value;

    public static final class Builder extends Message.Builder<GiftRank, Builder> {
        public long rank;
        public UserInfo user_info;
        public long value;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftRank build() {
            return new GiftRank(Long.valueOf(this.rank), this.user_info, Long.valueOf(this.value), super.buildUnknownFields());
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder user_info(UserInfo r1) {
            this.user_info = r1;
            return this;
        }

        public Builder value(Long r3) {
            this.value = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftRank> r0 = ProtoAdapter.newMessageAdapter(GiftRank.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0L;
        DEFAULT_VALUE = 0L;
    }

    public GiftRank(Long r2, UserInfo r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GiftRank(Long r2, UserInfo r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.rank = r2;
        this.user_info = r3;
        this.value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftRank) == true) goto L8;
        return false;
    L8:
        GiftRank r6 = (GiftRank) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.rank, r6.rank) == false) goto L17;
        if (Internal.equals(this.user_info, r6.user_info) == false) goto L17;
        if (Internal.equals(this.value, r6.value) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.rank;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.user_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.value;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.rank = this.rank.longValue();
        r0.user_info = this.user_info;
        r0.value = this.value.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
