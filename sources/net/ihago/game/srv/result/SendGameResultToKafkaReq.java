package net.ihago.game.srv.result;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendGameResultToKafkaReq extends AndroidMessage<SendGameResultToKafkaReq, Builder> {
    public static final ProtoAdapter<SendGameResultToKafkaReq> ADAPTER = null;
    public static final Parcelable.Creator<SendGameResultToKafkaReq> CREATOR = null;
    public static final String DEFAULT_GAMEID = "";
    public static final String DEFAULT_ROOMID = "";
    public static final Long DEFAULT_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> fuids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String roomid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<SendGameResultToKafkaReq, Builder> {
        public List<Long> fuids;
        public String gameid;
        public String roomid;
        public long ts;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
            this.fuids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendGameResultToKafkaReq build() {
            return new SendGameResultToKafkaReq(this.roomid, this.gameid, this.uids, this.fuids, Long.valueOf(this.ts), super.buildUnknownFields());
        }

        public Builder fuids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.fuids = r1;
            return this;
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder roomid(String r1) {
            this.roomid = r1;
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendGameResultToKafkaReq> r0 = ProtoAdapter.newMessageAdapter(SendGameResultToKafkaReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TS = 0L;
    }

    public SendGameResultToKafkaReq(String r8, String r9, List<Long> r10, List<Long> r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SendGameResultToKafkaReq(String r2, String r3, List<Long> r4, List<Long> r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.roomid = r2;
        this.gameid = r3;
        this.uids = Internal.immutableCopyOf("uids", r4);
        this.fuids = Internal.immutableCopyOf("fuids", r5);
        this.ts = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendGameResultToKafkaReq) == true) goto L8;
        return false;
    L8:
        SendGameResultToKafkaReq r6 = (SendGameResultToKafkaReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.roomid, r6.roomid) == false) goto L21;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L21;
        if (this.uids.equals(r6.uids) == false) goto L21;
        if (this.fuids.equals(r6.fuids) == false) goto L21;
        if (Internal.equals(this.ts, r6.ts) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.roomid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.gameid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((((r5 + r7) * 37) + this.uids.hashCode()) * 37) + this.fuids.hashCode()) * 37;
        Long r9 = this.ts;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.roomid = this.roomid;
        r0.gameid = this.gameid;
        r0.uids = Internal.copyOf(this.uids);
        r0.fuids = Internal.copyOf(this.fuids);
        r0.ts = this.ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
