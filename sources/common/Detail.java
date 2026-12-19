package common;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Detail extends AndroidMessage<Detail, Builder> {
    public static final ProtoAdapter<Detail> ADAPTER = null;
    public static final Parcelable.Creator<Detail> CREATOR = null;
    public static final Integer DEFAULT_TYPE_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.LocalizedMessage#ADAPTER", tag = 10)
    public final LocalizedMessage localize_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type_uri;

    public static final class Builder extends Message.Builder<Detail, Builder> {
        public LocalizedMessage localize_message;
        public int type_uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Detail build() {
            return new Detail(Integer.valueOf(this.type_uri), this.localize_message, super.buildUnknownFields());
        }

        public Builder localize_message(LocalizedMessage r1) {
            this.localize_message = r1;
            return this;
        }

        public Builder type_uri(Integer r1) {
            this.type_uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Detail> r0 = ProtoAdapter.newMessageAdapter(Detail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE_URI = 0;
    }

    public Detail(Integer r2, LocalizedMessage r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Detail(Integer r2, LocalizedMessage r3, ByteString r4) {
        super(ADAPTER, r4);
        this.type_uri = r2;
        this.localize_message = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Detail) == true) goto L8;
        return false;
    L8:
        Detail r6 = (Detail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.type_uri, r6.type_uri) == false) goto L15;
        if (Internal.equals(this.localize_message, r6.localize_message) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type_uri;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        LocalizedMessage r6 = this.localize_message;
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
        r0.type_uri = this.type_uri.intValue();
        r0.localize_message = this.localize_message;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
