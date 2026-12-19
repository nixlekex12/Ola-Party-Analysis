package ikxd.through;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class WebMessageNotify extends AndroidMessage<WebMessageNotify, Builder> {
    public static final ProtoAdapter<WebMessageNotify> ADAPTER = null;
    public static final Parcelable.Creator<WebMessageNotify> CREATOR = null;
    public static final ByteString DEFAULT_DATA = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_SERVICE = "";
    public static final String DEFAULT_WEB_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 3)
    public final ByteString data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String service;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String web_id;

    public static final class Builder extends Message.Builder<WebMessageNotify, Builder> {
        public ByteString data;
        public String name;
        public String service;
        public String web_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WebMessageNotify build() {
            return new WebMessageNotify(this.service, this.name, this.data, this.web_id, super.buildUnknownFields());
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

        public Builder web_id(String r1) {
            this.web_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WebMessageNotify> r0 = ProtoAdapter.newMessageAdapter(WebMessageNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DATA = ByteString.EMPTY;
    }

    public WebMessageNotify(String r7, String r8, ByteString r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public WebMessageNotify(String r2, String r3, ByteString r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.service = r2;
        this.name = r3;
        this.data = r4;
        this.web_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WebMessageNotify) == true) goto L8;
        return false;
    L8:
        WebMessageNotify r6 = (WebMessageNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.service, r6.service) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.data, r6.data) == false) goto L19;
        if (Internal.equals(this.web_id, r6.web_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.web_id;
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
        r0.service = this.service;
        r0.name = this.name;
        r0.data = this.data;
        r0.web_id = this.web_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
