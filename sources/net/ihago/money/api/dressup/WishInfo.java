package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class WishInfo extends AndroidMessage<WishInfo, Builder> {
    public static final ProtoAdapter<WishInfo> ADAPTER = null;
    public static final Parcelable.Creator<WishInfo> CREATOR = null;
    public static final Long DEFAULT_COUNT = null;
    public static final Boolean DEFAULT_WISHING = null;
    public static final Long DEFAULT_WISH_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long count;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", tag = 1)
    public final DressItem item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long wish_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean wishing;

    public static final class Builder extends Message.Builder<WishInfo, Builder> {
        public long count;
        public DressItem item;
        public long wish_ts;
        public boolean wishing;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WishInfo build() {
            return new WishInfo(this.item, Boolean.valueOf(this.wishing), Long.valueOf(this.wish_ts), Long.valueOf(this.count), super.buildUnknownFields());
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }

        public Builder item(DressItem r1) {
            this.item = r1;
            return this;
        }

        public Builder wish_ts(Long r3) {
            this.wish_ts = r3.longValue();
            return this;
        }

        public Builder wishing(Boolean r1) {
            this.wishing = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<WishInfo> r0 = ProtoAdapter.newMessageAdapter(WishInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_WISHING = Boolean.FALSE;
        DEFAULT_WISH_TS = 0L;
        DEFAULT_COUNT = 0L;
    }

    public WishInfo(DressItem r7, Boolean r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public WishInfo(DressItem r2, Boolean r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.item = r2;
        this.wishing = r3;
        this.wish_ts = r4;
        this.count = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WishInfo) == true) goto L8;
        return false;
    L8:
        WishInfo r6 = (WishInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.item, r6.item) == false) goto L19;
        if (Internal.equals(this.wishing, r6.wishing) == false) goto L19;
        if (Internal.equals(this.wish_ts, r6.wish_ts) == false) goto L19;
        if (Internal.equals(this.count, r6.count) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        DressItem r2 = this.item;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.wishing;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.wish_ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.count;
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
        r0.item = this.item;
        r0.wishing = this.wishing.booleanValue();
        r0.wish_ts = this.wish_ts.longValue();
        r0.count = this.count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
