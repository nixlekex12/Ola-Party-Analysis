package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetOtherMediaStatusRes extends AndroidMessage<GetOtherMediaStatusRes, Builder> {
    public static final ProtoAdapter<GetOtherMediaStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetOtherMediaStatusRes> CREATOR = null;
    public static final MediaStatus DEFAULT_MEDIA_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _media_status_value;

    @WireField(adapter = "net.ihago.show.api.pk.MediaStatus#ADAPTER", tag = 5)
    public final MediaStatus media_status;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetOtherMediaStatusRes, Builder> {
        private int _media_status_value;
        public MediaStatus media_status;
        public Result result;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._media_status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetOtherMediaStatusRes build() {
            return new GetOtherMediaStatusRes(this.result, this.media_status, this._media_status_value, super.buildUnknownFields());
        }

        public Builder media_status(MediaStatus r2) {
            this.media_status = r2;
            if (r2 == MediaStatus.UNRECOGNIZED) goto L5;
            this._media_status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetOtherMediaStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetOtherMediaStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MEDIA_STATUS = MediaStatus.MS_All;
    }

    public GetOtherMediaStatusRes(Result r2, MediaStatus r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetOtherMediaStatusRes(Result r2, MediaStatus r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        DEFAULT_MEDIA_STATUS.getValue();
        this.result = r2;
        this.media_status = r3;
        this._media_status_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetOtherMediaStatusRes) == true) goto L8;
        return false;
    L8:
        GetOtherMediaStatusRes r6 = (GetOtherMediaStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.media_status, r6.media_status) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._media_status_value), Integer.valueOf(r6._media_status_value)) == false) goto L17;
        return true;
    }

    public final int getMedia_statusValue() {
        return this._media_status_value;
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
        MediaStatus r6 = this.media_status;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this._media_status_value;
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
        r0.media_status = this.media_status;
        Builder.access$002(r0, this._media_status_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
