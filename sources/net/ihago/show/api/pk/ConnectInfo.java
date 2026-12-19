package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ConnectInfo extends AndroidMessage<ConnectInfo, Builder> {
    public static final ProtoAdapter<ConnectInfo> ADAPTER = null;
    public static final Parcelable.Creator<ConnectInfo> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_OTHER_CID = "";
    public static final Long DEFAULT_OTHER_UID = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String other_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long other_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long uid;

    public static final class Builder extends Message.Builder<ConnectInfo, Builder> {
        public String cid;
        public String other_cid;
        public long other_uid;
        public long start_time;
        public int status;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ConnectInfo build() {
            return new ConnectInfo(Integer.valueOf(this.status), Long.valueOf(this.start_time), Long.valueOf(this.other_uid), this.other_cid, Long.valueOf(this.uid), this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder other_cid(String r1) {
            this.other_cid = r1;
            return this;
        }

        public Builder other_uid(Long r3) {
            this.other_uid = r3.longValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ConnectInfo> r0 = ProtoAdapter.newMessageAdapter(ConnectInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_START_TIME = 0L;
        DEFAULT_OTHER_UID = 0L;
        DEFAULT_UID = 0L;
    }

    public ConnectInfo(Integer r9, Long r10, Long r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ConnectInfo(Integer r2, Long r3, Long r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.status = r2;
        this.start_time = r3;
        this.other_uid = r4;
        this.other_cid = r5;
        this.uid = r6;
        this.cid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConnectInfo) == true) goto L8;
        return false;
    L8:
        ConnectInfo r6 = (ConnectInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.status, r6.status) == false) goto L23;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L23;
        if (Internal.equals(this.other_uid, r6.other_uid) == false) goto L23;
        if (Internal.equals(this.other_cid, r6.other_cid) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.status;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.start_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.other_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.other_cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.cid;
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
        r0.status = this.status.intValue();
        r0.start_time = this.start_time.longValue();
        r0.other_uid = this.other_uid.longValue();
        r0.other_cid = this.other_cid;
        r0.uid = this.uid.longValue();
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
