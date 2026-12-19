package net.ihago.channel.srv.share;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ShareStatus extends AndroidMessage<ShareStatus, Builder> {
    public static final ProtoAdapter<ShareStatus> ADAPTER = null;
    public static final Parcelable.Creator<ShareStatus> CREATOR = null;
    public static final Long DEFAULT_SHARER_UID = null;
    public static final String DEFAULT_SHARE_ID = "";
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String share_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sharer_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer status;

    public static final class Builder extends Message.Builder<ShareStatus, Builder> {
        public String share_id;
        public long sharer_uid;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShareStatus build() {
            return new ShareStatus(Integer.valueOf(this.status), Long.valueOf(this.sharer_uid), this.share_id, super.buildUnknownFields());
        }

        public Builder share_id(String r1) {
            this.share_id = r1;
            return this;
        }

        public Builder sharer_uid(Long r3) {
            this.sharer_uid = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ShareStatus> r0 = ProtoAdapter.newMessageAdapter(ShareStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STATUS = 0;
        DEFAULT_SHARER_UID = 0L;
    }

    public ShareStatus(Integer r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ShareStatus(Integer r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.status = r2;
        this.sharer_uid = r3;
        this.share_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShareStatus) == true) goto L8;
        return false;
    L8:
        ShareStatus r6 = (ShareStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.status, r6.status) == false) goto L17;
        if (Internal.equals(this.sharer_uid, r6.sharer_uid) == false) goto L17;
        if (Internal.equals(this.share_id, r6.share_id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.status;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sharer_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.share_id;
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
        r0.status = this.status.intValue();
        r0.sharer_uid = this.sharer_uid.longValue();
        r0.share_id = this.share_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
