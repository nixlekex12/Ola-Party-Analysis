package net.ihago.ymicro.api.interactivegamematch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CancelInviteNotify extends AndroidMessage<CancelInviteNotify, Builder> {
    public static final ProtoAdapter<CancelInviteNotify> ADAPTER = null;
    public static final Parcelable.Creator<CancelInviteNotify> CREATOR = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_INVITEE = null;
    public static final Long DEFAULT_INVITER = null;
    public static final String DEFAULT_INVITER_CID = "";
    public static final String DEFAULT_INVITE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String invite_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long invitee;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long inviter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String inviter_cid;

    public static final class Builder extends Message.Builder<CancelInviteNotify, Builder> {
        public String gid;
        public String invite_id;
        public long invitee;
        public long inviter;
        public String inviter_cid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CancelInviteNotify build() {
            return new CancelInviteNotify(Long.valueOf(this.inviter), Long.valueOf(this.invitee), this.invite_id, this.gid, this.inviter_cid, super.buildUnknownFields());
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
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
    }

    static {
        ProtoAdapter<CancelInviteNotify> r0 = ProtoAdapter.newMessageAdapter(CancelInviteNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITER = 0L;
        DEFAULT_INVITEE = 0L;
    }

    public CancelInviteNotify(Long r8, Long r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CancelInviteNotify(Long r2, Long r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.inviter = r2;
        this.invitee = r3;
        this.invite_id = r4;
        this.gid = r5;
        this.inviter_cid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CancelInviteNotify) == true) goto L8;
        return false;
    L8:
        CancelInviteNotify r6 = (CancelInviteNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.inviter, r6.inviter) == false) goto L21;
        if (Internal.equals(this.invitee, r6.invitee) == false) goto L21;
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L21;
        if (Internal.equals(this.gid, r6.gid) == false) goto L21;
        if (Internal.equals(this.inviter_cid, r6.inviter_cid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.inviter;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.invitee;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.invite_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.gid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.inviter_cid;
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
        r0.inviter = this.inviter.longValue();
        r0.invitee = this.invitee.longValue();
        r0.invite_id = this.invite_id;
        r0.gid = this.gid;
        r0.inviter_cid = this.inviter_cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
