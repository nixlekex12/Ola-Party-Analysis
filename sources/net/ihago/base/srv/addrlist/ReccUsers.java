package net.ihago.base.srv.addrlist;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ReccUsers extends AndroidMessage<ReccUsers, Builder> {
    public static final ProtoAdapter<ReccUsers> ADAPTER = null;
    public static final Parcelable.Creator<ReccUsers> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CONCAT_NICK = "";
    public static final Boolean DEFAULT_IS_READ = null;
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_RELATION = null;
    public static final EFriendTypes DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String concat_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean is_read;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer relation;

    @WireField(adapter = "net.ihago.base.srv.addrlist.EFriendTypes#ADAPTER", tag = 1)
    public final EFriendTypes type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<ReccUsers, Builder> {
        private int _type_value;
        public String avatar;
        public String concat_nick;
        public boolean is_read;
        public String nick;
        public int relation;
        public EFriendTypes type;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReccUsers build() {
            return new ReccUsers(this.type, this._type_value, this.concat_nick, Long.valueOf(this.uid), this.nick, this.avatar, Integer.valueOf(this.relation), Boolean.valueOf(this.is_read), super.buildUnknownFields());
        }

        public Builder concat_nick(String r1) {
            this.concat_nick = r1;
            return this;
        }

        public Builder is_read(Boolean r1) {
            this.is_read = r1.booleanValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder relation(Integer r1) {
            this.relation = r1.intValue();
            return this;
        }

        public Builder type(EFriendTypes r2) {
            this.type = r2;
            if (r2 == EFriendTypes.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReccUsers> r0 = ProtoAdapter.newMessageAdapter(ReccUsers.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = EFriendTypes.kFriendTypeInvalid;
        DEFAULT_UID = 0L;
        DEFAULT_RELATION = 0;
        DEFAULT_IS_READ = Boolean.FALSE;
    }

    public ReccUsers(EFriendTypes r11, int r12, String r13, Long r14, String r15, String r16, Integer r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public ReccUsers(EFriendTypes r2, int r3, String r4, Long r5, String r6, String r7, Integer r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_TYPE.getValue();
        this.type = r2;
        this._type_value = r3;
        this.concat_nick = r4;
        this.uid = r5;
        this.nick = r6;
        this.avatar = r7;
        this.relation = r8;
        this.is_read = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReccUsers) == true) goto L8;
        return false;
    L8:
        ReccUsers r6 = (ReccUsers) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L27;
        if (Internal.equals(this.concat_nick, r6.concat_nick) == false) goto L27;
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.nick, r6.nick) == false) goto L27;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L27;
        if (Internal.equals(this.relation, r6.relation) == false) goto L27;
        if (Internal.equals(this.is_read, r6.is_read) == false) goto L27;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        EFriendTypes r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._type_value) * 37;
        String r6 = this.concat_nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.relation;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_read;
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.concat_nick = this.concat_nick;
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.relation = this.relation.intValue();
        r0.is_read = this.is_read.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
