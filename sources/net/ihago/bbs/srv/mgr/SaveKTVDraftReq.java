package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SaveKTVDraftReq extends AndroidMessage<SaveKTVDraftReq, Builder> {
    public static final ProtoAdapter<SaveKTVDraftReq> ADAPTER = null;
    public static final Parcelable.Creator<SaveKTVDraftReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.bbs.srv.mgr.KTVDraft#ADAPTER", tag = 1)
    public final KTVDraft draft;

    public static final class Builder extends Message.Builder<SaveKTVDraftReq, Builder> {
        public KTVDraft draft;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SaveKTVDraftReq build() {
            return new SaveKTVDraftReq(this.draft, super.buildUnknownFields());
        }

        public Builder draft(KTVDraft r1) {
            this.draft = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SaveKTVDraftReq> r0 = ProtoAdapter.newMessageAdapter(SaveKTVDraftReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SaveKTVDraftReq(KTVDraft r2) {
        this(r2, ByteString.EMPTY);
    }

    public SaveKTVDraftReq(KTVDraft r2, ByteString r3) {
        super(ADAPTER, r3);
        this.draft = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SaveKTVDraftReq) == true) goto L8;
        return false;
    L8:
        SaveKTVDraftReq r6 = (SaveKTVDraftReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.draft, r6.draft) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        KTVDraft r2 = this.draft;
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
        r0.draft = this.draft;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
