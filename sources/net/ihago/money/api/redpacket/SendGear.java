package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendGear extends AndroidMessage<SendGear, Builder> {
    public static final ProtoAdapter<SendGear> ADAPTER = null;
    public static final Parcelable.Creator<SendGear> CREATOR = null;
    public static final Integer DEFAULT_DIAMONDS = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final GearId DEFAULT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _id_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon_url;

    @WireField(adapter = "net.ihago.money.api.redpacket.GearId#ADAPTER", tag = 3)
    public final GearId id;

    public static final class Builder extends Message.Builder<SendGear, Builder> {
        private int _id_value;
        public int diamonds;
        public String icon_url;
        public GearId id;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._id_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendGear build() {
            return new SendGear(Integer.valueOf(this.diamonds), this.icon_url, this.id, this._id_value, super.buildUnknownFields());
        }

        public Builder diamonds(Integer r1) {
            this.diamonds = r1.intValue();
            return this;
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder id(GearId r2) {
            this.id = r2;
            if (r2 == GearId.UNRECOGNIZED) goto L5;
            this._id_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<SendGear> r0 = ProtoAdapter.newMessageAdapter(SendGear.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DIAMONDS = 0;
        DEFAULT_ID = GearId.Low;
    }

    public SendGear(Integer r7, String r8, GearId r9, int r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SendGear(Integer r2, String r3, GearId r4, int r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_ID.getValue();
        this.diamonds = r2;
        this.icon_url = r3;
        this.id = r4;
        this._id_value = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendGear) == true) goto L8;
        return false;
    L8:
        SendGear r6 = (SendGear) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.diamonds, r6.diamonds) == false) goto L19;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L19;
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._id_value), Integer.valueOf(r6._id_value)) == false) goto L19;
        return true;
    }

    public final int getIdValue() {
        return this._id_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.diamonds;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GearId r9 = this.id;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this._id_value;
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
        r0.diamonds = this.diamonds.intValue();
        r0.icon_url = this.icon_url;
        r0.id = this.id;
        Builder.access$002(r0, this._id_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
