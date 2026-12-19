package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetOtherSideMediaStatusReq extends AndroidMessage<SetOtherSideMediaStatusReq, Builder> {
    public static final ProtoAdapter<SetOtherSideMediaStatusReq> ADAPTER = null;
    public static final Parcelable.Creator<SetOtherSideMediaStatusReq> CREATOR = null;
    public static final MediaStatus DEFAULT_MEDIA_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _media_status_value;

    @WireField(adapter = "net.ihago.show.api.pk.MediaStatus#ADAPTER", tag = 1)
    public final MediaStatus media_status;

    public static final class Builder extends Message.Builder<SetOtherSideMediaStatusReq, Builder> {
        private int _media_status_value;
        public MediaStatus media_status;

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
        public SetOtherSideMediaStatusReq build() {
            return new SetOtherSideMediaStatusReq(this.media_status, this._media_status_value, super.buildUnknownFields());
        }

        public Builder media_status(MediaStatus r2) {
            this.media_status = r2;
            if (r2 == MediaStatus.UNRECOGNIZED) goto L5;
            this._media_status_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<SetOtherSideMediaStatusReq> r0 = ProtoAdapter.newMessageAdapter(SetOtherSideMediaStatusReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MEDIA_STATUS = MediaStatus.MS_All;
    }

    public SetOtherSideMediaStatusReq(MediaStatus r2, int r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SetOtherSideMediaStatusReq(MediaStatus r2, int r3, ByteString r4) {
        super(ADAPTER, r4);
        DEFAULT_MEDIA_STATUS.getValue();
        this.media_status = r2;
        this._media_status_value = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetOtherSideMediaStatusReq) == true) goto L8;
        return false;
    L8:
        SetOtherSideMediaStatusReq r6 = (SetOtherSideMediaStatusReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.media_status, r6.media_status) == false) goto L15;
        if (Internal.equals(Integer.valueOf(this._media_status_value), Integer.valueOf(r6._media_status_value)) == false) goto L15;
        return true;
    }

    public final int getMedia_statusValue() {
        return this._media_status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        MediaStatus r2 = this.media_status;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this._media_status_value;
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
        r0.media_status = this.media_status;
        Builder.access$002(r0, this._media_status_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
