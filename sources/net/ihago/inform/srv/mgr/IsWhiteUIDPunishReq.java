package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class IsWhiteUIDPunishReq extends AndroidMessage<IsWhiteUIDPunishReq, Builder> {
    public static final ProtoAdapter<IsWhiteUIDPunishReq> ADAPTER = null;
    public static final Parcelable.Creator<IsWhiteUIDPunishReq> CREATOR = null;
    public static final String DEFAULT_APP_ID = "";
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_REASON = "";
    public static final String DEFAULT_REASON_CODE = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String app_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reason_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<IsWhiteUIDPunishReq, Builder> {
        public String app_id;
        public String cid;
        public String reason;
        public String reason_code;
        public long uid;

        public Builder() {
        }

        public Builder app_id(String r1) {
            this.app_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IsWhiteUIDPunishReq build() {
            return new IsWhiteUIDPunishReq(Long.valueOf(this.uid), this.app_id, this.reason_code, this.cid, this.reason, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder reason_code(String r1) {
            this.reason_code = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IsWhiteUIDPunishReq> r0 = ProtoAdapter.newMessageAdapter(IsWhiteUIDPunishReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public IsWhiteUIDPunishReq(Long r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public IsWhiteUIDPunishReq(Long r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.app_id = r3;
        this.reason_code = r4;
        this.cid = r5;
        this.reason = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IsWhiteUIDPunishReq) == true) goto L8;
        return false;
    L8:
        IsWhiteUIDPunishReq r6 = (IsWhiteUIDPunishReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.app_id, r6.app_id) == false) goto L21;
        if (Internal.equals(this.reason_code, r6.reason_code) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.reason, r6.reason) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.app_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.reason_code;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.reason;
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
        r0.uid = this.uid.longValue();
        r0.app_id = this.app_id;
        r0.reason_code = this.reason_code;
        r0.cid = this.cid;
        r0.reason = this.reason;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
