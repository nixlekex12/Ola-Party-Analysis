package net.ihago.base.srv.internalinvite;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class InviteCode extends AndroidMessage<InviteCode, Builder> {
    public static final ProtoAdapter<InviteCode> ADAPTER = null;
    public static final Parcelable.Creator<InviteCode> CREATOR = null;
    public static final String DEFAULT_CODE = "";
    public static final Long DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long status;

    public static final class Builder extends Message.Builder<InviteCode, Builder> {
        public String code;
        public long status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InviteCode build() {
            return new InviteCode(this.code, Long.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder code(String r1) {
            this.code = r1;
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InviteCode> r0 = ProtoAdapter.newMessageAdapter(InviteCode.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0L;
    }

    public InviteCode(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public InviteCode(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.code = r2;
        this.status = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InviteCode) == true) goto L8;
        return false;
    L8:
        InviteCode r6 = (InviteCode) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.code, r6.code) == false) goto L15;
        if (Internal.equals(this.status, r6.status) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.code;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.status;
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
        r0.code = this.code;
        r0.status = this.status.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
