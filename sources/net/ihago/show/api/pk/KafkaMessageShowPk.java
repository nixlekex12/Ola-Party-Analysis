package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class KafkaMessageShowPk extends AndroidMessage<KafkaMessageShowPk, Builder> {
    public static final ProtoAdapter<KafkaMessageShowPk> ADAPTER = null;
    public static final Parcelable.Creator<KafkaMessageShowPk> CREATOR = null;
    public static final URI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.show.api.pk.KafkaMessagePkCharmChange#ADAPTER", tag = 13)
    public final KafkaMessagePkCharmChange pk_charm_change;

    @WireField(adapter = "net.ihago.show.api.pk.KafkaMessagePkConnect#ADAPTER", tag = 15)
    public final KafkaMessagePkConnect pk_connect;

    @WireField(adapter = "net.ihago.show.api.pk.KafkaMessagePkDisconnect#ADAPTER", tag = 16)
    public final KafkaMessagePkDisconnect pk_disconnect;

    @WireField(adapter = "net.ihago.show.api.pk.KafkaMessagePkDouble#ADAPTER", tag = 14)
    public final KafkaMessagePkDouble pk_double;

    @WireField(adapter = "net.ihago.show.api.pk.KafkaMessagePkEnd#ADAPTER", tag = 12)
    public final KafkaMessagePkEnd pk_end;

    @WireField(adapter = "net.ihago.show.api.pk.KafkaMessagePkPhaseChange#ADAPTER", tag = 17)
    public final KafkaMessagePkPhaseChange pk_phase_change;

    @WireField(adapter = "net.ihago.show.api.pk.KafkaMessagePkStart#ADAPTER", tag = 11)
    public final KafkaMessagePkStart pk_start;

    @WireField(adapter = "net.ihago.show.api.pk.KafkaMessageShowPk$URI#ADAPTER", tag = 1)
    public final URI uri;

    public static final class Builder extends Message.Builder<KafkaMessageShowPk, Builder> {
        private int _uri_value;
        public KafkaMessagePkCharmChange pk_charm_change;
        public KafkaMessagePkConnect pk_connect;
        public KafkaMessagePkDisconnect pk_disconnect;
        public KafkaMessagePkDouble pk_double;
        public KafkaMessagePkEnd pk_end;
        public KafkaMessagePkPhaseChange pk_phase_change;
        public KafkaMessagePkStart pk_start;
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
        public KafkaMessageShowPk build() {
            return new KafkaMessageShowPk(this.uri, this._uri_value, this.pk_start, this.pk_end, this.pk_charm_change, this.pk_double, this.pk_connect, this.pk_disconnect, this.pk_phase_change, super.buildUnknownFields());
        }

        public Builder pk_charm_change(KafkaMessagePkCharmChange r1) {
            this.pk_charm_change = r1;
            return this;
        }

        public Builder pk_connect(KafkaMessagePkConnect r1) {
            this.pk_connect = r1;
            return this;
        }

        public Builder pk_disconnect(KafkaMessagePkDisconnect r1) {
            this.pk_disconnect = r1;
            return this;
        }

        public Builder pk_double(KafkaMessagePkDouble r1) {
            this.pk_double = r1;
            return this;
        }

        public Builder pk_end(KafkaMessagePkEnd r1) {
            this.pk_end = r1;
            return this;
        }

        public Builder pk_phase_change(KafkaMessagePkPhaseChange r1) {
            this.pk_phase_change = r1;
            return this;
        }

        public Builder pk_start(KafkaMessagePkStart r1) {
            this.pk_start = r1;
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
        public static final URI PKDouble = null;
        public static final URI PKEnd = null;
        public static final URI PKStart = null;
        public static final URI PkCharmChange = null;
        public static final URI PkConnect = null;
        public static final URI PkDisconnect = null;
        public static final URI PkPhaseChange = null;
        public static final URI UNRECOGNIZED = null;
        public static final URI URINone = null;
        private final int value;

        static {
            URI r0 = new URI("URINone", 0, 0);
            URINone = r0;
            URI r1 = new URI("PKStart", 1, 1);
            PKStart = r1;
            URI r3 = new URI("PKEnd", 2, 2);
            PKEnd = r3;
            URI r5 = new URI("PkCharmChange", 3, 3);
            PkCharmChange = r5;
            URI r7 = new URI("PKDouble", 4, 4);
            PKDouble = r7;
            URI r9 = new URI("PkConnect", 5, 5);
            PkConnect = r9;
            URI r11 = new URI("PkDisconnect", 6, 6);
            PkDisconnect = r11;
            URI r13 = new URI("PkPhaseChange", 7, 7);
            PkPhaseChange = r13;
            URI r15 = new URI("UNRECOGNIZED", 8, -1);
            UNRECOGNIZED = r15;
            $VALUES = new URI[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
            ADAPTER = ProtoAdapter.newEnumAdapter(URI.class);
        }

        private URI(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static URI fromValue(int r0) {
            switch(r0) {
                case 0: goto L20;
                case 1: goto L18;
                case 2: goto L16;
                case 3: goto L14;
                case 4: goto L12;
                case 5: goto L10;
                case 6: goto L8;
                case 7: goto L6;
                default: goto L4;
            };
        L4:
            return UNRECOGNIZED;
        L6:
            return PkPhaseChange;
        L8:
            return PkDisconnect;
        L10:
            return PkConnect;
        L12:
            return PKDouble;
        L14:
            return PkCharmChange;
        L16:
            return PKEnd;
        L18:
            return PKStart;
        L20:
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
        ProtoAdapter<KafkaMessageShowPk> r0 = ProtoAdapter.newMessageAdapter(KafkaMessageShowPk.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = URI.URINone;
    }

    public KafkaMessageShowPk(URI r12, int r13, KafkaMessagePkStart r14, KafkaMessagePkEnd r15, KafkaMessagePkCharmChange r16, KafkaMessagePkDouble r17, KafkaMessagePkConnect r18, KafkaMessagePkDisconnect r19, KafkaMessagePkPhaseChange r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public KafkaMessageShowPk(URI r2, int r3, KafkaMessagePkStart r4, KafkaMessagePkEnd r5, KafkaMessagePkCharmChange r6, KafkaMessagePkDouble r7, KafkaMessagePkConnect r8, KafkaMessagePkDisconnect r9, KafkaMessagePkPhaseChange r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_URI.getValue();
        this.uri = r2;
        this._uri_value = r3;
        this.pk_start = r4;
        this.pk_end = r5;
        this.pk_charm_change = r6;
        this.pk_double = r7;
        this.pk_connect = r8;
        this.pk_disconnect = r9;
        this.pk_phase_change = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KafkaMessageShowPk) == true) goto L8;
        return false;
    L8:
        KafkaMessageShowPk r6 = (KafkaMessageShowPk) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uri, r6.uri) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L29;
        if (Internal.equals(this.pk_start, r6.pk_start) == false) goto L29;
        if (Internal.equals(this.pk_end, r6.pk_end) == false) goto L29;
        if (Internal.equals(this.pk_charm_change, r6.pk_charm_change) == false) goto L29;
        if (Internal.equals(this.pk_double, r6.pk_double) == false) goto L29;
        if (Internal.equals(this.pk_connect, r6.pk_connect) == false) goto L29;
        if (Internal.equals(this.pk_disconnect, r6.pk_disconnect) == false) goto L29;
        if (Internal.equals(this.pk_phase_change, r6.pk_phase_change) == false) goto L29;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        URI r2 = this.uri;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._uri_value) * 37;
        KafkaMessagePkStart r6 = this.pk_start;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        KafkaMessagePkEnd r9 = this.pk_end;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        KafkaMessagePkCharmChange r12 = this.pk_charm_change;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        KafkaMessagePkDouble r15 = this.pk_double;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        KafkaMessagePkConnect r18 = this.pk_connect;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        KafkaMessagePkDisconnect r21 = this.pk_disconnect;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        KafkaMessagePkPhaseChange r24 = this.pk_phase_change;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L37:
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
        r0.pk_start = this.pk_start;
        r0.pk_end = this.pk_end;
        r0.pk_charm_change = this.pk_charm_change;
        r0.pk_double = this.pk_double;
        r0.pk_connect = this.pk_connect;
        r0.pk_disconnect = this.pk_disconnect;
        r0.pk_phase_change = this.pk_phase_change;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
