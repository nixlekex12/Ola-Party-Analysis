package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InviteNotify extends AndroidMessage<InviteNotify, Builder> {
    public static final ProtoAdapter<InviteNotify> ADAPTER = null;
    public static final Parcelable.Creator<InviteNotify> CREATOR = null;
    public static final Long DEFAULT_INVITEE = null;
    public static final Long DEFAULT_INVITER = null;
    public static final String DEFAULT_INVITER_CID = "";
    public static final String DEFAULT_INVITE_ID = "";
    public static final Integer DEFAULT_INVITE_SECONDS = null;
    public static final Boolean DEFAULT_PLAY_AGAIN = null;
    public static final String DEFAULT_PLAY_AGAIN_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String invite_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer invite_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long invitee;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long inviter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String inviter_cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean play_again;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String play_again_cid;

    public static final class Builder extends Message.Builder<InviteNotify, Builder> {
        public String invite_id;
        public int invite_seconds;
        public long invitee;
        public long inviter;
        public String inviter_cid;
        public boolean play_again;
        public String play_again_cid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InviteNotify build() {
            return new InviteNotify(Long.valueOf(this.inviter), this.inviter_cid, Long.valueOf(this.invitee), this.invite_id, Boolean.valueOf(this.play_again), this.play_again_cid, Integer.valueOf(this.invite_seconds), super.buildUnknownFields());
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
            return this;
        }

        public Builder invite_seconds(Integer r1) {
            this.invite_seconds = r1.intValue();
            return this;
        }

        public Builder invitee(Long r3) {
            this.invitee = r3.longValue();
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

        public Builder play_again_cid(String r1) {
            this.play_again_cid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InviteNotify> r0 = ProtoAdapter.newMessageAdapter(InviteNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITER = 0L;
        DEFAULT_INVITEE = 0L;
        DEFAULT_PLAY_AGAIN = Boolean.FALSE;
        DEFAULT_INVITE_SECONDS = 0;
    }

    public InviteNotify(Long r10, String r11, Long r12, String r13, Boolean r14, String r15, Integer r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public InviteNotify(Long r2, String r3, Long r4, String r5, Boolean r6, String r7, Integer r8, ByteString r9) {
        super(ADAPTER, r9);
        this.inviter = r2;
        this.inviter_cid = r3;
        this.invitee = r4;
        this.invite_id = r5;
        this.play_again = r6;
        this.play_again_cid = r7;
        this.invite_seconds = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InviteNotify) == true) goto L8;
        return false;
    L8:
        InviteNotify r6 = (InviteNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.inviter, r6.inviter) == false) goto L25;
        if (Internal.equals(this.inviter_cid, r6.inviter_cid) == false) goto L25;
        if (Internal.equals(this.invitee, r6.invitee) == false) goto L25;
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L25;
        if (Internal.equals(this.play_again, r6.play_again) == false) goto L25;
        if (Internal.equals(this.play_again_cid, r6.play_again_cid) == false) goto L25;
        if (Internal.equals(this.invite_seconds, r6.invite_seconds) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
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
        String r12 = this.invite_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.play_again;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.play_again_cid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.invite_seconds;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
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
        r0.invite_id = this.invite_id;
        r0.play_again = this.play_again.booleanValue();
        r0.play_again_cid = this.play_again_cid;
        r0.invite_seconds = this.invite_seconds.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
