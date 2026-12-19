package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyRejectJoinMic extends AndroidMessage<NotifyRejectJoinMic, Builder> {
    public static final ProtoAdapter<NotifyRejectJoinMic> ADAPTER = null;
    public static final Parcelable.Creator<NotifyRejectJoinMic> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final String DEFAULT_INVITE_ID = "";
    public static final Long DEFAULT_JOIN_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String invite_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long join_uid;

    public static final class Builder extends Message.Builder<NotifyRejectJoinMic, Builder> {
        public long anchor_uid;
        public String invite_id;
        public long join_uid;

        public Builder() {
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyRejectJoinMic build() {
            return new NotifyRejectJoinMic(this.invite_id, Long.valueOf(this.join_uid), Long.valueOf(this.anchor_uid), super.buildUnknownFields());
        }

        public Builder invite_id(String r1) {
            this.invite_id = r1;
            return this;
        }

        public Builder join_uid(Long r3) {
            this.join_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyRejectJoinMic> r0 = ProtoAdapter.newMessageAdapter(NotifyRejectJoinMic.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_JOIN_UID = 0L;
        DEFAULT_ANCHOR_UID = 0L;
    }

    public NotifyRejectJoinMic(String r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public NotifyRejectJoinMic(String r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.invite_id = r2;
        this.join_uid = r3;
        this.anchor_uid = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyRejectJoinMic) == true) goto L8;
        return false;
    L8:
        NotifyRejectJoinMic r6 = (NotifyRejectJoinMic) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.invite_id, r6.invite_id) == false) goto L17;
        if (Internal.equals(this.join_uid, r6.join_uid) == false) goto L17;
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.invite_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.join_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.anchor_uid;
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
        r0.invite_id = this.invite_id;
        r0.join_uid = this.join_uid.longValue();
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
