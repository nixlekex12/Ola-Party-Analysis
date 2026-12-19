package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessageAIPack extends AndroidMessage<KafkaMessageAIPack, Builder> {
    public static final ProtoAdapter<KafkaMessageAIPack> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessageAIPack> CREATOR = null;
    public static final URI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.aipack.AIDataChange#ADAPTER", tag = 11)
    public final AIDataChange ai_change;

    @WireField(adapter = "net.ihago.money.api.aipack.KafkaMessageAIPack$URI#ADAPTER", tag = 1)
    public final URI uri;

    public static final class Builder extends Message.Builder<KafkaMessageAIPack, Builder> {
        private int _uri_value;
        public AIDataChange ai_change;
        public URI uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder ai_change(AIDataChange r1) {
            this.ai_change = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public KafkaMessageAIPack build() {
            return new KafkaMessageAIPack(this.uri, this._uri_value, this.ai_change, super.buildUnknownFields());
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
        public static final URI AIDataChange = null;
        public static final URI UNRECOGNIZED = null;
        public static final URI URINone = null;
        private final int value;

        static {
            URI r0 = new URI("URINone", 0, 0);
            URINone = r0;
            URI r1 = new URI("AIDataChange", 1, 1);
            AIDataChange = r1;
            URI r3 = new URI("UNRECOGNIZED", 2, -1);
            UNRECOGNIZED = r3;
            $VALUES = new URI[]{r0, r1, r3};
            ADAPTER = ProtoAdapter.newEnumAdapter(URI.class);
        }

        private URI(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static URI fromValue(int r1) {
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L8;
            return UNRECOGNIZED;
        L8:
            return AIDataChange;
        L10:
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
        ProtoAdapter<KafkaMessageAIPack> r0 = ProtoAdapter.newMessageAdapter(KafkaMessageAIPack.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = URI.URINone;
    }

    public KafkaMessageAIPack(URI r2, int r3, AIDataChange r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public KafkaMessageAIPack(URI r2, int r3, AIDataChange r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_URI.getValue();
        this.uri = r2;
        this._uri_value = r3;
        this.ai_change = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessageAIPack) == true) goto L8;
        return false;
    L8:
        KafkaMessageAIPack r6 = (KafkaMessageAIPack) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.uri, r6.uri) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L17;
        if (Internal.equals(this.ai_change, r6.ai_change) == false) goto L17;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        URI r2 = this.uri;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._uri_value) * 37;
        AIDataChange r6 = this.ai_change;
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
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.ai_change = this.ai_change;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
