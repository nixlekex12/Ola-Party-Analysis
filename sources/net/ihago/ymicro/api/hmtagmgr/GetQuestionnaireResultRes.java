package net.ihago.ymicro.api.hmtagmgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetQuestionnaireResultRes extends AndroidMessage<GetQuestionnaireResultRes, Builder> {
    public static final ProtoAdapter<GetQuestionnaireResultRes> ADAPTER = null;
    public static final Parcelable.Creator<GetQuestionnaireResultRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_FINISHED = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean has_finished;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.ymicro.api.hmtagmgr.TagInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<TagInfo> tags;

    public static final class Builder extends Message.Builder<GetQuestionnaireResultRes, Builder> {
        public boolean has_finished;
        public Result result;
        public List<TagInfo> tags;

        public Builder() {
            this.tags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetQuestionnaireResultRes build() {
            return new GetQuestionnaireResultRes(this.result, Boolean.valueOf(this.has_finished), this.tags, super.buildUnknownFields());
        }

        public Builder has_finished(Boolean r1) {
            this.has_finished = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tags(List<TagInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetQuestionnaireResultRes> r0 = ProtoAdapter.newMessageAdapter(GetQuestionnaireResultRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_FINISHED = Boolean.FALSE;
    }

    public GetQuestionnaireResultRes(Result r2, Boolean r3, List<TagInfo> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetQuestionnaireResultRes(Result r2, Boolean r3, List<TagInfo> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.has_finished = r3;
        this.tags = Internal.immutableCopyOf("tags", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetQuestionnaireResultRes) == true) goto L8;
        return false;
    L8:
        GetQuestionnaireResultRes r6 = (GetQuestionnaireResultRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.has_finished, r6.has_finished) == false) goto L17;
        if (this.tags.equals(r6.tags) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.has_finished;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.tags.hashCode();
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
        r0.result = this.result;
        r0.has_finished = this.has_finished.booleanValue();
        r0.tags = Internal.copyOf(this.tags);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
