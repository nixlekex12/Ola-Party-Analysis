package net.ihago.channel.srv.share;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetStatusRes extends AndroidMessage<GetStatusRes, Builder> {
    public static final ProtoAdapter<GetStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetStatusRes> CREATOR = null;
    public static final Long DEFAULT_SHARER_UID = null;
    public static final String DEFAULT_SHARE_ID = "";
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String share_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long sharer_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer status;

    public static final class Builder extends Message.Builder<GetStatusRes, Builder> {
        public Result result;
        public String share_id;
        public long sharer_uid;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetStatusRes build() {
            return new GetStatusRes(this.result, Integer.valueOf(this.status), Long.valueOf(this.sharer_uid), this.share_id, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder share_id(String r1) {
            this.share_id = r1;
            return this;
        }

        public Builder sharer_uid(Long r3) {
            this.sharer_uid = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_SHARER_UID = 0L;
    }

    public GetStatusRes(Result r7, Integer r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetStatusRes(Result r2, Integer r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.status = r3;
        this.sharer_uid = r4;
        this.share_id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetStatusRes) == true) goto L8;
        return false;
    L8:
        GetStatusRes r6 = (GetStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.status, r6.status) == false) goto L19;
        if (Internal.equals(this.sharer_uid, r6.sharer_uid) == false) goto L19;
        if (Internal.equals(this.share_id, r6.share_id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        Long r9 = this.sharer_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.share_id;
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
        r0.result = this.result;
        r0.status = this.status.intValue();
        r0.sharer_uid = this.sharer_uid.longValue();
        r0.share_id = this.share_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
