package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetFakeOnlineNumReq extends AndroidMessage<SetFakeOnlineNumReq, Builder> {
    public static final ProtoAdapter<SetFakeOnlineNumReq> ADAPTER = null;
    public static final Parcelable.Creator<SetFakeOnlineNumReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_DELTA = null;
    public static final Long DEFAULT_ENDTIMESTAMP = null;
    public static final Long DEFAULT_NUM = null;
    public static final String DEFAULT_PID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long delta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long endTimestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String pid;

    public static final class Builder extends Message.Builder<SetFakeOnlineNumReq, Builder> {
        public String cid;
        public long delta;
        public long endTimestamp;
        public long num;
        public String pid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetFakeOnlineNumReq build() {
            return new SetFakeOnlineNumReq(Long.valueOf(this.num), this.cid, Long.valueOf(this.endTimestamp), this.pid, Long.valueOf(this.delta), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder delta(Long r3) {
            this.delta = r3.longValue();
            return this;
        }

        public Builder endTimestamp(Long r3) {
            this.endTimestamp = r3.longValue();
            return this;
        }

        public Builder num(Long r3) {
            this.num = r3.longValue();
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetFakeOnlineNumReq> r0 = ProtoAdapter.newMessageAdapter(SetFakeOnlineNumReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NUM = 0L;
        DEFAULT_ENDTIMESTAMP = 0L;
        DEFAULT_DELTA = 0L;
    }

    public SetFakeOnlineNumReq(Long r8, String r9, Long r10, String r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SetFakeOnlineNumReq(Long r2, String r3, Long r4, String r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.num = r2;
        this.cid = r3;
        this.endTimestamp = r4;
        this.pid = r5;
        this.delta = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetFakeOnlineNumReq) == true) goto L8;
        return false;
    L8:
        SetFakeOnlineNumReq r6 = (SetFakeOnlineNumReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.num, r6.num) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.endTimestamp, r6.endTimestamp) == false) goto L21;
        if (Internal.equals(this.pid, r6.pid) == false) goto L21;
        if (Internal.equals(this.delta, r6.delta) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.num;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.endTimestamp;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.pid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.delta;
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
        r0.num = this.num.longValue();
        r0.cid = this.cid;
        r0.endTimestamp = this.endTimestamp.longValue();
        r0.pid = this.pid;
        r0.delta = this.delta.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
