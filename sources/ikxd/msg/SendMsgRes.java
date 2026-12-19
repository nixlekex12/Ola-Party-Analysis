package ikxd.msg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SendMsgRes extends AndroidMessage<SendMsgRes, Builder> {
    public static final ProtoAdapter<SendMsgRes> ADAPTER = null;
    public static final Parcelable.Creator<SendMsgRes> CREATOR = null;
    public static final Long DEFAULT_SEND_TIME = null;
    public static final String DEFAULT_SEQ = "";
    public static final String DEFAULT_SERVER_SEQ = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long send_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String seq;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String server_seq;

    public static final class Builder extends Message.Builder<SendMsgRes, Builder> {
        public long send_time;
        public String seq;
        public String server_seq;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SendMsgRes build() {
            return new SendMsgRes(this.seq, this.server_seq, Long.valueOf(this.send_time), super.buildUnknownFields());
        }

        public Builder send_time(Long r3) {
            this.send_time = r3.longValue();
            return this;
        }

        public Builder seq(String r1) {
            this.seq = r1;
            return this;
        }

        public Builder server_seq(String r1) {
            this.server_seq = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendMsgRes> r0 = ProtoAdapter.newMessageAdapter(SendMsgRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEND_TIME = 0L;
    }

    public SendMsgRes(String r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public SendMsgRes(String r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.seq = r2;
        this.server_seq = r3;
        this.send_time = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendMsgRes) == true) goto L8;
        return false;
    L8:
        SendMsgRes r6 = (SendMsgRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.seq, r6.seq) == false) goto L17;
        if (Internal.equals(this.server_seq, r6.server_seq) == false) goto L17;
        if (Internal.equals(this.send_time, r6.send_time) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.seq;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.server_seq;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.send_time;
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
        r0.seq = this.seq;
        r0.server_seq = this.server_seq;
        r0.send_time = this.send_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
