package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CleanBlacklistScoreReq extends AndroidMessage<CleanBlacklistScoreReq, Builder> {
    public static final ProtoAdapter<CleanBlacklistScoreReq> ADAPTER = null;
    public static final Parcelable.Creator<CleanBlacklistScoreReq> CREATOR = null;
    public static final String DEFAULT_FID = "";
    public static final Long DEFAULT_SEQUENCE = null;
    public static final String DEFAULT_TOKEN = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long uid;

    public static final class Builder extends Message.Builder<CleanBlacklistScoreReq, Builder> {
        public String fid;
        public long sequence;
        public String token;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CleanBlacklistScoreReq build() {
            return new CleanBlacklistScoreReq(Long.valueOf(this.sequence), this.token, this.fid, Long.valueOf(this.uid), super.buildUnknownFields());
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CleanBlacklistScoreReq> r0 = ProtoAdapter.newMessageAdapter(CleanBlacklistScoreReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_UID = 0L;
    }

    public CleanBlacklistScoreReq(Long r7, String r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CleanBlacklistScoreReq(Long r2, String r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.sequence = r2;
        this.token = r3;
        this.fid = r4;
        this.uid = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CleanBlacklistScoreReq) == true) goto L8;
        return false;
    L8:
        CleanBlacklistScoreReq r6 = (CleanBlacklistScoreReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L19;
        if (Internal.equals(this.token, r6.token) == false) goto L19;
        if (Internal.equals(this.fid, r6.fid) == false) goto L19;
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.token;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.fid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.uid;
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
        r0.sequence = this.sequence.longValue();
        r0.token = this.token;
        r0.fid = this.fid;
        r0.uid = this.uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
