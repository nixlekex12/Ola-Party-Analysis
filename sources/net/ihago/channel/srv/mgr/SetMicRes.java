package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetMicRes extends AndroidMessage<SetMicRes, Builder> {
    public static final ProtoAdapter<SetMicRes> ADAPTER = null;
    public static final Parcelable.Creator<SetMicRes> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Integer DEFAULT_MIC_BAN = null;
    public static final Integer DEFAULT_MIC_CLOSE = null;
    public static final Integer DEFAULT_SEAT = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer mic_ban;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer mic_close;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long uid;

    public static final class Builder extends Message.Builder<SetMicRes, Builder> {
        public String cid;
        public int mic_ban;
        public int mic_close;
        public Result result;
        public int seat;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetMicRes build() {
            return new SetMicRes(this.result, this.cid, Integer.valueOf(this.mic_ban), Integer.valueOf(this.mic_close), Long.valueOf(this.uid), Integer.valueOf(this.seat), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder mic_ban(Integer r1) {
            this.mic_ban = r1.intValue();
            return this;
        }

        public Builder mic_close(Integer r1) {
            this.mic_close = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SetMicRes> r0 = ProtoAdapter.newMessageAdapter(SetMicRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MIC_BAN = 0;
        DEFAULT_MIC_CLOSE = 0;
        DEFAULT_UID = 0L;
        DEFAULT_SEAT = 0;
    }

    public SetMicRes(Result r9, String r10, Integer r11, Integer r12, Long r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public SetMicRes(Result r2, String r3, Integer r4, Integer r5, Long r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.cid = r3;
        this.mic_ban = r4;
        this.mic_close = r5;
        this.uid = r6;
        this.seat = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetMicRes) == true) goto L8;
        return false;
    L8:
        SetMicRes r6 = (SetMicRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.mic_ban, r6.mic_ban) == false) goto L23;
        if (Internal.equals(this.mic_close, r6.mic_close) == false) goto L23;
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.seat, r6.seat) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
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
        Integer r9 = this.mic_ban;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.mic_close;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.seat;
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
        r0.result = this.result;
        r0.cid = this.cid;
        r0.mic_ban = this.mic_ban.intValue();
        r0.mic_close = this.mic_close.intValue();
        r0.uid = this.uid.longValue();
        r0.seat = this.seat.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
