package net.ihago.channel.srv.amongus;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportEventReq extends AndroidMessage<ReportEventReq, Builder> {
    public static final ProtoAdapter<ReportEventReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportEventReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_EVENT_TYPE = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_SEAT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer event_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long seat;

    public static final class Builder extends Message.Builder<ReportEventReq, Builder> {
        public String cid;
        public int event_type;
        public String gid;
        public long seat;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportEventReq build() {
            return new ReportEventReq(this.gid, Integer.valueOf(this.event_type), this.cid, Long.valueOf(this.seat), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder event_type(Integer r1) {
            this.event_type = r1.intValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder seat(Long r3) {
            this.seat = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportEventReq> r0 = ProtoAdapter.newMessageAdapter(ReportEventReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EVENT_TYPE = 0;
        DEFAULT_SEAT = 0L;
    }

    public ReportEventReq(String r7, Integer r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ReportEventReq(String r2, Integer r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.gid = r2;
        this.event_type = r3;
        this.cid = r4;
        this.seat = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportEventReq) == true) goto L8;
        return false;
    L8:
        ReportEventReq r6 = (ReportEventReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L19;
        if (Internal.equals(this.event_type, r6.event_type) == false) goto L19;
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.seat, r6.seat) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.event_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.seat;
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
        r0.gid = this.gid;
        r0.event_type = this.event_type.intValue();
        r0.cid = this.cid;
        r0.seat = this.seat.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
