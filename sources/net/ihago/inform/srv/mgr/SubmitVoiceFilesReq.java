package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SubmitVoiceFilesReq extends AndroidMessage<SubmitVoiceFilesReq, Builder> {
    public static final ProtoAdapter<SubmitVoiceFilesReq> ADAPTER = null;
    public static final Parcelable.Creator<SubmitVoiceFilesReq> CREATOR = null;
    public static final String DEFAULT_SESSION_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.inform.srv.mgr.FileInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FileInfo> files;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String session_id;

    public static final class Builder extends Message.Builder<SubmitVoiceFilesReq, Builder> {
        public List<FileInfo> files;
        public String session_id;

        public Builder() {
            this.files = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SubmitVoiceFilesReq build() {
            return new SubmitVoiceFilesReq(this.session_id, this.files, super.buildUnknownFields());
        }

        public Builder files(List<FileInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.files = r1;
            return this;
        }

        public Builder session_id(String r1) {
            this.session_id = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SubmitVoiceFilesReq> r0 = ProtoAdapter.newMessageAdapter(SubmitVoiceFilesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SubmitVoiceFilesReq(String r2, List<FileInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SubmitVoiceFilesReq(String r2, List<FileInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.session_id = r2;
        this.files = Internal.immutableCopyOf("files", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubmitVoiceFilesReq) == true) goto L8;
        return false;
    L8:
        SubmitVoiceFilesReq r6 = (SubmitVoiceFilesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.session_id, r6.session_id) == false) goto L15;
        if (this.files.equals(r6.files) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.session_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.files.hashCode();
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
        r0.session_id = this.session_id;
        r0.files = Internal.copyOf(this.files);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
