package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CheckHomePageTabVisibleReq extends AndroidMessage<CheckHomePageTabVisibleReq, Builder> {
    public static final ProtoAdapter<CheckHomePageTabVisibleReq> ADAPTER = null;
    public static final Parcelable.Creator<CheckHomePageTabVisibleReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<CheckHomePageTabVisibleReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CheckHomePageTabVisibleReq build() {
            return new CheckHomePageTabVisibleReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<CheckHomePageTabVisibleReq> r0 = ProtoAdapter.newMessageAdapter(CheckHomePageTabVisibleReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CheckHomePageTabVisibleReq() {
        this(ByteString.EMPTY);
    }

    public CheckHomePageTabVisibleReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof CheckHomePageTabVisibleReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((CheckHomePageTabVisibleReq) r2).unknownFields());
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
