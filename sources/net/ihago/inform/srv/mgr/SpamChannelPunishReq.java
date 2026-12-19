package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpamChannelPunishReq extends AndroidMessage<SpamChannelPunishReq, Builder> {
    public static final ProtoAdapter<SpamChannelPunishReq> ADAPTER = null;
    public static final Parcelable.Creator<SpamChannelPunishReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_FORWARD = null;
    public static final Long DEFAULT_OWNER_ID = null;
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_VCID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_forward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long owner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String vcid;

    public static final class Builder extends Message.Builder<SpamChannelPunishReq, Builder> {
        public String cid;
        public boolean is_forward;
        public long owner_id;
        public long uid;
        public String vcid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpamChannelPunishReq build() {
            return new SpamChannelPunishReq(Long.valueOf(this.uid), Long.valueOf(this.owner_id), this.cid, this.vcid, Boolean.valueOf(this.is_forward), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_forward(Boolean r1) {
            this.is_forward = r1.booleanValue();
            return this;
        }

        public Builder owner_id(Long r3) {
            this.owner_id = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder vcid(String r1) {
            this.vcid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SpamChannelPunishReq> r0 = ProtoAdapter.newMessageAdapter(SpamChannelPunishReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_OWNER_ID = 0L;
        DEFAULT_IS_FORWARD = Boolean.FALSE;
    }

    public SpamChannelPunishReq(Long r8, Long r9, String r10, String r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public SpamChannelPunishReq(Long r2, Long r3, String r4, String r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.owner_id = r3;
        this.cid = r4;
        this.vcid = r5;
        this.is_forward = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpamChannelPunishReq) == true) goto L8;
        return false;
    L8:
        SpamChannelPunishReq r6 = (SpamChannelPunishReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.owner_id, r6.owner_id) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.vcid, r6.vcid) == false) goto L21;
        if (Internal.equals(this.is_forward, r6.is_forward) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.owner_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.vcid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_forward;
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
        r0.uid = this.uid.longValue();
        r0.owner_id = this.owner_id.longValue();
        r0.cid = this.cid;
        r0.vcid = this.vcid;
        r0.is_forward = this.is_forward.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
