package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InvitePkRes extends AndroidMessage<InvitePkRes, Builder> {
    public static final ProtoAdapter<InvitePkRes> ADAPTER = null;
    public static final Parcelable.Creator<InvitePkRes> CREATOR = null;
    public static final String DEFAULT_PK_ID = "";
    public static final Long DEFAULT_TIMESTAMP = null;
    public static final Long DEFAULT_TTL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String pk_id;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long ttl;

    public static final class Builder extends Message.Builder<InvitePkRes, Builder> {
        public String pk_id;
        public Result result;
        public long timestamp;
        public long ttl;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InvitePkRes build() {
            return new InvitePkRes(this.result, Long.valueOf(this.ttl), Long.valueOf(this.timestamp), this.pk_id, super.buildUnknownFields());
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }

        public Builder ttl(Long r3) {
            this.ttl = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InvitePkRes> r0 = ProtoAdapter.newMessageAdapter(InvitePkRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TTL = 0L;
        DEFAULT_TIMESTAMP = 0L;
    }

    public InvitePkRes(Result r7, Long r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public InvitePkRes(Result r2, Long r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.ttl = r3;
        this.timestamp = r4;
        this.pk_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InvitePkRes) == true) goto L8;
        return false;
    L8:
        InvitePkRes r6 = (InvitePkRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.ttl, r6.ttl) == false) goto L19;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L19;
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.ttl;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.timestamp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.pk_id;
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
        r0.result = this.result;
        r0.ttl = this.ttl.longValue();
        r0.timestamp = this.timestamp.longValue();
        r0.pk_id = this.pk_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
