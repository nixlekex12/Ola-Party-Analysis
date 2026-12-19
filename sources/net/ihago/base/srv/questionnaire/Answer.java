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
public final class Answer extends AndroidMessage<Answer, Builder> {
    public static final ProtoAdapter<Answer> ADAPTER = null;
    public static final Parcelable.Creator<Answer> CREATOR = null;
    public static final Integer DEFAULT_A_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer a_type;

    @WireField(adapter = "net.ihago.base.srv.questionnaire.Select#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Select> select;

    public static final class Builder extends Message.Builder<Answer, Builder> {
        public int a_type;
        public List<Select> select;

        public Builder() {
            this.select = Internal.newMutableList();
        }

        public Builder a_type(Integer r1) {
            this.a_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Answer build() {
            return new Answer(Integer.valueOf(this.a_type), this.select, super.buildUnknownFields());
        }

        public Builder select(List<Select> r1) {
            Internal.checkElementsNotNull(r1);
            this.select = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Answer> r0 = ProtoAdapter.newMessageAdapter(Answer.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_A_TYPE = 0;
    }

    public Answer(Integer r2, List<Select> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Answer(Integer r2, List<Select> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.a_type = r2;
        this.select = Internal.immutableCopyOf("select", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Answer) == true) goto L8;
        return false;
    L8:
        Answer r6 = (Answer) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.a_type, r6.a_type) == false) goto L15;
        if (this.select.equals(r6.select) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.a_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.select.hashCode();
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
        r0.a_type = this.a_type.intValue();
        r0.select = Internal.copyOf(this.select);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
