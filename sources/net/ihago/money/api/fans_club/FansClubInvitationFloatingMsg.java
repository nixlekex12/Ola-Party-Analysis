package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FansClubInvitationFloatingMsg extends AndroidMessage<FansClubInvitationFloatingMsg, Builder> {
    public static final ProtoAdapter<FansClubInvitationFloatingMsg> ADAPTER = null;
    public static final Parcelable.Creator<FansClubInvitationFloatingMsg> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Boolean DEFAULT_IS_BUBBLE = null;
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_bubble;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    public static final class Builder extends Message.Builder<FansClubInvitationFloatingMsg, Builder> {
        public long anchor_uid;
        public String avatar;
        public boolean is_bubble;
        public String name;

        public Builder() {
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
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
        public FansClubInvitationFloatingMsg build() {
            return new FansClubInvitationFloatingMsg(Long.valueOf(this.anchor_uid), this.avatar, this.name, Boolean.valueOf(this.is_bubble), super.buildUnknownFields());
        }

        public Builder is_bubble(Boolean r1) {
            this.is_bubble = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FansClubInvitationFloatingMsg> r0 = ProtoAdapter.newMessageAdapter(FansClubInvitationFloatingMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_IS_BUBBLE = Boolean.FALSE;
    }

    public FansClubInvitationFloatingMsg(Long r7, String r8, String r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public FansClubInvitationFloatingMsg(Long r2, String r3, String r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.anchor_uid = r2;
        this.avatar = r3;
        this.name = r4;
        this.is_bubble = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FansClubInvitationFloatingMsg) == true) goto L8;
        return false;
    L8:
        FansClubInvitationFloatingMsg r6 = (FansClubInvitationFloatingMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L19;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L19;
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.is_bubble, r6.is_bubble) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.anchor_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_bubble;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.avatar = this.avatar;
        r0.name = this.name;
        r0.is_bubble = this.is_bubble.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
