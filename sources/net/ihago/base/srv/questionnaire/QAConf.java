package net.ihago.base.srv.questionnaire;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class QAConf extends AndroidMessage<QAConf, Builder> {
    public static final ProtoAdapter<QAConf> ADAPTER = null;
    public static final Parcelable.Creator<QAConf> CREATOR = null;
    public static final String DEFAULT_Q_NUM = "";
    public static final String DEFAULT_REMARK = "";
    public static final Boolean DEFAULT_REQUIRED = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.srv.questionnaire.Answer#ADAPTER", tag = 5)
    public final Answer answer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String q_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String remark;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean required;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    public static final class Builder extends Message.Builder<QAConf, Builder> {
        public Answer answer;
        public String q_num;
        public String remark;
        public boolean required;
        public String title;

        public Builder() {
        }

        public Builder answer(Answer r1) {
            this.answer = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QAConf build() {
            return new QAConf(this.q_num, this.title, Boolean.valueOf(this.required), this.remark, this.answer, super.buildUnknownFields());
        }

        public Builder q_num(String r1) {
            this.q_num = r1;
            return this;
        }

        public Builder remark(String r1) {
            this.remark = r1;
            return this;
        }

        public Builder required(Boolean r1) {
            this.required = r1.booleanValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QAConf> r0 = ProtoAdapter.newMessageAdapter(QAConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REQUIRED = Boolean.FALSE;
    }

    public QAConf(String r8, String r9, Boolean r10, String r11, Answer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public QAConf(String r2, String r3, Boolean r4, String r5, Answer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.q_num = r2;
        this.title = r3;
        this.required = r4;
        this.remark = r5;
        this.answer = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QAConf) == true) goto L8;
        return false;
    L8:
        QAConf r6 = (QAConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.q_num, r6.q_num) == false) goto L21;
        if (Internal.equals(this.title, r6.title) == false) goto L21;
        if (Internal.equals(this.required, r6.required) == false) goto L21;
        if (Internal.equals(this.remark, r6.remark) == false) goto L21;
        if (Internal.equals(this.answer, r6.answer) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.q_num;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.required;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.remark;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Answer r15 = this.answer;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.q_num = this.q_num;
        r0.title = this.title;
        r0.required = this.required.booleanValue();
        r0.remark = this.remark;
        r0.answer = this.answer;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
