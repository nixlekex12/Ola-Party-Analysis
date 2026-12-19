package ikxd.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FriendType extends AndroidMessage<FriendType, Builder> {
    public static final ProtoAdapter<FriendType> ADAPTER = null;
    public static final Parcelable.Creator<FriendType> CREATOR = null;
    public static final String DEFAULT_ADDR_NICK = "";
    public static final String DEFAULT_FACEBOOK_NICK = "";
    public static final Boolean DEFAULT_IS_ADDRLIST = null;
    public static final Boolean DEFAULT_IS_FACEBOOK = null;
    public static final Boolean DEFAULT_IS_ZALO = null;
    public static final String DEFAULT_ZALO_NICK = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String addr_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String facebook_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_addrlist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_facebook;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_zalo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String zalo_nick;

    public static final class Builder extends Message.Builder<FriendType, Builder> {
        public String addr_nick;
        public String facebook_nick;
        public boolean is_addrlist;
        public boolean is_facebook;
        public boolean is_zalo;
        public String zalo_nick;

        public Builder() {
        }

        public Builder addr_nick(String r1) {
            this.addr_nick = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FriendType build() {
            return new FriendType(Boolean.valueOf(this.is_addrlist), this.addr_nick, Boolean.valueOf(this.is_facebook), this.facebook_nick, Boolean.valueOf(this.is_zalo), this.zalo_nick, super.buildUnknownFields());
        }

        public Builder facebook_nick(String r1) {
            this.facebook_nick = r1;
            return this;
        }

        public Builder is_addrlist(Boolean r1) {
            this.is_addrlist = r1.booleanValue();
            return this;
        }

        public Builder is_facebook(Boolean r1) {
            this.is_facebook = r1.booleanValue();
            return this;
        }

        public Builder is_zalo(Boolean r1) {
            this.is_zalo = r1.booleanValue();
            return this;
        }

        public Builder zalo_nick(String r1) {
            this.zalo_nick = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FriendType> r0 = ProtoAdapter.newMessageAdapter(FriendType.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_ADDRLIST = r1;
        DEFAULT_IS_FACEBOOK = r1;
        DEFAULT_IS_ZALO = r1;
    }

    public FriendType(Boolean r9, String r10, Boolean r11, String r12, Boolean r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public FriendType(Boolean r2, String r3, Boolean r4, String r5, Boolean r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.is_addrlist = r2;
        this.addr_nick = r3;
        this.is_facebook = r4;
        this.facebook_nick = r5;
        this.is_zalo = r6;
        this.zalo_nick = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FriendType) == true) goto L8;
        return false;
    L8:
        FriendType r6 = (FriendType) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.is_addrlist, r6.is_addrlist) == false) goto L23;
        if (Internal.equals(this.addr_nick, r6.addr_nick) == false) goto L23;
        if (Internal.equals(this.is_facebook, r6.is_facebook) == false) goto L23;
        if (Internal.equals(this.facebook_nick, r6.facebook_nick) == false) goto L23;
        if (Internal.equals(this.is_zalo, r6.is_zalo) == false) goto L23;
        if (Internal.equals(this.zalo_nick, r6.zalo_nick) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_addrlist;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.addr_nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_facebook;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.facebook_nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_zalo;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.zalo_nick;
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
        r0.is_addrlist = this.is_addrlist.booleanValue();
        r0.addr_nick = this.addr_nick;
        r0.is_facebook = this.is_facebook.booleanValue();
        r0.facebook_nick = this.facebook_nick;
        r0.is_zalo = this.is_zalo.booleanValue();
        r0.zalo_nick = this.zalo_nick;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
