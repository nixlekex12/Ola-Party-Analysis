package net.ihago.money.api.comnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AckNotifyReq extends AndroidMessage<AckNotifyReq, Builder> {
    public static final ProtoAdapter<AckNotifyReq> ADAPTER = null;
    public static final Parcelable.Creator<AckNotifyReq> CREATOR = null;
    public static final String DEFAULT_SNAME = "";
    public static final String DEFAULT_TOKEN = "";
    public static final NotifyUri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String token;

    @WireField(adapter = "net.ihago.money.api.comnotify.NotifyUri#ADAPTER", tag = 1)
    public final NotifyUri uri;

    public static final class Builder extends Message.Builder<AckNotifyReq, Builder> {
        private int _uri_value;
        public String sname;
        public String token;
        public NotifyUri uri;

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
        public AckNotifyReq build() {
            return new AckNotifyReq(this.uri, this._uri_value, this.token, this.sname, super.buildUnknownFields());
        }

        public Builder sname(String r1) {
            this.sname = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder uri(NotifyUri r2) {
            this.uri = r2;
            if (r2 == NotifyUri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<AckNotifyReq> r0 = ProtoAdapter.newMessageAdapter(AckNotifyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = NotifyUri.kUriNone;
    }

    public AckNotifyReq(NotifyUri r7, int r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AckNotifyReq(NotifyUri r2, int r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_URI.getValue();
        this.uri = r2;
        this._uri_value = r3;
        this.token = r4;
        this.sname = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AckNotifyReq) == true) goto L8;
        return false;
    L8:
        AckNotifyReq r6 = (AckNotifyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        if (Internal.equals(this.sname, r6.sname) == false) goto L19;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        NotifyUri r2 = this.uri;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._uri_value) * 37;
        String r6 = this.token;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.sname;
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
        r0.token = this.token;
        r0.sname = this.sname;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
