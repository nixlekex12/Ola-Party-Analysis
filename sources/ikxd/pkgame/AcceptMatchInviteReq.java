package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AcceptMatchInviteReq extends AndroidMessage<AcceptMatchInviteReq, Builder> {
    public static final ProtoAdapter<AcceptMatchInviteReq> ADAPTER = null;
    public static final Parcelable.Creator<AcceptMatchInviteReq> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_GAME_VER = null;
    public static final String DEFAULT_INVITEE_AVATAR = "";
    public static final String DEFAULT_INVITEE_NICK = "";
    public static final Long DEFAULT_INVITEE_SEX = null;
    public static final Long DEFAULT_INVITEE_UID = null;
    public static final String DEFAULT_INVITE_ID = "";
    public static final Boolean DEFAULT_NEED_DOWNLOAD = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long game_ver;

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

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean need_download;

    public static final class Builder extends Message.Builder<AcceptMatchInviteReq, Builder> {
        public String game_id;
        public long game_ver;
        public String invite_id;
        public String invitee_avatar;
        public String invitee_nick;
        public long invitee_sex;
        public long invitee_uid;
        public boolean need_download;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcceptMatchInviteReq build() {
            return new AcceptMatchInviteReq(this.invite_id, Long.valueOf(this.invitee_uid), Long.valueOf(this.invitee_sex), this.invitee_nick, this.invitee_avatar, this.game_id, Long.valueOf(this.game_ver), Boolean.valueOf(this.need_download), super.buildUnknownFields());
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

        public Builder need_download(Boolean r1) {
            this.need_download = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AcceptMatchInviteReq> r0 = ProtoAdapter.newMessageAdapter(AcceptMatchInviteReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITEE_UID = 0L;
        DEFAULT_INVITEE_SEX = 0L;
        DEFAULT_GAME_VER = 0L;
        DEFAULT_NEED_DOWNLOAD = Boolean.FALSE;
    }

    public AcceptMatchInviteReq(String r11, Long r12, Long r13, String r14, String r15, String r16, Long r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public AcceptMatchInviteReq(String r2, Long r3, Long r4, String r5, String r6, String r7, Long r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        this.invite_id = r2;
        this.invitee_uid = r3;
        this.invitee_sex = r4;
        this.invitee_nick = r5;
        this.invitee_avatar = r6;
        this.game_id = r7;
        this.game_ver = r8;
        this.need_download = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptMatchInviteReq) == true) goto L8;
        return false;
    L8:
        AcceptMatchInviteReq r6 = (AcceptMatchInviteReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L27;
        if (Internal.equals(this.invitee_uid, r6.invitee_uid) == false) goto L27;
        if (Internal.equals(this.invitee_sex, r6.invitee_sex) == false) goto L27;
        if (Internal.equals(this.invitee_nick, r6.invitee_nick) == false) goto L27;
        if (Internal.equals(this.invitee_avatar, r6.invitee_avatar) == false) goto L27;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L27;
        if (Internal.equals(this.game_ver, r6.game_ver) == false) goto L27;
        if (Internal.equals(this.need_download, r6.need_download) == false) goto L27;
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
        String r18 = this.game_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.game_ver;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.need_download;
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
        r0.invitee_uid = this.invitee_uid.longValue();
        r0.invitee_sex = this.invitee_sex.longValue();
        r0.invitee_nick = this.invitee_nick;
        r0.invitee_avatar = this.invitee_avatar;
        r0.game_id = this.game_id;
        r0.game_ver = this.game_ver.longValue();
        r0.need_download = this.need_download.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
