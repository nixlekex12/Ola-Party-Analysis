package biz;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class ReplyReference extends AndroidMessage<ReplyReference, Builder> {
    public static final ProtoAdapter<ReplyReference> ADAPTER = null;
    public static final Parcelable.Creator<ReplyReference> CREATOR = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final String DEFAULT_UUID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String uuid;

    public static final class Builder extends Message.Builder<ReplyReference, Builder> {
        public long timestamp;
        public String uuid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public ReplyReference build() {
            return new ReplyReference(this.uuid, Long.valueOf(this.timestamp), super.buildUnknownFields());
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder uuid(String r1) {
            this.uuid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReplyReference> r0 = ProtoAdapter.newMessageAdapter(ReplyReference.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TIMESTAMP = 0L;
    }

    public ReplyReference(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ReplyReference(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uuid = r2;
        this.timestamp = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReplyReference) == true) goto L8;
        return false;
    L8:
        ReplyReference r6 = (ReplyReference) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uuid, r6.uuid) == false) goto L15;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.uuid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.timestamp;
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
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uuid = this.uuid;
        r0.timestamp = this.timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }
}
