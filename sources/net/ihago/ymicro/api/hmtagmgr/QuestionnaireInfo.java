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
public final class QuestionnaireInfo extends AndroidMessage<QuestionnaireInfo, Builder> {
    public static final ProtoAdapter<QuestionnaireInfo> ADAPTER = null;
    public static final Parcelable.Creator<QuestionnaireInfo> CREATOR = null;
    public static final Integer DEFAULT_ID = null;
    public static final Boolean DEFAULT_MULTIPLE_CHOICE = null;
    public static final String DEFAULT_QUESTION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.hmtagmgr.AnswerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<AnswerInfo> answers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean multiple_choice;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String question;

    public static final class Builder extends Message.Builder<QuestionnaireInfo, Builder> {
        public List<AnswerInfo> answers;
        public int id;
        public boolean multiple_choice;
        public String question;

        public Builder() {
            this.answers = Internal.newMutableList();
        }

        public Builder answers(List<AnswerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.answers = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QuestionnaireInfo build() {
            return new QuestionnaireInfo(Integer.valueOf(this.id), this.question, this.answers, Boolean.valueOf(this.multiple_choice), super.buildUnknownFields());
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder multiple_choice(Boolean r1) {
            this.multiple_choice = r1.booleanValue();
            return this;
        }

        public Builder question(String r1) {
            this.question = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QuestionnaireInfo> r0 = ProtoAdapter.newMessageAdapter(QuestionnaireInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_MULTIPLE_CHOICE = Boolean.FALSE;
    }

    public QuestionnaireInfo(Integer r7, String r8, List<AnswerInfo> r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public QuestionnaireInfo(Integer r2, String r3, List<AnswerInfo> r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.id = r2;
        this.question = r3;
        this.answers = Internal.immutableCopyOf("answers", r4);
        this.multiple_choice = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QuestionnaireInfo) == true) goto L8;
        return false;
    L8:
        QuestionnaireInfo r6 = (QuestionnaireInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        if (Internal.equals(this.question, r6.question) == false) goto L19;
        if (this.answers.equals(r6.answers) == false) goto L19;
        if (Internal.equals(this.multiple_choice, r6.multiple_choice) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.question;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.answers.hashCode()) * 37;
        Boolean r9 = this.multiple_choice;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.intValue();
        r0.question = this.question;
        r0.answers = Internal.copyOf(this.answers);
        r0.multiple_choice = this.multiple_choice.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
