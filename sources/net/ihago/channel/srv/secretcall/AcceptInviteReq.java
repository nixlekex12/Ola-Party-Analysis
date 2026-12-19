package net.ihago.channel.srv.secretcall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AcceptInviteReq extends AndroidMessage<AcceptInviteReq, Builder> {
    public static final ProtoAdapter<AcceptInviteReq> ADAPTER = null;
    public static final Parcelable.Creator<AcceptInviteReq> CREATOR = null;
    public static final Long DEFAULT_INVITER = null;
    public static final String DEFAULT_INVITER_MATCH_ID = "";
    public static final Integer DEFAULT_INVITE_TYPE = null;
    public static final String DEFAULT_MATCH_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer invite_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long inviter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String inviter_match_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String match_id;

    public static final class Builder extends Message.Builder<AcceptInviteReq, Builder> {
        public int invite_type;
        public long inviter;
        public String inviter_match_id;
        public String match_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcceptInviteReq build() {
            return new AcceptInviteReq(this.inviter_match_id, this.match_id, Long.valueOf(this.inviter), Integer.valueOf(this.invite_type), super.buildUnknownFields());
        }

        public Builder invite_type(Integer r1) {
            this.invite_type = r1.intValue();
            return this;
        }

        public Builder inviter(Long r3) {
            this.inviter = r3.longValue();
            return this;
        }

        public Builder inviter_match_id(String r1) {
            this.inviter_match_id = r1;
            return this;
        }

        public Builder match_id(String r1) {
            this.match_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AcceptInviteReq> r0 = ProtoAdapter.newMessageAdapter(AcceptInviteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITER = 0L;
        DEFAULT_INVITE_TYPE = 0;
    }

    public AcceptInviteReq(String r7, String r8, Long r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AcceptInviteReq(String r2, String r3, Long r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.inviter_match_id = r2;
        this.match_id = r3;
        this.inviter = r4;
        this.invite_type = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptInviteReq) == true) goto L8;
        return false;
    L8:
        AcceptInviteReq r6 = (AcceptInviteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.inviter_match_id, r6.inviter_match_id) == false) goto L19;
        if (Internal.equals(this.match_id, r6.match_id) == false) goto L19;
        if (Internal.equals(this.inviter, r6.inviter) == false) goto L19;
        if (Internal.equals(this.invite_type, r6.invite_type) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.inviter_match_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.match_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.inviter;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.invite_type;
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
        r0.inviter_match_id = this.inviter_match_id;
        r0.match_id = this.match_id;
        r0.inviter = this.inviter.longValue();
        r0.invite_type = this.invite_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
