package net.ihago.base.srv.questionnaire;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class SubmitReq extends AndroidMessage<SubmitReq, Builder> {
    public static final ProtoAdapter<SubmitReq> ADAPTER = null;
    public static final Parcelable.Creator<SubmitReq> CREATOR = null;
    public static final String DEFAULT_ID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "net.ihago.base.srv.questionnaire.QA#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<QA> list;

    public static final class Builder extends Message.Builder<SubmitReq, Builder> {
        public String id;
        public List<QA> list;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SubmitReq build() {
            return new SubmitReq(this.id, this.list, super.buildUnknownFields());
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder list(List<QA> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SubmitReq> r0 = ProtoAdapter.newMessageAdapter(SubmitReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SubmitReq(String r2, List<QA> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SubmitReq(String r2, List<QA> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r2;
        this.list = Internal.immutableCopyOf("list", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SubmitReq) == true) goto L8;
        return false;
    L8:
        SubmitReq r6 = (SubmitReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L15;
        if (this.list.equals(r6.list) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.list.hashCode();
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
        r0.id = this.id;
        r0.list = Internal.copyOf(this.list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
