package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SetUgcTagPassReq extends AndroidMessage<SetUgcTagPassReq, Builder> {
    public static final ProtoAdapter<SetUgcTagPassReq> ADAPTER = null;
    public static final Parcelable.Creator<SetUgcTagPassReq> CREATOR = null;
    public static final String DEFAULT_NAMESPACE = "";
    public static final Boolean DEFAULT_PASS = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final String DEFAULT_TAG_ID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String namespace;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean pass;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<SetUgcTagPassReq, Builder> {
        public String namespace;
        public boolean pass;
        public int status;
        public String tag_id;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetUgcTagPassReq build() {
            return new SetUgcTagPassReq(this.namespace, Long.valueOf(this.uid), this.tag_id, Boolean.valueOf(this.pass), Integer.valueOf(this.status), super.buildUnknownFields());
        }

        public Builder namespace(String r1) {
            this.namespace = r1;
            return this;
        }

        public Builder pass(Boolean r1) {
            this.pass = r1.booleanValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder tag_id(String r1) {
            this.tag_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetUgcTagPassReq> r0 = ProtoAdapter.newMessageAdapter(SetUgcTagPassReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_PASS = Boolean.FALSE;
        DEFAULT_STATUS = 0;
    }

    public SetUgcTagPassReq(String r8, Long r9, String r10, Boolean r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SetUgcTagPassReq(String r2, Long r3, String r4, Boolean r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.namespace = r2;
        this.uid = r3;
        this.tag_id = r4;
        this.pass = r5;
        this.status = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetUgcTagPassReq) == true) goto L8;
        return false;
    L8:
        SetUgcTagPassReq r6 = (SetUgcTagPassReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.namespace, r6.namespace) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.tag_id, r6.tag_id) == false) goto L21;
        if (Internal.equals(this.pass, r6.pass) == false) goto L21;
        if (Internal.equals(this.status, r6.status) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.namespace;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tag_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.pass;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.status;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.namespace = this.namespace;
        r0.uid = this.uid.longValue();
        r0.tag_id = this.tag_id;
        r0.pass = this.pass.booleanValue();
        r0.status = this.status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
