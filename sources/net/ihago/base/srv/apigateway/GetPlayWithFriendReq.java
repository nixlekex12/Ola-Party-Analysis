package net.ihago.base.srv.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPlayWithFriendReq extends AndroidMessage<GetPlayWithFriendReq, Builder> {
    public static final ProtoAdapter<GetPlayWithFriendReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPlayWithFriendReq> CREATOR = null;
    public static final Boolean DEFAULT_HAVE_CONTACT_PERMISSION = null;
    public static final Boolean DEFAULT_HAVE_FACEBOOK_PERMISSION = null;
    public static final Boolean DEFAULT_HAVE_ZALO_PERMISSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean have_contact_permission;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean have_facebook_permission;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean have_zalo_permission;

    public static final class Builder extends Message.Builder<GetPlayWithFriendReq, Builder> {
        public boolean have_contact_permission;
        public boolean have_facebook_permission;
        public boolean have_zalo_permission;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPlayWithFriendReq build() {
            return new GetPlayWithFriendReq(Boolean.valueOf(this.have_contact_permission), Boolean.valueOf(this.have_facebook_permission), Boolean.valueOf(this.have_zalo_permission), super.buildUnknownFields());
        }

        public Builder have_contact_permission(Boolean r1) {
            this.have_contact_permission = r1.booleanValue();
            return this;
        }

        public Builder have_facebook_permission(Boolean r1) {
            this.have_facebook_permission = r1.booleanValue();
            return this;
        }

        public Builder have_zalo_permission(Boolean r1) {
            this.have_zalo_permission = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPlayWithFriendReq> r0 = ProtoAdapter.newMessageAdapter(GetPlayWithFriendReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HAVE_CONTACT_PERMISSION = r1;
        DEFAULT_HAVE_FACEBOOK_PERMISSION = r1;
        DEFAULT_HAVE_ZALO_PERMISSION = r1;
    }

    public GetPlayWithFriendReq(Boolean r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPlayWithFriendReq(Boolean r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.have_contact_permission = r2;
        this.have_facebook_permission = r3;
        this.have_zalo_permission = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPlayWithFriendReq) == true) goto L8;
        return false;
    L8:
        GetPlayWithFriendReq r6 = (GetPlayWithFriendReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.have_contact_permission, r6.have_contact_permission) == false) goto L17;
        if (Internal.equals(this.have_facebook_permission, r6.have_facebook_permission) == false) goto L17;
        if (Internal.equals(this.have_zalo_permission, r6.have_zalo_permission) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.have_contact_permission;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.have_facebook_permission;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.have_zalo_permission;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.have_contact_permission = this.have_contact_permission.booleanValue();
        r0.have_facebook_permission = this.have_facebook_permission.booleanValue();
        r0.have_zalo_permission = this.have_zalo_permission.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
