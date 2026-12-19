package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InvitePkReq extends AndroidMessage<InvitePkReq, Builder> {
    public static final ProtoAdapter<InvitePkReq> ADAPTER = null;
    public static final Parcelable.Creator<InvitePkReq> CREATOR = null;
    public static final Long DEFAULT_DURATION = null;
    public static final String DEFAULT_FROM_CID = "";
    public static final String DEFAULT_PUNISH_TEXT = "";
    public static final String DEFAULT_TO_CID = "";
    public static final Long DEFAULT_TO_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long duration;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String from_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String punish_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String to_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long to_uid;

    public static final class Builder extends Message.Builder<InvitePkReq, Builder> {
        public long duration;
        public String from_cid;
        public String punish_text;
        public String to_cid;
        public long to_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InvitePkReq build() {
            return new InvitePkReq(Long.valueOf(this.to_uid), this.from_cid, this.punish_text, Long.valueOf(this.duration), this.to_cid, super.buildUnknownFields());
        }

        public Builder duration(Long r3) {
            this.duration = r3.longValue();
            return this;
        }

        public Builder from_cid(String r1) {
            this.from_cid = r1;
            return this;
        }

        public Builder punish_text(String r1) {
            this.punish_text = r1;
            return this;
        }

        public Builder to_cid(String r1) {
            this.to_cid = r1;
            return this;
        }

        public Builder to_uid(Long r3) {
            this.to_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<InvitePkReq> r0 = ProtoAdapter.newMessageAdapter(InvitePkReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TO_UID = 0L;
        DEFAULT_DURATION = 0L;
    }

    public InvitePkReq(Long r8, String r9, String r10, Long r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public InvitePkReq(Long r2, String r3, String r4, Long r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.to_uid = r2;
        this.from_cid = r3;
        this.punish_text = r4;
        this.duration = r5;
        this.to_cid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InvitePkReq) == true) goto L8;
        return false;
    L8:
        InvitePkReq r6 = (InvitePkReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.to_uid, r6.to_uid) == false) goto L21;
        if (Internal.equals(this.from_cid, r6.from_cid) == false) goto L21;
        if (Internal.equals(this.punish_text, r6.punish_text) == false) goto L21;
        if (Internal.equals(this.duration, r6.duration) == false) goto L21;
        if (Internal.equals(this.to_cid, r6.to_cid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.to_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.from_cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.punish_text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.duration;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.to_cid;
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
        r0.to_uid = this.to_uid.longValue();
        r0.from_cid = this.from_cid;
        r0.punish_text = this.punish_text;
        r0.duration = this.duration.longValue();
        r0.to_cid = this.to_cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
