package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCInfoRes extends AndroidMessage<GetCInfoRes, Builder> {
    public static final ProtoAdapter<GetCInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_BGI_AUDIT_ACTIVE = null;
    public static final Boolean DEFAULT_IS_MOD_ROOM_AVATAR = null;
    public static final Integer DEFAULT_MASTER_LIMIT = null;
    public static final Integer DEFAULT_MY_ROLE = null;
    public static final Integer DEFAULT_ROLE_COUNT = null;
    public static final Integer DEFAULT_ROLE_LIMIT = null;
    public static final Integer DEFAULT_TOP_ONLINE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean is_bgi_audit_active;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Boolean is_mod_room_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 18)
    public final Integer master_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer my_role;

    @WireField(adapter = "net.ihago.channel.srv.mgr.Background#ADAPTER", tag = 12)
    public final Background party_background;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer role_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer role_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer top_online;

    public static final class Builder extends Message.Builder<GetCInfoRes, Builder> {
        public CInfo cinfo;
        public boolean is_bgi_audit_active;
        public boolean is_mod_room_avatar;
        public int master_limit;
        public int my_role;
        public Background party_background;
        public Result result;
        public int role_count;
        public int role_limit;
        public int top_online;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCInfoRes build() {
            return new GetCInfoRes(this.result, this.cinfo, Integer.valueOf(this.top_online), this.party_background, Integer.valueOf(this.role_count), Integer.valueOf(this.role_limit), Integer.valueOf(this.my_role), Boolean.valueOf(this.is_bgi_audit_active), Integer.valueOf(this.master_limit), Boolean.valueOf(this.is_mod_room_avatar), super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder is_bgi_audit_active(Boolean r1) {
            this.is_bgi_audit_active = r1.booleanValue();
            return this;
        }

        public Builder is_mod_room_avatar(Boolean r1) {
            this.is_mod_room_avatar = r1.booleanValue();
            return this;
        }

        public Builder master_limit(Integer r1) {
            this.master_limit = r1.intValue();
            return this;
        }

        public Builder my_role(Integer r1) {
            this.my_role = r1.intValue();
            return this;
        }

        public Builder party_background(Background r1) {
            this.party_background = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder role_count(Integer r1) {
            this.role_count = r1.intValue();
            return this;
        }

        public Builder role_limit(Integer r1) {
            this.role_limit = r1.intValue();
            return this;
        }

        public Builder top_online(Integer r1) {
            this.top_online = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetCInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetCInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOP_ONLINE = 0;
        DEFAULT_ROLE_COUNT = 0;
        DEFAULT_ROLE_LIMIT = 0;
        DEFAULT_MY_ROLE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_BGI_AUDIT_ACTIVE = r1;
        DEFAULT_MASTER_LIMIT = 0;
        DEFAULT_IS_MOD_ROOM_AVATAR = r1;
    }

    public GetCInfoRes(Result r13, CInfo r14, Integer r15, Background r16, Integer r17, Integer r18, Integer r19, Boolean r20, Integer r21, Boolean r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public GetCInfoRes(Result r2, CInfo r3, Integer r4, Background r5, Integer r6, Integer r7, Integer r8, Boolean r9, Integer r10, Boolean r11, ByteString r12) {
        super(ADAPTER, r12);
        this.result = r2;
        this.cinfo = r3;
        this.top_online = r4;
        this.party_background = r5;
        this.role_count = r6;
        this.role_limit = r7;
        this.my_role = r8;
        this.is_bgi_audit_active = r9;
        this.master_limit = r10;
        this.is_mod_room_avatar = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCInfoRes) == true) goto L8;
        return false;
    L8:
        GetCInfoRes r6 = (GetCInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L31;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L31;
        if (Internal.equals(this.top_online, r6.top_online) == false) goto L31;
        if (Internal.equals(this.party_background, r6.party_background) == false) goto L31;
        if (Internal.equals(this.role_count, r6.role_count) == false) goto L31;
        if (Internal.equals(this.role_limit, r6.role_limit) == false) goto L31;
        if (Internal.equals(this.my_role, r6.my_role) == false) goto L31;
        if (Internal.equals(this.is_bgi_audit_active, r6.is_bgi_audit_active) == false) goto L31;
        if (Internal.equals(this.master_limit, r6.master_limit) == false) goto L31;
        if (Internal.equals(this.is_mod_room_avatar, r6.is_mod_room_avatar) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CInfo r6 = this.cinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.top_online;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Background r12 = this.party_background;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.role_count;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.role_limit;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.my_role;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_bgi_audit_active;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.master_limit;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.is_mod_room_avatar;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.cinfo = this.cinfo;
        r0.top_online = this.top_online.intValue();
        r0.party_background = this.party_background;
        r0.role_count = this.role_count.intValue();
        r0.role_limit = this.role_limit.intValue();
        r0.my_role = this.my_role.intValue();
        r0.is_bgi_audit_active = this.is_bgi_audit_active.booleanValue();
        r0.master_limit = this.master_limit.intValue();
        r0.is_mod_room_avatar = this.is_mod_room_avatar.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
