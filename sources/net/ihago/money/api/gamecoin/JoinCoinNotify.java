package net.ihago.money.api.gamecoin;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class JoinCoinNotify extends AndroidMessage<JoinCoinNotify, Builder> {
    public static final ProtoAdapter<JoinCoinNotify> ADAPTER = null;
    public static final Parcelable.Creator<JoinCoinNotify> CREATOR = null;
    public static final Long DEFAULT_COIN = null;
    public static final Long DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    public static final class Builder extends Message.Builder<JoinCoinNotify, Builder> {
        public long coin;
        public long id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public JoinCoinNotify build() {
            return new JoinCoinNotify(Long.valueOf(this.id), Long.valueOf(this.coin), super.buildUnknownFields());
        }

        public Builder coin(Long r3) {
            this.coin = r3.longValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<JoinCoinNotify> r0 = ProtoAdapter.newMessageAdapter(JoinCoinNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_COIN = 0L;
    }

    public JoinCoinNotify(Long r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public JoinCoinNotify(Long r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.coin = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof JoinCoinNotify) == true) goto L8;
        return false;
    L8:
        JoinCoinNotify r6 = (JoinCoinNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (Internal.equals(this.coin, r6.coin) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.coin;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
