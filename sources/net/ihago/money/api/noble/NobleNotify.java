package net.ihago.money.api.noble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NobleNotify extends AndroidMessage<NobleNotify, Builder> {
    public static final ProtoAdapter<NobleNotify> ADAPTER = null;
    public static final Parcelable.Creator<NobleNotify> CREATOR = null;
    public static final NobleBroadCastURI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.noble.NobleChangeNotify#ADAPTER", tag = 10)
    public final NobleChangeNotify change;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.noble.NoblePurchaseProgressNotify#ADAPTER", tag = 11)
    public final NoblePurchaseProgressNotify progress;

    @WireField(adapter = "net.ihago.money.api.noble.NobleBroadCastURI#ADAPTER", tag = 2)
    public final NobleBroadCastURI uri;

    public static final class Builder extends Message.Builder<NobleNotify, Builder> {
        private int _uri_value;
        public NobleChangeNotify change;
        public Header header;
        public NoblePurchaseProgressNotify progress;
        public NobleBroadCastURI uri;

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
        public NobleNotify build() {
            return new NobleNotify(this.header, this.uri, this._uri_value, this.change, this.progress, super.buildUnknownFields());
        }

        public Builder change(NobleChangeNotify r1) {
            this.change = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder progress(NoblePurchaseProgressNotify r1) {
            this.progress = r1;
            return this;
        }

        public Builder uri(NobleBroadCastURI r2) {
            this.uri = r2;
            if (r2 == NobleBroadCastURI.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<NobleNotify> r0 = ProtoAdapter.newMessageAdapter(NobleNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = NobleBroadCastURI.URINone;
    }

    public NobleNotify(Header r8, NobleBroadCastURI r9, int r10, NobleChangeNotify r11, NoblePurchaseProgressNotify r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NobleNotify(Header r2, NobleBroadCastURI r3, int r4, NobleChangeNotify r5, NoblePurchaseProgressNotify r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.change = r5;
        this.progress = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NobleNotify) == true) goto L8;
        return false;
    L8:
        NobleNotify r6 = (NobleNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L21;
        if (Internal.equals(this.change, r6.change) == false) goto L21;
        if (Internal.equals(this.progress, r6.progress) == false) goto L21;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        NobleBroadCastURI r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        NobleChangeNotify r9 = this.change;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        NoblePurchaseProgressNotify r12 = this.progress;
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
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.change = this.change;
        r0.progress = this.progress;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
