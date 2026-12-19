package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCInfoReq extends AndroidMessage<GetCInfoReq, Builder> {
    public static final ProtoAdapter<GetCInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetCInfoReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_RETURN_BGI_AUDIT_ACTIVE = null;
    public static final Boolean DEFAULT_RETURN_MOD_ROOM_AVATAR = null;
    public static final Boolean DEFAULT_RETURN_MY_ROLE = null;
    public static final Boolean DEFAULT_RETURN_ROLES = null;
    public static final Boolean DEFAULT_RET_TOP_ONLINE = null;
    public static final Boolean DEFAULT_RET_TOP_PARTY_BG = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ret_top_online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean ret_top_party_bg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean return_bgi_audit_active;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean return_mod_room_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean return_my_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean return_roles;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 2)
    public final CInfo selector;

    public static final class Builder extends Message.Builder<GetCInfoReq, Builder> {
        public String cid;
        public boolean ret_top_online;
        public boolean ret_top_party_bg;
        public boolean return_bgi_audit_active;
        public boolean return_mod_room_avatar;
        public boolean return_my_role;
        public boolean return_roles;
        public CInfo selector;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCInfoReq build() {
            return new GetCInfoReq(this.cid, this.selector, Boolean.valueOf(this.ret_top_online), Boolean.valueOf(this.ret_top_party_bg), Boolean.valueOf(this.return_roles), Boolean.valueOf(this.return_my_role), Boolean.valueOf(this.return_bgi_audit_active), Boolean.valueOf(this.return_mod_room_avatar), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder ret_top_online(Boolean r1) {
            this.ret_top_online = r1.booleanValue();
            return this;
        }

        public Builder ret_top_party_bg(Boolean r1) {
            this.ret_top_party_bg = r1.booleanValue();
            return this;
        }

        public Builder return_bgi_audit_active(Boolean r1) {
            this.return_bgi_audit_active = r1.booleanValue();
            return this;
        }

        public Builder return_mod_room_avatar(Boolean r1) {
            this.return_mod_room_avatar = r1.booleanValue();
            return this;
        }

        public Builder return_my_role(Boolean r1) {
            this.return_my_role = r1.booleanValue();
            return this;
        }

        public Builder return_roles(Boolean r1) {
            this.return_roles = r1.booleanValue();
            return this;
        }

        public Builder selector(CInfo r1) {
            this.selector = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetCInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_RET_TOP_ONLINE = r1;
        DEFAULT_RET_TOP_PARTY_BG = r1;
        DEFAULT_RETURN_ROLES = r1;
        DEFAULT_RETURN_MY_ROLE = r1;
        DEFAULT_RETURN_BGI_AUDIT_ACTIVE = r1;
        DEFAULT_RETURN_MOD_ROOM_AVATAR = r1;
    }

    public GetCInfoReq(String r11, CInfo r12, Boolean r13, Boolean r14, Boolean r15, Boolean r16, Boolean r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetCInfoReq(String r2, CInfo r3, Boolean r4, Boolean r5, Boolean r6, Boolean r7, Boolean r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        this.cid = r2;
        this.selector = r3;
        this.ret_top_online = r4;
        this.ret_top_party_bg = r5;
        this.return_roles = r6;
        this.return_my_role = r7;
        this.return_bgi_audit_active = r8;
        this.return_mod_room_avatar = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCInfoReq) == true) goto L8;
        return false;
    L8:
        GetCInfoReq r6 = (GetCInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L27;
        if (Internal.equals(this.selector, r6.selector) == false) goto L27;
        if (Internal.equals(this.ret_top_online, r6.ret_top_online) == false) goto L27;
        if (Internal.equals(this.ret_top_party_bg, r6.ret_top_party_bg) == false) goto L27;
        if (Internal.equals(this.return_roles, r6.return_roles) == false) goto L27;
        if (Internal.equals(this.return_my_role, r6.return_my_role) == false) goto L27;
        if (Internal.equals(this.return_bgi_audit_active, r6.return_bgi_audit_active) == false) goto L27;
        if (Internal.equals(this.return_mod_room_avatar, r6.return_mod_room_avatar) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CInfo r6 = this.selector;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.ret_top_online;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.ret_top_party_bg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.return_roles;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.return_my_role;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.return_bgi_audit_active;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.return_mod_room_avatar;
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
        r0.cid = this.cid;
        r0.selector = this.selector;
        r0.ret_top_online = this.ret_top_online.booleanValue();
        r0.ret_top_party_bg = this.ret_top_party_bg.booleanValue();
        r0.return_roles = this.return_roles.booleanValue();
        r0.return_my_role = this.return_my_role.booleanValue();
        r0.return_bgi_audit_active = this.return_bgi_audit_active.booleanValue();
        r0.return_mod_room_avatar = this.return_mod_room_avatar.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
