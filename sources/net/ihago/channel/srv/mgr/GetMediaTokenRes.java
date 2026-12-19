package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.MediaToken;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMediaTokenRes extends AndroidMessage<GetMediaTokenRes, Builder> {
    public static final ProtoAdapter<GetMediaTokenRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMediaTokenRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.MediaToken#ADAPTER", tag = 10)
    public final MediaToken media_token;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMediaTokenRes, Builder> {
        public MediaToken media_token;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMediaTokenRes build() {
            return new GetMediaTokenRes(this.result, this.media_token, super.buildUnknownFields());
        }

        public Builder media_token(MediaToken r1) {
            this.media_token = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMediaTokenRes> r0 = ProtoAdapter.newMessageAdapter(GetMediaTokenRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMediaTokenRes(Result r2, MediaToken r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMediaTokenRes(Result r2, MediaToken r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.media_token = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMediaTokenRes) == true) goto L8;
        return false;
    L8:
        GetMediaTokenRes r6 = (GetMediaTokenRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.media_token, r6.media_token) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        MediaToken r6 = this.media_token;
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
        r0.result = this.result;
        r0.media_token = this.media_token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
