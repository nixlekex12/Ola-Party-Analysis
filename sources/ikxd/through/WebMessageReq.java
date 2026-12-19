package ikxd.through;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class WebMessageReq extends AndroidMessage<WebMessageReq, Builder> {
    public static final ProtoAdapter<WebMessageReq> ADAPTER = null;
    public static final Parcelable.Creator<WebMessageReq> CREATOR = null;
    public static final ByteString DEFAULT_DATA = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_SERVICE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 3)
    public final ByteString data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String service;

    public static final class Builder extends Message.Builder<WebMessageReq, Builder> {
        public ByteString data;
        public String name;
        public String service;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WebMessageReq build() {
            return new WebMessageReq(this.service, this.name, this.data, super.buildUnknownFields());
        }

        public Builder data(ByteString r1) {
            this.data = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder service(String r1) {
            this.service = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WebMessageReq> r0 = ProtoAdapter.newMessageAdapter(WebMessageReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DATA = ByteString.EMPTY;
    }

    public WebMessageReq(String r2, String r3, ByteString r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public WebMessageReq(String r2, String r3, ByteString r4, ByteString r5) {
        super(ADAPTER, r5);
        this.service = r2;
        this.name = r3;
        this.data = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WebMessageReq) == true) goto L8;
        return false;
    L8:
        WebMessageReq r6 = (WebMessageReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.service, r6.service) == false) goto L17;
        if (Internal.equals(this.name, r6.name) == false) goto L17;
        if (Internal.equals(this.data, r6.data) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.service;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ByteString r9 = this.data;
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
        r0.service = this.service;
        r0.name = this.name;
        r0.data = this.data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
