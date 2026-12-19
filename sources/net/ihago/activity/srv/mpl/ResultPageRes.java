package net.ihago.activity.srv.mpl;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ResultPageRes extends AndroidMessage<ResultPageRes, Builder> {
    public static final ProtoAdapter<ResultPageRes> ADAPTER = null;
    public static final Parcelable.Creator<ResultPageRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.activity.srv.mpl.PkResult#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<PkResult> pkResult;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.activity.srv.mpl.SingleResult#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<SingleResult> singleResults;

    public static final class Builder extends Message.Builder<ResultPageRes, Builder> {
        public List<PkResult> pkResult;
        public Result result;
        public List<SingleResult> singleResults;

        public Builder() {
            this.singleResults = Internal.newMutableList();
            this.pkResult = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ResultPageRes build() {
            return new ResultPageRes(this.result, this.singleResults, this.pkResult, super.buildUnknownFields());
        }

        public Builder pkResult(List<PkResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.pkResult = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder singleResults(List<SingleResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.singleResults = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ResultPageRes> r0 = ProtoAdapter.newMessageAdapter(ResultPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ResultPageRes(Result r2, List<SingleResult> r3, List<PkResult> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ResultPageRes(Result r2, List<SingleResult> r3, List<PkResult> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.singleResults = Internal.immutableCopyOf("singleResults", r3);
        this.pkResult = Internal.immutableCopyOf("pkResult", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ResultPageRes) == true) goto L8;
        return false;
    L8:
        ResultPageRes r6 = (ResultPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.singleResults.equals(r6.singleResults) == false) goto L17;
        if (this.pkResult.equals(r6.pkResult) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.singleResults.hashCode()) * 37) + this.pkResult.hashCode();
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
        r0.result = this.result;
        r0.singleResults = Internal.copyOf(this.singleResults);
        r0.pkResult = Internal.copyOf(this.pkResult);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
