package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ChangeChannelOwnerReq extends AndroidMessage<ChangeChannelOwnerReq, Builder> {
    public static final ProtoAdapter<ChangeChannelOwnerReq> ADAPTER = null;
    public static final Parcelable.Creator<ChangeChannelOwnerReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_NEW_OWNER = null;
    public static final Long DEFAULT_OLD_OWNER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long new_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long old_owner;

    public static final class Builder extends Message.Builder<ChangeChannelOwnerReq, Builder> {
        public String cid;
        public long new_owner;
        public long old_owner;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChangeChannelOwnerReq build() {
            return new ChangeChannelOwnerReq(this.cid, Long.valueOf(this.old_owner), Long.valueOf(this.new_owner), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder new_owner(Long r3) {
            this.new_owner = r3.longValue();
            return this;
        }

        public Builder old_owner(Long r3) {
            this.old_owner = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ChangeChannelOwnerReq> r0 = ProtoAdapter.newMessageAdapter(ChangeChannelOwnerReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OLD_OWNER = 0L;
        DEFAULT_NEW_OWNER = 0L;
    }

    public ChangeChannelOwnerReq(String r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ChangeChannelOwnerReq(String r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.cid = r2;
        this.old_owner = r3;
        this.new_owner = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChangeChannelOwnerReq) == true) goto L8;
        return false;
    L8:
        ChangeChannelOwnerReq r6 = (ChangeChannelOwnerReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L17;
        if (Internal.equals(this.old_owner, r6.old_owner) == false) goto L17;
        if (Internal.equals(this.new_owner, r6.new_owner) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.old_owner;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.new_owner;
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
        r0.cid = this.cid;
        r0.old_owner = this.old_owner.longValue();
        r0.new_owner = this.new_owner.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
