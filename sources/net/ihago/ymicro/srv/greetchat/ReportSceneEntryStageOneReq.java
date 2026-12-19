package net.ihago.ymicro.srv.greetchat;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportSceneEntryStageOneReq extends AndroidMessage<ReportSceneEntryStageOneReq, Builder> {
    public static final ProtoAdapter<ReportSceneEntryStageOneReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportSceneEntryStageOneReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    public static final class Builder extends Message.Builder<ReportSceneEntryStageOneReq, Builder> {
        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportSceneEntryStageOneReq build() {
            return new ReportSceneEntryStageOneReq(super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ReportSceneEntryStageOneReq> r0 = ProtoAdapter.newMessageAdapter(ReportSceneEntryStageOneReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ReportSceneEntryStageOneReq() {
        this(ByteString.EMPTY);
    }

    public ReportSceneEntryStageOneReq(ByteString r2) {
        super(ADAPTER, r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof ReportSceneEntryStageOneReq) == true) goto L10;
        return false;
    L10:
        return unknownFields().equals(((ReportSceneEntryStageOneReq) r2).unknownFields());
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
