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
public final class GetJoinMicStatusRes extends AndroidMessage<GetJoinMicStatusRes, Builder> {
    public static final ProtoAdapter<GetJoinMicStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetJoinMicStatusRes> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final Integer DEFAULT_JOIN_MIC_TYPE = null;
    public static final Long DEFAULT_JOIN_UID = null;
    public static final Long DEFAULT_MIC_SEQID = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer join_mic_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long join_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long mic_seqid;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer status;

    public static final class Builder extends Message.Builder<GetJoinMicStatusRes, Builder> {
        public long anchor_uid;
        public int join_mic_type;
        public long join_uid;
        public long mic_seqid;
        public Result result;
        public int status;

        public Builder() {
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetJoinMicStatusRes build() {
            return new GetJoinMicStatusRes(this.result, Integer.valueOf(this.status), Long.valueOf(this.anchor_uid), Long.valueOf(this.join_uid), Integer.valueOf(this.join_mic_type), Long.valueOf(this.mic_seqid), super.buildUnknownFields());
        }

        public Builder join_mic_type(Integer r1) {
            this.join_mic_type = r1.intValue();
            return this;
        }

        public Builder join_uid(Long r3) {
            this.join_uid = r3.longValue();
            return this;
        }

        public Builder mic_seqid(Long r3) {
            this.mic_seqid = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetJoinMicStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetJoinMicStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_JOIN_UID = 0L;
        DEFAULT_JOIN_MIC_TYPE = 0;
        DEFAULT_MIC_SEQID = 0L;
    }

    public GetJoinMicStatusRes(Result r9, Integer r10, Long r11, Long r12, Integer r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetJoinMicStatusRes(Result r2, Integer r3, Long r4, Long r5, Integer r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.status = r3;
        this.anchor_uid = r4;
        this.join_uid = r5;
        this.join_mic_type = r6;
        this.mic_seqid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetJoinMicStatusRes) == true) goto L8;
        return false;
    L8:
        GetJoinMicStatusRes r6 = (GetJoinMicStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.status, r6.status) == false) goto L23;
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L23;
        if (Internal.equals(this.join_uid, r6.join_uid) == false) goto L23;
        if (Internal.equals(this.join_mic_type, r6.join_mic_type) == false) goto L23;
        if (Internal.equals(this.mic_seqid, r6.mic_seqid) == false) goto L23;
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
        Integer r6 = this.status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.anchor_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.join_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.join_mic_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.mic_seqid;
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
        r0.status = this.status.intValue();
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.join_uid = this.join_uid.longValue();
        r0.join_mic_type = this.join_mic_type.intValue();
        r0.mic_seqid = this.mic_seqid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
