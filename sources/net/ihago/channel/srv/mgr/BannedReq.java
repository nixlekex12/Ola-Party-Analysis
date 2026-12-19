package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BannedReq extends AndroidMessage<BannedReq, Builder> {
    public static final ProtoAdapter<BannedReq> ADAPTER = null;
    public static final Parcelable.Creator<BannedReq> CREATOR = null;
    public static final Boolean DEFAULT_BANNED = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_ONLY_THIS = null;
    public static final Long DEFAULT_TIME = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean banned;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean only_this;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<BannedReq, Builder> {
        public boolean banned;
        public String cid;
        public boolean only_this;
        public long time;
        public long uid;

        public Builder() {
        }

        public Builder banned(Boolean r1) {
            this.banned = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BannedReq build() {
            return new BannedReq(this.cid, Long.valueOf(this.uid), Long.valueOf(this.time), Boolean.valueOf(this.only_this), Boolean.valueOf(this.banned), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder only_this(Boolean r1) {
            this.only_this = r1.booleanValue();
            return this;
        }

        public Builder time(Long r3) {
            this.time = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BannedReq> r0 = ProtoAdapter.newMessageAdapter(BannedReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TIME = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ONLY_THIS = r1;
        DEFAULT_BANNED = r1;
    }

    public BannedReq(String r8, Long r9, Long r10, Boolean r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public BannedReq(String r2, Long r3, Long r4, Boolean r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.uid = r3;
        this.time = r4;
        this.only_this = r5;
        this.banned = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BannedReq) == true) goto L8;
        return false;
    L8:
        BannedReq r6 = (BannedReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.time, r6.time) == false) goto L21;
        if (Internal.equals(this.only_this, r6.only_this) == false) goto L21;
        if (Internal.equals(this.banned, r6.banned) == false) goto L21;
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
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.only_this;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.banned;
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
        r0.uid = this.uid.longValue();
        r0.time = this.time.longValue();
        r0.only_this = this.only_this.booleanValue();
        r0.banned = this.banned.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
