package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.bbs.srv.game.VideoData;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ShareGameVideoReq extends AndroidMessage<ShareGameVideoReq, Builder> {
    public static final ProtoAdapter<ShareGameVideoReq> ADAPTER = null;
    public static final Parcelable.Creator<ShareGameVideoReq> CREATOR = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.game.VideoData#ADAPTER", tag = 2)
    public final VideoData data;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<ShareGameVideoReq, Builder> {
        public VideoData data;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShareGameVideoReq build() {
            return new ShareGameVideoReq(Long.valueOf(this.uid), this.data, super.buildUnknownFields());
        }

        public Builder data(VideoData r1) {
            this.data = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ShareGameVideoReq> r0 = ProtoAdapter.newMessageAdapter(ShareGameVideoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
    }

    public ShareGameVideoReq(Long r2, VideoData r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ShareGameVideoReq(Long r2, VideoData r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = r2;
        this.data = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShareGameVideoReq) == true) goto L8;
        return false;
    L8:
        ShareGameVideoReq r6 = (ShareGameVideoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L15;
        if (Internal.equals(this.data, r6.data) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        VideoData r6 = this.data;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.data = this.data;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
