package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftConf extends AndroidMessage<GiftConf, Builder> {
    public static final ProtoAdapter<GiftConf> ADAPTER = null;
    public static final Parcelable.Creator<GiftConf> CREATOR = null;
    public static final Boolean DEFAULT_LIGHT_UP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 1)
    public final Reward gift;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean light_up;

    public static final class Builder extends Message.Builder<GiftConf, Builder> {
        public Reward gift;
        public boolean light_up;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftConf build() {
            return new GiftConf(this.gift, Boolean.valueOf(this.light_up), super.buildUnknownFields());
        }

        public Builder gift(Reward r1) {
            this.gift = r1;
            return this;
        }

        public Builder light_up(Boolean r1) {
            this.light_up = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GiftConf> r0 = ProtoAdapter.newMessageAdapter(GiftConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LIGHT_UP = Boolean.FALSE;
    }

    public GiftConf(Reward r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GiftConf(Reward r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gift = r2;
        this.light_up = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftConf) == true) goto L8;
        return false;
    L8:
        GiftConf r6 = (GiftConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.gift, r6.gift) == false) goto L15;
        if (Internal.equals(this.light_up, r6.light_up) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Reward r2 = this.gift;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.light_up;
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
        r0.gift = this.gift;
        r0.light_up = this.light_up.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
