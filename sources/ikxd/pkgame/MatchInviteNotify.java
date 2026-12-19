package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class MatchInviteNotify extends AndroidMessage<MatchInviteNotify, Builder> {
    public static final ProtoAdapter<MatchInviteNotify> ADAPTER = null;
    public static final Parcelable.Creator<MatchInviteNotify> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_GAME_VER = null;
    public static final Long DEFAULT_INVITEE_UID = null;
    public static final String DEFAULT_INVITER_AVATAR = "";
    public static final String DEFAULT_INVITER_NICK = "";
    public static final Long DEFAULT_INVITER_SEX = null;
    public static final Long DEFAULT_INVITER_UID = null;
    public static final String DEFAULT_INVITE_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long game_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String invite_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long invitee_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String inviter_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String inviter_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long inviter_sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long inviter_uid;

    public static final class Builder extends Message.Builder<MatchInviteNotify, Builder> {
        public String game_id;
        public long game_ver;
        public String invite_id;
        public long invitee_uid;
        public String inviter_avatar;
        public String inviter_nick;
        public long inviter_sex;
        public long inviter_uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MatchInviteNotify build() {
            return new MatchInviteNotify(this.invite_id, this.game_id, Long.valueOf(this.game_ver), Long.valueOf(this.invitee_uid), Long.valueOf(this.inviter_uid), Long.valueOf(this.inviter_sex), this.inviter_nick, this.inviter_avatar, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder game_ver(Long r3) {
            this.game_ver = r3.longValue();
            return this;
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
            return this;
        }

        public Builder invitee_uid(Long r3) {
            this.invitee_uid = r3.longValue();
            return this;
        }

        public Builder inviter_avatar(String r1) {
            this.inviter_avatar = r1;
            return this;
        }

        public Builder inviter_nick(String r1) {
            this.inviter_nick = r1;
            return this;
        }

        public Builder inviter_sex(Long r3) {
            this.inviter_sex = r3.longValue();
            return this;
        }

        public Builder inviter_uid(Long r3) {
            this.inviter_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MatchInviteNotify> r0 = ProtoAdapter.newMessageAdapter(MatchInviteNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_VER = 0L;
        DEFAULT_INVITEE_UID = 0L;
        DEFAULT_INVITER_UID = 0L;
        DEFAULT_INVITER_SEX = 0L;
    }

    public MatchInviteNotify(String r11, String r12, Long r13, Long r14, Long r15, Long r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public MatchInviteNotify(String r2, String r3, Long r4, Long r5, Long r6, Long r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.invite_id = r2;
        this.game_id = r3;
        this.game_ver = r4;
        this.invitee_uid = r5;
        this.inviter_uid = r6;
        this.inviter_sex = r7;
        this.inviter_nick = r8;
        this.inviter_avatar = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MatchInviteNotify) == true) goto L8;
        return false;
    L8:
        MatchInviteNotify r6 = (MatchInviteNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L27;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L27;
        if (Internal.equals(this.game_ver, r6.game_ver) == false) goto L27;
        if (Internal.equals(this.invitee_uid, r6.invitee_uid) == false) goto L27;
        if (Internal.equals(this.inviter_uid, r6.inviter_uid) == false) goto L27;
        if (Internal.equals(this.inviter_sex, r6.inviter_sex) == false) goto L27;
        if (Internal.equals(this.inviter_nick, r6.inviter_nick) == false) goto L27;
        if (Internal.equals(this.inviter_avatar, r6.inviter_avatar) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.invite_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.game_ver;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.invitee_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.inviter_uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.inviter_sex;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.inviter_nick;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.inviter_avatar;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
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
    L37:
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
        r0.game_id = this.game_id;
        r0.game_ver = this.game_ver.longValue();
        r0.invitee_uid = this.invitee_uid.longValue();
        r0.inviter_uid = this.inviter_uid.longValue();
        r0.inviter_sex = this.inviter_sex.longValue();
        r0.inviter_nick = this.inviter_nick;
        r0.inviter_avatar = this.inviter_avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
