package net.ihago.ymicro.api.hmtagmgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AnswerInfo extends AndroidMessage<AnswerInfo, Builder> {
    public static final ProtoAdapter<AnswerInfo> ADAPTER = null;
    public static final Parcelable.Creator<AnswerInfo> CREATOR = null;
    public static final String DEFAULT_ANSWER = "";
    public static final String DEFAULT_ID = "";
    public static final Boolean DEFAULT_IS_EXCLUSIVE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String answer;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_exclusive;

    public static final class Builder extends Message.Builder<AnswerInfo, Builder> {
        public String answer;
        public String id;
        public boolean is_exclusive;

        public Builder() {
        }

        public Builder answer(String r1) {
            this.answer = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AnswerInfo build() {
            return new AnswerInfo(this.id, this.answer, Boolean.valueOf(this.is_exclusive), super.buildUnknownFields());
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder is_exclusive(Boolean r1) {
            this.is_exclusive = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AnswerInfo> r0 = ProtoAdapter.newMessageAdapter(AnswerInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_EXCLUSIVE = Boolean.FALSE;
    }

    public AnswerInfo(String r2, String r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AnswerInfo(String r2, String r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id = r2;
        this.answer = r3;
        this.is_exclusive = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AnswerInfo) == true) goto L8;
        return false;
    L8:
        AnswerInfo r6 = (AnswerInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (Internal.equals(this.answer, r6.answer) == false) goto L17;
        if (Internal.equals(this.is_exclusive, r6.is_exclusive) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.answer;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_exclusive;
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
        r0.id = this.id;
        r0.answer = this.answer;
        r0.is_exclusive = this.is_exclusive.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
