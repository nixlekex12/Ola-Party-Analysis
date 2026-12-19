package net.ihago.ymicro.api.hmtagmgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportQuestionnaireReq extends AndroidMessage<ReportQuestionnaireReq, Builder> {
    public static final ProtoAdapter<ReportQuestionnaireReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportQuestionnaireReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.hmtagmgr.ReportAnswer#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ReportAnswer> answers;

    public static final class Builder extends Message.Builder<ReportQuestionnaireReq, Builder> {
        public List<ReportAnswer> answers;

        public Builder() {
            this.answers = Internal.newMutableList();
        }

        public Builder answers(List<ReportAnswer> r1) {
            Internal.checkElementsNotNull(r1);
            this.answers = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportQuestionnaireReq build() {
            return new ReportQuestionnaireReq(this.answers, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<ReportQuestionnaireReq> r0 = ProtoAdapter.newMessageAdapter(ReportQuestionnaireReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ReportQuestionnaireReq(List<ReportAnswer> r2) {
        this(r2, ByteString.EMPTY);
    }

    public ReportQuestionnaireReq(List<ReportAnswer> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.answers = Internal.immutableCopyOf("answers", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportQuestionnaireReq) == true) goto L8;
        return false;
    L8:
        ReportQuestionnaireReq r6 = (ReportQuestionnaireReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.answers.equals(r6.answers) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.answers.hashCode();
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
        r0.answers = Internal.copyOf(this.answers);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
