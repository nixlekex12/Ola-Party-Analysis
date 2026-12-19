package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckFakeStrategyReq extends AndroidMessage<CheckFakeStrategyReq, Builder> {
    public static final ProtoAdapter<CheckFakeStrategyReq> ADAPTER = null;
    public static final Parcelable.Creator<CheckFakeStrategyReq> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_OPPO_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long oppo_uid;

    public static final class Builder extends Message.Builder<CheckFakeStrategyReq, Builder> {
        public String gid;
        public long oppo_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckFakeStrategyReq build() {
            return new CheckFakeStrategyReq(this.gid, Long.valueOf(this.oppo_uid), super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder oppo_uid(Long r3) {
            this.oppo_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CheckFakeStrategyReq> r0 = ProtoAdapter.newMessageAdapter(CheckFakeStrategyReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPPO_UID = 0L;
    }

    public CheckFakeStrategyReq(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CheckFakeStrategyReq(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.gid = r2;
        this.oppo_uid = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CheckFakeStrategyReq) == true) goto L8;
        return false;
    L8:
        CheckFakeStrategyReq r6 = (CheckFakeStrategyReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L15;
        if (Internal.equals(this.oppo_uid, r6.oppo_uid) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.oppo_uid;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.oppo_uid = this.oppo_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
