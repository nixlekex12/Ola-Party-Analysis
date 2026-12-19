package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelInvitation extends AndroidMessage<ChannelInvitation, Builder> {
    public static final ProtoAdapter<ChannelInvitation> ADAPTER = null;
    public static final Parcelable.Creator<ChannelInvitation> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_MEMBERS_COUNT = null;
    public static final Long DEFAULT_MEMBERS_LIMIT = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_OWNER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 6)
    public final Long members_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 5)
    public final Long members_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long owner;

    public static final class Builder extends Message.Builder<ChannelInvitation, Builder> {
        public String avatar;
        public String cid;
        public long members_count;
        public long members_limit;
        public String name;
        public long owner;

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
        public ChannelInvitation build() {
            return new ChannelInvitation(this.cid, this.name, this.avatar, Long.valueOf(this.owner), Long.valueOf(this.members_limit), Long.valueOf(this.members_count), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder members_count(Long r3) {
            this.members_count = r3.longValue();
            return this;
        }

        public Builder members_limit(Long r3) {
            this.members_limit = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelInvitation> r0 = ProtoAdapter.newMessageAdapter(ChannelInvitation.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_MEMBERS_LIMIT = 0L;
        DEFAULT_MEMBERS_COUNT = 0L;
    }

    public ChannelInvitation(String r9, String r10, String r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ChannelInvitation(String r2, String r3, String r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.cid = r2;
        this.name = r3;
        this.avatar = r4;
        this.owner = r5;
        this.members_limit = r6;
        this.members_count = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelInvitation) == true) goto L8;
        return false;
    L8:
        ChannelInvitation r6 = (ChannelInvitation) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L23;
        if (Internal.equals(this.owner, r6.owner) == false) goto L23;
        if (Internal.equals(this.members_limit, r6.members_limit) == false) goto L23;
        if (Internal.equals(this.members_count, r6.members_count) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.owner;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.members_limit;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.members_count;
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
        r0.cid = this.cid;
        r0.name = this.name;
        r0.avatar = this.avatar;
        r0.owner = this.owner.longValue();
        r0.members_limit = this.members_limit.longValue();
        r0.members_count = this.members_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
