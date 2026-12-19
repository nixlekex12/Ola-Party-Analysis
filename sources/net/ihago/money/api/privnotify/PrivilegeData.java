package net.ihago.money.api.privnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PrivilegeData extends AndroidMessage<PrivilegeData, Builder> {
    public static final ProtoAdapter<PrivilegeData> ADAPTER = null;
    public static final Parcelable.Creator<PrivilegeData> CREATOR = null;
    public static final Long DEFAULT_EXPIRE_TS = null;
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_RES_URL = "";
    public static final String DEFAULT_SEQ_ID = "";
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long expire_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String res_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PrivilegeData, Builder> {
        public long expire_ts;
        public long id;
        public String res_url;
        public String seq_id;
        public int type;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PrivilegeData build() {
            return new PrivilegeData(Long.valueOf(this.uid), Long.valueOf(this.id), Integer.valueOf(this.type), this.res_url, Long.valueOf(this.expire_ts), this.seq_id, super.buildUnknownFields());
        }

        public Builder expire_ts(Long r3) {
            this.expire_ts = r3.longValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder res_url(String r1) {
            this.res_url = r1;
            return this;
        }

        public Builder seq_id(String r1) {
            this.seq_id = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PrivilegeData> r0 = ProtoAdapter.newMessageAdapter(PrivilegeData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_ID = 0L;
        DEFAULT_TYPE = 0;
        DEFAULT_EXPIRE_TS = 0L;
    }

    public PrivilegeData(Long r9, Long r10, Integer r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public PrivilegeData(Long r2, Long r3, Integer r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.id = r3;
        this.type = r4;
        this.res_url = r5;
        this.expire_ts = r6;
        this.seq_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrivilegeData) == true) goto L8;
        return false;
    L8:
        PrivilegeData r6 = (PrivilegeData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(this.res_url, r6.res_url) == false) goto L23;
        if (Internal.equals(this.expire_ts, r6.expire_ts) == false) goto L23;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.res_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.expire_ts;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.seq_id;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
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
        r0.id = this.id.longValue();
        r0.type = this.type.intValue();
        r0.res_url = this.res_url;
        r0.expire_ts = this.expire_ts.longValue();
        r0.seq_id = this.seq_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
