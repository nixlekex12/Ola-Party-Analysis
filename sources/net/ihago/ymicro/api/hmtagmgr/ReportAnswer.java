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
public final class ReportAnswer extends AndroidMessage<ReportAnswer, Builder> {
    public static final ProtoAdapter<ReportAnswer> ADAPTER = null;
    public static final Parcelable.Creator<ReportAnswer> CREATOR = null;
    public static final Integer DEFAULT_QUESTION_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> answer_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer question_id;

    public static final class Builder extends Message.Builder<ReportAnswer, Builder> {
        public List<String> answer_ids;
        public int question_id;

        public Builder() {
            this.answer_ids = Internal.newMutableList();
        }

        public Builder answer_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.answer_ids = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportAnswer build() {
            return new ReportAnswer(Integer.valueOf(this.question_id), this.answer_ids, super.buildUnknownFields());
        }

        public Builder question_id(Integer r1) {
            this.question_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ReportAnswer> r0 = ProtoAdapter.newMessageAdapter(ReportAnswer.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_QUESTION_ID = 0;
    }

    public ReportAnswer(Integer r2, List<String> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ReportAnswer(Integer r2, List<String> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.question_id = r2;
        this.answer_ids = Internal.immutableCopyOf("answer_ids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportAnswer) == true) goto L8;
        return false;
    L8:
        ReportAnswer r6 = (ReportAnswer) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.question_id, r6.question_id) == false) goto L15;
        if (this.answer_ids.equals(r6.answer_ids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.question_id;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.answer_ids.hashCode();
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
        r0.question_id = this.question_id.intValue();
        r0.answer_ids = Internal.copyOf(this.answer_ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
