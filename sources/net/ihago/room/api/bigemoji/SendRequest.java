package net.ihago.room.api.bigemoji;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendRequest extends AndroidMessage<SendRequest, Builder> {
    public static final ProtoAdapter<SendRequest> ADAPTER = null;
    public static final Parcelable.Creator<SendRequest> CREATOR = null;
    public static final String DEFAULT_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> extra;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    public static final class Builder extends Message.Builder<SendRequest, Builder> {
        public Map<String, String> extra;
        public String id;

        public Builder() {
            this.extra = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendRequest build() {
            return new SendRequest(this.id, this.extra, super.buildUnknownFields());
        }

        public Builder extra(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.extra = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendRequest> r0 = ProtoAdapter.newMessageAdapter(SendRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SendRequest(String r2, Map<String, String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SendRequest(String r2, Map<String, String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.extra = Internal.immutableCopyOf("extra", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendRequest) == true) goto L8;
        return false;
    L8:
        SendRequest r6 = (SendRequest) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (this.extra.equals(r6.extra) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.extra.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.extra = Internal.copyOf(this.extra);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
