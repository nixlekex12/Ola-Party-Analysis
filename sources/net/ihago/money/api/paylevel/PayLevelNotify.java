package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PayLevelNotify extends AndroidMessage<PayLevelNotify, Builder> {
    public static final ProtoAdapter<PayLevelNotify> ADAPTER = null;
    public static final Parcelable.Creator<PayLevelNotify> CREATOR = null;
    public static final PayLevelBroadCastURI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.money.api.paylevel.PayLevelChangeNotify#ADAPTER", tag = 10)
    public final PayLevelChangeNotify change;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.paylevel.PayLevelBroadCastURI#ADAPTER", tag = 2)
    public final PayLevelBroadCastURI uri;

    public static final class Builder extends Message.Builder<PayLevelNotify, Builder> {
        private int _uri_value;
        public PayLevelChangeNotify change;
        public Header header;
        public PayLevelBroadCastURI uri;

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
        public PayLevelNotify build() {
            return new PayLevelNotify(this.header, this.uri, this._uri_value, this.change, super.buildUnknownFields());
        }

        public Builder change(PayLevelChangeNotify r1) {
            this.change = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder uri(PayLevelBroadCastURI r2) {
            this.uri = r2;
            if (r2 == PayLevelBroadCastURI.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<PayLevelNotify> r0 = ProtoAdapter.newMessageAdapter(PayLevelNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = PayLevelBroadCastURI.URINone;
    }

    public PayLevelNotify(Header r7, PayLevelBroadCastURI r8, int r9, PayLevelChangeNotify r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PayLevelNotify(Header r2, PayLevelBroadCastURI r3, int r4, PayLevelChangeNotify r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.change = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PayLevelNotify) == true) goto L8;
        return false;
    L8:
        PayLevelNotify r6 = (PayLevelNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L19;
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L19;
        if (Internal.equals(this.change, r6.change) == false) goto L19;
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
        PayLevelBroadCastURI r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        PayLevelChangeNotify r9 = this.change;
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
        r0.change = this.change;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
