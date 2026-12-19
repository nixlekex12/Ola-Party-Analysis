package net.ihago.money.api.mgrstat;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserRoomRole extends AndroidMessage<UserRoomRole, Builder> {
    public static final ProtoAdapter<UserRoomRole> ADAPTER = null;
    public static final Parcelable.Creator<UserRoomRole> CREATOR = null;
    public static final Boolean DEFAULT_HAS_AUTHORITY = null;
    public static final Boolean DEFAULT_IS_ANCHOR = null;
    public static final Boolean DEFAULT_IS_EXCELLENT = null;
    public static final Boolean DEFAULT_IS_MANAGER = null;
    public static final Boolean DEFAULT_IS_OWNER = null;
    public static final Boolean DEFAULT_IS_WHITE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean has_authority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_excellent;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_manager;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_white;

    public static final class Builder extends Message.Builder<UserRoomRole, Builder> {
        public boolean has_authority;
        public boolean is_anchor;
        public boolean is_excellent;
        public boolean is_manager;
        public boolean is_owner;
        public boolean is_white;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserRoomRole build() {
            return new UserRoomRole(Boolean.valueOf(this.is_owner), Boolean.valueOf(this.is_manager), Boolean.valueOf(this.is_white), Boolean.valueOf(this.has_authority), Boolean.valueOf(this.is_anchor), Boolean.valueOf(this.is_excellent), super.buildUnknownFields());
        }

        public Builder has_authority(Boolean r1) {
            this.has_authority = r1.booleanValue();
            return this;
        }

        public Builder is_anchor(Boolean r1) {
            this.is_anchor = r1.booleanValue();
            return this;
        }

        public Builder is_excellent(Boolean r1) {
            this.is_excellent = r1.booleanValue();
            return this;
        }

        public Builder is_manager(Boolean r1) {
            this.is_manager = r1.booleanValue();
            return this;
        }

        public Builder is_owner(Boolean r1) {
            this.is_owner = r1.booleanValue();
            return this;
        }

        public Builder is_white(Boolean r1) {
            this.is_white = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserRoomRole> r0 = ProtoAdapter.newMessageAdapter(UserRoomRole.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_OWNER = r1;
        DEFAULT_IS_MANAGER = r1;
        DEFAULT_IS_WHITE = r1;
        DEFAULT_HAS_AUTHORITY = r1;
        DEFAULT_IS_ANCHOR = r1;
        DEFAULT_IS_EXCELLENT = r1;
    }

    public UserRoomRole(Boolean r9, Boolean r10, Boolean r11, Boolean r12, Boolean r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public UserRoomRole(Boolean r2, Boolean r3, Boolean r4, Boolean r5, Boolean r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.is_owner = r2;
        this.is_manager = r3;
        this.is_white = r4;
        this.has_authority = r5;
        this.is_anchor = r6;
        this.is_excellent = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserRoomRole) == true) goto L8;
        return false;
    L8:
        UserRoomRole r6 = (UserRoomRole) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.is_owner, r6.is_owner) == false) goto L23;
        if (Internal.equals(this.is_manager, r6.is_manager) == false) goto L23;
        if (Internal.equals(this.is_white, r6.is_white) == false) goto L23;
        if (Internal.equals(this.has_authority, r6.has_authority) == false) goto L23;
        if (Internal.equals(this.is_anchor, r6.is_anchor) == false) goto L23;
        if (Internal.equals(this.is_excellent, r6.is_excellent) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_owner;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_manager;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_white;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.has_authority;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_anchor;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.is_excellent;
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
        r0.is_owner = this.is_owner.booleanValue();
        r0.is_manager = this.is_manager.booleanValue();
        r0.is_white = this.is_white.booleanValue();
        r0.has_authority = this.has_authority.booleanValue();
        r0.is_anchor = this.is_anchor.booleanValue();
        r0.is_excellent = this.is_excellent.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
