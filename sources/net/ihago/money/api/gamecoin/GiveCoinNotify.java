package net.ihago.money.api.gamecoin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiveCoinNotify extends AndroidMessage<GiveCoinNotify, Builder> {
    public static final ProtoAdapter<GiveCoinNotify> ADAPTER = null;
    public static final Parcelable.Creator<GiveCoinNotify> CREATOR = null;
    public static final Long DEFAULT_COIN = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long times;

    public static final class Builder extends Message.Builder<GiveCoinNotify, Builder> {
        public long coin;
        public long id;
        public long times;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiveCoinNotify build() {
            return new GiveCoinNotify(Long.valueOf(this.id), Long.valueOf(this.coin), Long.valueOf(this.times), super.buildUnknownFields());
        }

        public Builder coin(Long r3) {
            this.coin = r3.longValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder times(Long r3) {
            this.times = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiveCoinNotify> r0 = ProtoAdapter.newMessageAdapter(GiveCoinNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_COIN = 0L;
        DEFAULT_TIMES = 0L;
    }

    public GiveCoinNotify(Long r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GiveCoinNotify(Long r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id = r2;
        this.coin = r3;
        this.times = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiveCoinNotify) == true) goto L8;
        return false;
    L8:
        GiveCoinNotify r6 = (GiveCoinNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (Internal.equals(this.coin, r6.coin) == false) goto L17;
        if (Internal.equals(this.times, r6.times) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.coin;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.times;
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
        r0.id = this.id.longValue();
        r0.coin = this.coin.longValue();
        r0.times = this.times.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
