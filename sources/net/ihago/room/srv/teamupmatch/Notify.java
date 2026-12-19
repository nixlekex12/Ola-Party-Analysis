package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final URI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.ConveneStatusNotify#ADAPTER", tag = 11)
    public final ConveneStatusNotify convene_status_notify;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.Notify$URI#ADAPTER", tag = 2)
    public final URI uri;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        private int _uri_value;
        public ConveneStatusNotify convene_status_notify;
        public Header header;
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
        public Notify build() {
            return new Notify(this.header, this.uri, this._uri_value, this.convene_status_notify, super.buildUnknownFields());
        }

        public Builder convene_status_notify(ConveneStatusNotify r1) {
            this.convene_status_notify = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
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
        public static final URI DO_NOT_USE = null;
        public static final URI GAME_CONVENE_STATUS = null;
        public static final URI UNRECOGNIZED = null;
        private final int value;

        static {
            URI r0 = new URI("DO_NOT_USE", 0, 0);
            DO_NOT_USE = r0;
            URI r1 = new URI("GAME_CONVENE_STATUS", 1, 1);
            GAME_CONVENE_STATUS = r1;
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
            return GAME_CONVENE_STATUS;
        L10:
            return DO_NOT_USE;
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
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = URI.DO_NOT_USE;
    }

    public Notify(Header r7, URI r8, int r9, ConveneStatusNotify r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Notify(Header r2, URI r3, int r4, ConveneStatusNotify r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.convene_status_notify = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L19;
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L19;
        if (Internal.equals(this.convene_status_notify, r6.convene_status_notify) == false) goto L19;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        URI r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        ConveneStatusNotify r9 = this.convene_status_notify;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.convene_status_notify = this.convene_status_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
