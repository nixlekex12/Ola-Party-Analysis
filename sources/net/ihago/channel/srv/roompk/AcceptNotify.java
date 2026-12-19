package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AcceptNotify extends AndroidMessage<AcceptNotify, Builder> {
    public static final ProtoAdapter<AcceptNotify> ADAPTER = null;
    public static final Parcelable.Creator<AcceptNotify> CREATOR = null;
    public static final Long DEFAULT_INVITEE = null;
    public static final String DEFAULT_INVITEE_CID = "";
    public static final Long DEFAULT_INVITER = null;
    public static final String DEFAULT_INVITER_CID = "";
    public static final String DEFAULT_INVITE_ID = "";
    public static final Boolean DEFAULT_PLAY_AGAIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String invite_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long invitee;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String invitee_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long inviter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String inviter_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean play_again;

    public static final class Builder extends Message.Builder<AcceptNotify, Builder> {
        public String invite_id;
        public long invitee;
        public String invitee_cid;
        public long inviter;
        public String inviter_cid;
        public boolean play_again;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcceptNotify build() {
            return new AcceptNotify(Long.valueOf(this.inviter), this.inviter_cid, Long.valueOf(this.invitee), this.invitee_cid, this.invite_id, Boolean.valueOf(this.play_again), super.buildUnknownFields());
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
            return this;
        }

        public Builder invitee(Long r3) {
            this.invitee = r3.longValue();
            return this;
        }

        public Builder invitee_cid(String r1) {
            this.invitee_cid = r1;
            return this;
        }

        public Builder inviter(Long r3) {
            this.inviter = r3.longValue();
            return this;
        }

        public Builder inviter_cid(String r1) {
            this.inviter_cid = r1;
            return this;
        }

        public Builder play_again(Boolean r1) {
            this.play_again = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AcceptNotify> r0 = ProtoAdapter.newMessageAdapter(AcceptNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITER = 0L;
        DEFAULT_INVITEE = 0L;
        DEFAULT_PLAY_AGAIN = Boolean.FALSE;
    }

    public AcceptNotify(Long r9, String r10, Long r11, String r12, String r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public AcceptNotify(Long r2, String r3, Long r4, String r5, String r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.inviter = r2;
        this.inviter_cid = r3;
        this.invitee = r4;
        this.invitee_cid = r5;
        this.invite_id = r6;
        this.play_again = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptNotify) == true) goto L8;
        return false;
    L8:
        AcceptNotify r6 = (AcceptNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.inviter, r6.inviter) == false) goto L23;
        if (Internal.equals(this.inviter_cid, r6.inviter_cid) == false) goto L23;
        if (Internal.equals(this.invitee, r6.invitee) == false) goto L23;
        if (Internal.equals(this.invitee_cid, r6.invitee_cid) == false) goto L23;
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L23;
        if (Internal.equals(this.play_again, r6.play_again) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.inviter;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.inviter_cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.invitee;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.invitee_cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.invite_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.play_again;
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
        r0.inviter = this.inviter.longValue();
        r0.inviter_cid = this.inviter_cid;
        r0.invitee = this.invitee.longValue();
        r0.invitee_cid = this.invitee_cid;
        r0.invite_id = this.invite_id;
        r0.play_again = this.play_again.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
