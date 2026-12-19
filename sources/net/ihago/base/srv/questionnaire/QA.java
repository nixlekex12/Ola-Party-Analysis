package net.ihago.base.srv.questionnaire;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class QA extends AndroidMessage<QA, Builder> {
    public static final ProtoAdapter<QA> ADAPTER = null;
    public static final Parcelable.Creator<QA> CREATOR = null;
    public static final String DEFAULT_A = "";
    public static final String DEFAULT_Q_NUM = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String a;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String q_num;

    public static final class Builder extends Message.Builder<QA, Builder> {
        public String a;
        public String q_num;

        public Builder() {
        }

        public Builder a(String r1) {
            this.a = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public QA build() {
            return new QA(this.q_num, this.a, super.buildUnknownFields());
        }

        public Builder q_num(String r1) {
            this.q_num = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<QA> r0 = ProtoAdapter.newMessageAdapter(QA.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public QA(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public QA(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.q_num = r2;
        this.a = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof QA) == true) goto L8;
        return false;
    L8:
        QA r6 = (QA) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.q_num, r6.q_num) == false) goto L15;
        if (Internal.equals(this.a, r6.a) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.q_num;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.a;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.a = this.a;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
