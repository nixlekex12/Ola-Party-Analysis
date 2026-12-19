package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PPkGameGameResource extends AndroidMessage<PPkGameGameResource, Builder> {
    public static final ProtoAdapter<PPkGameGameResource> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameGameResource> CREATOR = null;
    public static final String DEFAULT_ROOMID = "";
    public static final ByteString DEFAULT_TOKEN = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String roomId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<PPkGameGameResource, Builder> {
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
            return new PPkGameGameResource(this.roomId, this.token, this.url, super.buildUnknownFields());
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

    public PPkGameGameResource(String r2, ByteString r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PPkGameGameResource(String r2, ByteString r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.roomId = r2;
        this.token = r3;
        this.url = r4;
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
    L17:
        return false;
    L11:
        if (Internal.equals(this.roomId, r6.roomId) == false) goto L17;
        if (Internal.equals(this.token, r6.token) == false) goto L17;
        if (Internal.equals(this.url, r6.url) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        r0.roomId = this.roomId;
        r0.token = this.token;
        r0.url = this.url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
