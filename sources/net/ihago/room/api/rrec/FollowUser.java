package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FollowUser extends AndroidMessage<FollowUser, Builder> {
    public static final ProtoAdapter<FollowUser> ADAPTER = null;
    public static final Parcelable.Creator<FollowUser> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_GENDER = null;
    public static final Boolean DEFAULT_IS_FOLLOWED = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_followed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<FollowUser, Builder> {
        public String avatar;
        public int gender;
        public boolean is_followed;
        public String nick;
        public long uid;

        public Builder() {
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
        public FollowUser build() {
            return new FollowUser(Long.valueOf(this.uid), this.nick, this.avatar, Integer.valueOf(this.gender), Boolean.valueOf(this.is_followed), super.buildUnknownFields());
        }

        public Builder gender(Integer r1) {
            this.gender = r1.intValue();
            return this;
        }

        public Builder is_followed(Boolean r1) {
            this.is_followed = r1.booleanValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FollowUser> r0 = ProtoAdapter.newMessageAdapter(FollowUser.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_GENDER = 0;
        DEFAULT_IS_FOLLOWED = Boolean.FALSE;
    }

    public FollowUser(Long r8, String r9, String r10, Integer r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public FollowUser(Long r2, String r3, String r4, Integer r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.nick = r3;
        this.avatar = r4;
        this.gender = r5;
        this.is_followed = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FollowUser) == true) goto L8;
        return false;
    L8:
        FollowUser r6 = (FollowUser) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.nick, r6.nick) == false) goto L21;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L21;
        if (Internal.equals(this.gender, r6.gender) == false) goto L21;
        if (Internal.equals(this.is_followed, r6.is_followed) == false) goto L21;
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
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.gender;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_followed;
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
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.gender = this.gender.intValue();
        r0.is_followed = this.is_followed.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
