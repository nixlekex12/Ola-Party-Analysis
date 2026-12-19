package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessageGiftWall extends AndroidMessage<KafkaMessageGiftWall, Builder> {
    public static final ProtoAdapter<KafkaMessageGiftWall> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessageGiftWall> CREATOR = null;
    public static final URI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.giftwall.KafkaMessageLitUp#ADAPTER", tag = 10)
    public final KafkaMessageLitUp litup;

    @WireField(adapter = "net.ihago.money.api.giftwall.KafkaMessageLitUpCard#ADAPTER", tag = 11)
    public final KafkaMessageLitUpCard litup_card;

    @WireField(adapter = "net.ihago.money.api.giftwall.KafkaMessageGiftWall$URI#ADAPTER", tag = 1)
    public final URI uri;

    public static final class Builder extends Message.Builder<KafkaMessageGiftWall, Builder> {
        private int _uri_value;
        public KafkaMessageLitUp litup;
        public KafkaMessageLitUpCard litup_card;
        public URI uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KafkaMessageGiftWall build() {
            return new KafkaMessageGiftWall(this.uri, this._uri_value, this.litup, this.litup_card, super.buildUnknownFields());
        }

        public Builder litup(KafkaMessageLitUp r1) {
            this.litup = r1;
            return this;
        }

        public Builder litup_card(KafkaMessageLitUpCard r1) {
            this.litup_card = r1;
            return this;
        }

        public Builder uri(URI r2) {
            this.uri = r2;
            if (r2 == URI.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    public static final enum URI extends Enum<URI> implements WireEnum {
        private static final /* synthetic */ URI[] $VALUES = null;
        public static final ProtoAdapter<URI> ADAPTER = null;
        public static final URI LitUp = null;
        public static final URI LitUpCard = null;
        public static final URI UNRECOGNIZED = null;
        public static final URI URINone = null;
        private final int value;

        static {
            URI r0 = new URI("URINone", 0, 0);
            URINone = r0;
            URI r1 = new URI("LitUp", 1, 1);
            LitUp = r1;
            URI r3 = new URI("LitUpCard", 2, 2);
            LitUpCard = r3;
            URI r5 = new URI("UNRECOGNIZED", 3, -1);
            UNRECOGNIZED = r5;
            $VALUES = new URI[]{r0, r1, r3, r5};
            ADAPTER = ProtoAdapter.newEnumAdapter(URI.class);
        }

        private URI(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static URI fromValue(int r1) {
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L12;
            if (r1 == 2) goto L10;
            return UNRECOGNIZED;
        L10:
            return LitUpCard;
        L12:
            return LitUp;
        L14:
            return URINone;
        }

        public static URI valueOf(String r1) {
            return (URI) Enum.valueOf(URI.class, r1);
        }

        public static URI[] values() {
            return (URI[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<KafkaMessageGiftWall> r0 = ProtoAdapter.newMessageAdapter(KafkaMessageGiftWall.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = URI.URINone;
    }

    public KafkaMessageGiftWall(URI r7, int r8, KafkaMessageLitUp r9, KafkaMessageLitUpCard r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public KafkaMessageGiftWall(URI r2, int r3, KafkaMessageLitUp r4, KafkaMessageLitUpCard r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_URI.getValue();
        this.uri = r2;
        this._uri_value = r3;
        this.litup = r4;
        this.litup_card = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessageGiftWall) == true) goto L8;
        return false;
    L8:
        KafkaMessageGiftWall r6 = (KafkaMessageGiftWall) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L19;
        if (Internal.equals(this.litup, r6.litup) == false) goto L19;
        if (Internal.equals(this.litup_card, r6.litup_card) == false) goto L19;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        URI r2 = this.uri;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._uri_value) * 37;
        KafkaMessageLitUp r6 = this.litup;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        KafkaMessageLitUpCard r9 = this.litup_card;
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.litup = this.litup;
        r0.litup_card = this.litup_card;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
