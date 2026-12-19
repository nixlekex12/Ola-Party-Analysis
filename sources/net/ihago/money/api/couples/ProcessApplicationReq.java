package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ProcessApplicationReq extends AndroidMessage<ProcessApplicationReq, Builder> {
    public static final ProtoAdapter<ProcessApplicationReq> ADAPTER = null;
    public static final Parcelable.Creator<ProcessApplicationReq> CREATOR = null;
    public static final Long DEFAULT_CP_UID = null;
    public static final Boolean DEFAULT_IS_AGREE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cp_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_agree;

    public static final class Builder extends Message.Builder<ProcessApplicationReq, Builder> {
        public long cp_uid;
        public boolean is_agree;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ProcessApplicationReq build() {
            return new ProcessApplicationReq(Boolean.valueOf(this.is_agree), Long.valueOf(this.cp_uid), super.buildUnknownFields());
        }

        public Builder cp_uid(Long r3) {
            this.cp_uid = r3.longValue();
            return this;
        }

        public Builder is_agree(Boolean r1) {
            this.is_agree = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ProcessApplicationReq> r0 = ProtoAdapter.newMessageAdapter(ProcessApplicationReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_AGREE = Boolean.FALSE;
        DEFAULT_CP_UID = 0L;
    }

    public ProcessApplicationReq(Boolean r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ProcessApplicationReq(Boolean r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.is_agree = r2;
        this.cp_uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ProcessApplicationReq) == true) goto L8;
        return false;
    L8:
        ProcessApplicationReq r6 = (ProcessApplicationReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.is_agree, r6.is_agree) == false) goto L15;
        if (Internal.equals(this.cp_uid, r6.cp_uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_agree;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.cp_uid;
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
        r0.is_agree = this.is_agree.booleanValue();
        r0.cp_uid = this.cp_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
