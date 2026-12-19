package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AddVideoTranscodeJobReq extends AndroidMessage<AddVideoTranscodeJobReq, Builder> {
    public static final ProtoAdapter<AddVideoTranscodeJobReq> ADAPTER = null;
    public static final Parcelable.Creator<AddVideoTranscodeJobReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> ids;

    public static final class Builder extends Message.Builder<AddVideoTranscodeJobReq, Builder> {
        public List<String> ids;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddVideoTranscodeJobReq build() {
            return new AddVideoTranscodeJobReq(this.ids, super.buildUnknownFields());
        }

        public Builder ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddVideoTranscodeJobReq> r0 = ProtoAdapter.newMessageAdapter(AddVideoTranscodeJobReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AddVideoTranscodeJobReq(List<String> r2) {
        this(r2, ByteString.EMPTY);
    }

    public AddVideoTranscodeJobReq(List<String> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.ids = Internal.immutableCopyOf("ids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddVideoTranscodeJobReq) == true) goto L8;
        return false;
    L8:
        AddVideoTranscodeJobReq r6 = (AddVideoTranscodeJobReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.ids.equals(r6.ids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.ids.hashCode();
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
        r0.ids = Internal.copyOf(this.ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
