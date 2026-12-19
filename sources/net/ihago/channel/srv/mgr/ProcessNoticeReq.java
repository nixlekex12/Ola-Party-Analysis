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
public final class ProcessNoticeReq extends AndroidMessage<ProcessNoticeReq, Builder> {
    public static final ProtoAdapter<ProcessNoticeReq> ADAPTER = null;
    public static final Parcelable.Creator<ProcessNoticeReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> seqids;

    public static final class Builder extends Message.Builder<ProcessNoticeReq, Builder> {
        public List<Long> seqids;

        public Builder() {
            this.seqids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ProcessNoticeReq build() {
            return new ProcessNoticeReq(this.seqids, super.buildUnknownFields());
        }

        public Builder seqids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.seqids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ProcessNoticeReq> r0 = ProtoAdapter.newMessageAdapter(ProcessNoticeReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ProcessNoticeReq(List<Long> r2) {
        this(r2, ByteString.EMPTY);
    }

    public ProcessNoticeReq(List<Long> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.seqids = Internal.immutableCopyOf("seqids", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ProcessNoticeReq) == true) goto L8;
        return false;
    L8:
        ProcessNoticeReq r6 = (ProcessNoticeReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.seqids.equals(r6.seqids) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.seqids.hashCode();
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
        r0.seqids = Internal.copyOf(this.seqids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
