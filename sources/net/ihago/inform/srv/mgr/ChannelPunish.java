package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChannelPunish extends AndroidMessage<ChannelPunish, Builder> {
    public static final ProtoAdapter<ChannelPunish> ADAPTER = null;
    public static final Parcelable.Creator<ChannelPunish> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_ISAVATARCOVER = null;
    public static final String DEFAULT_MSG_ID = "";
    public static final Long DEFAULT_OWNER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean isAvatarCover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String msg_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long owner;

    public static final class Builder extends Message.Builder<ChannelPunish, Builder> {
        public String cid;
        public boolean isAvatarCover;
        public String msg_id;
        public long owner;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelPunish build() {
            return new ChannelPunish(this.cid, Long.valueOf(this.owner), this.msg_id, Boolean.valueOf(this.isAvatarCover), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder isAvatarCover(Boolean r1) {
            this.isAvatarCover = r1.booleanValue();
            return this;
        }

        public Builder msg_id(String r1) {
            this.msg_id = r1;
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelPunish> r0 = ProtoAdapter.newMessageAdapter(ChannelPunish.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_ISAVATARCOVER = Boolean.FALSE;
    }

    public ChannelPunish(String r7, Long r8, String r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ChannelPunish(String r2, Long r3, String r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.cid = r2;
        this.owner = r3;
        this.msg_id = r4;
        this.isAvatarCover = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelPunish) == true) goto L8;
        return false;
    L8:
        ChannelPunish r6 = (ChannelPunish) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L19;
        if (Internal.equals(this.owner, r6.owner) == false) goto L19;
        if (Internal.equals(this.msg_id, r6.msg_id) == false) goto L19;
        if (Internal.equals(this.isAvatarCover, r6.isAvatarCover) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.isAvatarCover;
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
        r0.cid = this.cid;
        r0.owner = this.owner.longValue();
        r0.msg_id = this.msg_id;
        r0.isAvatarCover = this.isAvatarCover.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
