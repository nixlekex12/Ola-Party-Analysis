package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AcceptMatchInviteNotify extends AndroidMessage<AcceptMatchInviteNotify, Builder> {
    public static final ProtoAdapter<AcceptMatchInviteNotify> ADAPTER = null;
    public static final Parcelable.Creator<AcceptMatchInviteNotify> CREATOR = null;
    public static final String DEFAULT_INVITEE_AVATAR = "";
    public static final String DEFAULT_INVITEE_NICK = "";
    public static final Long DEFAULT_INVITEE_SEX = null;
    public static final Long DEFAULT_INVITEE_UID = null;
    public static final Long DEFAULT_INVITER_UID = null;
    public static final String DEFAULT_INVITE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String invite_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String invitee_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String invitee_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long invitee_sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long invitee_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long inviter_uid;

    public static final class Builder extends Message.Builder<AcceptMatchInviteNotify, Builder> {
        public String invite_id;
        public String invitee_avatar;
        public String invitee_nick;
        public long invitee_sex;
        public long invitee_uid;
        public long inviter_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcceptMatchInviteNotify build() {
            return new AcceptMatchInviteNotify(this.invite_id, Long.valueOf(this.invitee_uid), Long.valueOf(this.invitee_sex), this.invitee_nick, this.invitee_avatar, Long.valueOf(this.inviter_uid), super.buildUnknownFields());
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
            return this;
        }

        public Builder invitee_avatar(String r1) {
            this.invitee_avatar = r1;
            return this;
        }

        public Builder invitee_nick(String r1) {
            this.invitee_nick = r1;
            return this;
        }

        public Builder invitee_sex(Long r3) {
            this.invitee_sex = r3.longValue();
            return this;
        }

        public Builder invitee_uid(Long r3) {
            this.invitee_uid = r3.longValue();
            return this;
        }

        public Builder inviter_uid(Long r3) {
            this.inviter_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AcceptMatchInviteNotify> r0 = ProtoAdapter.newMessageAdapter(AcceptMatchInviteNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITEE_UID = 0L;
        DEFAULT_INVITEE_SEX = 0L;
        DEFAULT_INVITER_UID = 0L;
    }

    public AcceptMatchInviteNotify(String r9, Long r10, Long r11, String r12, String r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public AcceptMatchInviteNotify(String r2, Long r3, Long r4, String r5, String r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.invite_id = r2;
        this.invitee_uid = r3;
        this.invitee_sex = r4;
        this.invitee_nick = r5;
        this.invitee_avatar = r6;
        this.inviter_uid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptMatchInviteNotify) == true) goto L8;
        return false;
    L8:
        AcceptMatchInviteNotify r6 = (AcceptMatchInviteNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L23;
        if (Internal.equals(this.invitee_uid, r6.invitee_uid) == false) goto L23;
        if (Internal.equals(this.invitee_sex, r6.invitee_sex) == false) goto L23;
        if (Internal.equals(this.invitee_nick, r6.invitee_nick) == false) goto L23;
        if (Internal.equals(this.invitee_avatar, r6.invitee_avatar) == false) goto L23;
        if (Internal.equals(this.inviter_uid, r6.inviter_uid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.invite_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.invitee_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.invitee_sex;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.invitee_nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.invitee_avatar;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.inviter_uid;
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
        r0.invite_id = this.invite_id;
        r0.invitee_uid = this.invitee_uid.longValue();
        r0.invitee_sex = this.invitee_sex.longValue();
        r0.invitee_nick = this.invitee_nick;
        r0.invitee_avatar = this.invitee_avatar;
        r0.inviter_uid = this.inviter_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
