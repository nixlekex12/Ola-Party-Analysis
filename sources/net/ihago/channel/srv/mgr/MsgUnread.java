package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MsgUnread extends AndroidMessage<MsgUnread, Builder> {
    public static final ProtoAdapter<MsgUnread> ADAPTER = null;
    public static final Parcelable.Creator<MsgUnread> CREATOR = null;
    public static final Long DEFAULT_BEGIN_TIME = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_COUNT = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final Long DEFAULT_LATEST_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long begin_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long latest_timestamp;

    public static final class Builder extends Message.Builder<MsgUnread, Builder> {
        public long begin_time;
        public String cid;
        public long count;
        public long end_time;
        public long latest_timestamp;

        public Builder() {
        }

        public Builder begin_time(Long r3) {
            this.begin_time = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MsgUnread build() {
            return new MsgUnread(this.cid, Long.valueOf(this.begin_time), Long.valueOf(this.end_time), Long.valueOf(this.count), Long.valueOf(this.latest_timestamp), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder latest_timestamp(Long r3) {
            this.latest_timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MsgUnread> r0 = ProtoAdapter.newMessageAdapter(MsgUnread.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BEGIN_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_COUNT = 0L;
        DEFAULT_LATEST_TIMESTAMP = 0L;
    }

    public MsgUnread(String r8, Long r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MsgUnread(String r2, Long r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.begin_time = r3;
        this.end_time = r4;
        this.count = r5;
        this.latest_timestamp = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MsgUnread) == true) goto L8;
        return false;
    L8:
        MsgUnread r6 = (MsgUnread) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.begin_time, r6.begin_time) == false) goto L21;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L21;
        if (Internal.equals(this.count, r6.count) == false) goto L21;
        if (Internal.equals(this.latest_timestamp, r6.latest_timestamp) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.begin_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.count;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.latest_timestamp;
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
        r0.cid = this.cid;
        r0.begin_time = this.begin_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.count = this.count.longValue();
        r0.latest_timestamp = this.latest_timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
