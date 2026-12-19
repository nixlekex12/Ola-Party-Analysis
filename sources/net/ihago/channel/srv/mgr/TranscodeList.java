package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TranscodeList extends AndroidMessage<TranscodeList, Builder> {
    public static final ProtoAdapter<TranscodeList> ADAPTER = null;
    public static final Parcelable.Creator<TranscodeList> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.TranscodeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<TranscodeInfo> transcode_info;

    public static final class Builder extends Message.Builder<TranscodeList, Builder> {
        public List<TranscodeInfo> transcode_info;

        public Builder() {
            this.transcode_info = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TranscodeList build() {
            return new TranscodeList(this.transcode_info, super.buildUnknownFields());
        }

        public Builder transcode_info(List<TranscodeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.transcode_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TranscodeList> r0 = ProtoAdapter.newMessageAdapter(TranscodeList.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public TranscodeList(List<TranscodeInfo> r2) {
        this(r2, ByteString.EMPTY);
    }

    public TranscodeList(List<TranscodeInfo> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.transcode_info = Internal.immutableCopyOf("transcode_info", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TranscodeList) == true) goto L8;
        return false;
    L8:
        TranscodeList r6 = (TranscodeList) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.transcode_info.equals(r6.transcode_info) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.transcode_info.hashCode();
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
        r0.transcode_info = Internal.copyOf(this.transcode_info);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
