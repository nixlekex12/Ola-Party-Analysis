package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameGameResource extends AndroidMessage<PPkGameGameResource, Builder> {
    public static final ProtoAdapter<PPkGameGameResource> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameGameResource> CREATOR = null;
    public static final String DEFAULT_INFO_PAYLOAD = "";
    public static final String DEFAULT_ROOMID = "";
    public static final ByteString DEFAULT_TOKEN = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String info_payload;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String roomId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<PPkGameGameResource, Builder> {
        public String info_payload;
        public String roomId;
        public ByteString token;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameGameResource build() {
            return new PPkGameGameResource(this.roomId, this.token, this.url, this.info_payload, super.buildUnknownFields());
        }

        public Builder info_payload(String r1) {
            this.info_payload = r1;
            return this;
        }

        public Builder roomId(String r1) {
            this.roomId = r1;
            return this;
        }

        public Builder token(ByteString r1) {
            this.token = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameGameResource> r0 = ProtoAdapter.newMessageAdapter(PPkGameGameResource.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOKEN = ByteString.EMPTY;
    }

    public PPkGameGameResource(String r7, ByteString r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PPkGameGameResource(String r2, ByteString r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.roomId = r2;
        this.token = r3;
        this.url = r4;
        this.info_payload = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameGameResource) == true) goto L8;
        return false;
    L8:
        PPkGameGameResource r6 = (PPkGameGameResource) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.roomId, r6.roomId) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        if (Internal.equals(this.url, r6.url) == false) goto L19;
        if (Internal.equals(this.info_payload, r6.info_payload) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.roomId;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ByteString r6 = this.token;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.info_payload;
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
        r0.roomId = this.roomId;
        r0.token = this.token;
        r0.url = this.url;
        r0.info_payload = this.info_payload;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
