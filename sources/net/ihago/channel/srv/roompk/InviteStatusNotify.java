package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class InviteStatusNotify extends AndroidMessage<InviteStatusNotify, Builder> {
    public static final ProtoAdapter<InviteStatusNotify> ADAPTER = null;
    public static final Parcelable.Creator<InviteStatusNotify> CREATOR = null;
    public static final Long DEFAULT_INVITER = null;
    public static final String DEFAULT_INVITER_CID = "";
    public static final Long DEFAULT_INVITE_LEFT_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long invite_left_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long inviter;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String inviter_cid;

    public static final class Builder extends Message.Builder<InviteStatusNotify, Builder> {
        public long invite_left_seconds;
        public long inviter;
        public String inviter_cid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public InviteStatusNotify build() {
            return new InviteStatusNotify(Long.valueOf(this.inviter), this.inviter_cid, Long.valueOf(this.invite_left_seconds), super.buildUnknownFields());
        }

        public Builder invite_left_seconds(Long r3) {
            this.invite_left_seconds = r3.longValue();
            return this;
        }

        public Builder inviter(Long r3) {
            this.inviter = r3.longValue();
            return this;
        }

        public Builder inviter_cid(String r1) {
            this.inviter_cid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<InviteStatusNotify> r0 = ProtoAdapter.newMessageAdapter(InviteStatusNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_INVITER = 0L;
        DEFAULT_INVITE_LEFT_SECONDS = 0L;
    }

    public InviteStatusNotify(Long r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public InviteStatusNotify(Long r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.inviter = r2;
        this.inviter_cid = r3;
        this.invite_left_seconds = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof InviteStatusNotify) == true) goto L8;
        return false;
    L8:
        InviteStatusNotify r6 = (InviteStatusNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.inviter, r6.inviter) == false) goto L17;
        if (Internal.equals(this.inviter_cid, r6.inviter_cid) == false) goto L17;
        if (Internal.equals(this.invite_left_seconds, r6.invite_left_seconds) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.inviter;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.inviter_cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.invite_left_seconds;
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
        r0.inviter = this.inviter.longValue();
        r0.inviter_cid = this.inviter_cid;
        r0.invite_left_seconds = this.invite_left_seconds.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
