package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSearchRecommendChannelsReq extends AndroidMessage<GetSearchRecommendChannelsReq, Builder> {
    public static final ProtoAdapter<GetSearchRecommendChannelsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetSearchRecommendChannelsReq> CREATOR = null;
    public static final String DEFAULT_CHANNEL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String channel;

    public static final class Builder extends Message.Builder<GetSearchRecommendChannelsReq, Builder> {
        public String channel;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSearchRecommendChannelsReq build() {
            return new GetSearchRecommendChannelsReq(this.channel, super.buildUnknownFields());
        }

        public Builder channel(String r1) {
            this.channel = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSearchRecommendChannelsReq> r0 = ProtoAdapter.newMessageAdapter(GetSearchRecommendChannelsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetSearchRecommendChannelsReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public GetSearchRecommendChannelsReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.channel = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSearchRecommendChannelsReq) == true) goto L8;
        return false;
    L8:
        GetSearchRecommendChannelsReq r6 = (GetSearchRecommendChannelsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.channel, r6.channel) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.channel;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.channel = this.channel;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
