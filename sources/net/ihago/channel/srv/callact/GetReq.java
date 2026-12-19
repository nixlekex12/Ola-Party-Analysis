package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetReq extends AndroidMessage<GetReq, Builder> {
    public static final ProtoAdapter<GetReq> ADAPTER = null;
    public static final Parcelable.Creator<GetReq> CREATOR = null;
    public static final String DEFAULT_ACT_ID = "";
    public static final Boolean DEFAULT_RET_CHANNEL_ROLE = null;
    public static final Boolean DEFAULT_RET_CINFO = null;
    public static final Boolean DEFAULT_RET_THEME_NAME = null;
    public static final Boolean DEFAULT_RET_UID_BOOKED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String act_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean ret_channel_role;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean ret_cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean ret_theme_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean ret_uid_booked;

    public static final class Builder extends Message.Builder<GetReq, Builder> {
        public String act_id;
        public boolean ret_channel_role;
        public boolean ret_cinfo;
        public boolean ret_theme_name;
        public boolean ret_uid_booked;

        public Builder() {
        }

        public Builder act_id(String r1) {
            this.act_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetReq build() {
            return new GetReq(this.act_id, Boolean.valueOf(this.ret_uid_booked), Boolean.valueOf(this.ret_channel_role), Boolean.valueOf(this.ret_cinfo), Boolean.valueOf(this.ret_theme_name), super.buildUnknownFields());
        }

        public Builder ret_channel_role(Boolean r1) {
            this.ret_channel_role = r1.booleanValue();
            return this;
        }

        public Builder ret_cinfo(Boolean r1) {
            this.ret_cinfo = r1.booleanValue();
            return this;
        }

        public Builder ret_theme_name(Boolean r1) {
            this.ret_theme_name = r1.booleanValue();
            return this;
        }

        public Builder ret_uid_booked(Boolean r1) {
            this.ret_uid_booked = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetReq> r0 = ProtoAdapter.newMessageAdapter(GetReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_RET_UID_BOOKED = r1;
        DEFAULT_RET_CHANNEL_ROLE = r1;
        DEFAULT_RET_CINFO = r1;
        DEFAULT_RET_THEME_NAME = r1;
    }

    public GetReq(String r8, Boolean r9, Boolean r10, Boolean r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetReq(String r2, Boolean r3, Boolean r4, Boolean r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.act_id = r2;
        this.ret_uid_booked = r3;
        this.ret_channel_role = r4;
        this.ret_cinfo = r5;
        this.ret_theme_name = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetReq) == true) goto L8;
        return false;
    L8:
        GetReq r6 = (GetReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.act_id, r6.act_id) == false) goto L21;
        if (Internal.equals(this.ret_uid_booked, r6.ret_uid_booked) == false) goto L21;
        if (Internal.equals(this.ret_channel_role, r6.ret_channel_role) == false) goto L21;
        if (Internal.equals(this.ret_cinfo, r6.ret_cinfo) == false) goto L21;
        if (Internal.equals(this.ret_theme_name, r6.ret_theme_name) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.act_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.ret_uid_booked;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.ret_channel_role;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.ret_cinfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.ret_theme_name;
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
        r0.act_id = this.act_id;
        r0.ret_uid_booked = this.ret_uid_booked.booleanValue();
        r0.ret_channel_role = this.ret_channel_role.booleanValue();
        r0.ret_cinfo = this.ret_cinfo.booleanValue();
        r0.ret_theme_name = this.ret_theme_name.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
