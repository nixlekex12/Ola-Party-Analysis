package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FollowTagReq extends AndroidMessage<FollowTagReq, Builder> {
    public static final ProtoAdapter<FollowTagReq> ADAPTER = null;
    public static final Parcelable.Creator<FollowTagReq> CREATOR = null;
    public static final String DEFAULT_TID = "";
    public static final Boolean DEFAULT_UNFOLLOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String tid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean unfollow;

    public static final class Builder extends Message.Builder<FollowTagReq, Builder> {
        public String tid;
        public boolean unfollow;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FollowTagReq build() {
            return new FollowTagReq(this.tid, Boolean.valueOf(this.unfollow), super.buildUnknownFields());
        }

        public Builder tid(String r1) {
            this.tid = r1;
            return this;
        }

        public Builder unfollow(Boolean r1) {
            this.unfollow = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FollowTagReq> r0 = ProtoAdapter.newMessageAdapter(FollowTagReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UNFOLLOW = Boolean.FALSE;
    }

    public FollowTagReq(String r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FollowTagReq(String r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tid = r2;
        this.unfollow = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FollowTagReq) == true) goto L8;
        return false;
    L8:
        FollowTagReq r6 = (FollowTagReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tid, r6.tid) == false) goto L15;
        if (Internal.equals(this.unfollow, r6.unfollow) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.tid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.unfollow;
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
        r0.tid = this.tid;
        r0.unfollow = this.unfollow.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
