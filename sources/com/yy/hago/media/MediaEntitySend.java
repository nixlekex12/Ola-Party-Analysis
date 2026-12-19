package com.yy.hago.media;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaEntitySend extends AndroidMessage<MediaEntitySend, Builder> {
    public static final ProtoAdapter<MediaEntitySend> ADAPTER = null;
    public static final Parcelable.Creator<MediaEntitySend> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.yy.hago.media.MediaEntity#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MediaEntity> sendInfo;

    public static final class Builder extends Message.Builder<MediaEntitySend, Builder> {
        public List<MediaEntity> sendInfo;

        public Builder() {
            this.sendInfo = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MediaEntitySend build() {
            return new MediaEntitySend(this.sendInfo, super.buildUnknownFields());
        }

        public Builder sendInfo(List<MediaEntity> r1) {
            Internal.checkElementsNotNull(r1);
            this.sendInfo = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MediaEntitySend> r0 = ProtoAdapter.newMessageAdapter(MediaEntitySend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public MediaEntitySend(List<MediaEntity> r2) {
        this(r2, ByteString.EMPTY);
    }

    public MediaEntitySend(List<MediaEntity> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.sendInfo = Internal.immutableCopyOf("sendInfo", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MediaEntitySend) == true) goto L8;
        return false;
    L8:
        MediaEntitySend r6 = (MediaEntitySend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.sendInfo.equals(r6.sendInfo) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.sendInfo.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sendInfo = Internal.copyOf(this.sendInfo);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
