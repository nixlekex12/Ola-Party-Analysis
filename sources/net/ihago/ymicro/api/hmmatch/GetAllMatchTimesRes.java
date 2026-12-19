package net.ihago.ymicro.api.hmmatch;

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
public final class GetAllMatchTimesRes extends AndroidMessage<GetAllMatchTimesRes, Builder> {
    public static final ProtoAdapter<GetAllMatchTimesRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAllMatchTimesRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.MatchTimes#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<MatchTimes> match_times;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetAllMatchTimesRes, Builder> {
        public List<MatchTimes> match_times;
        public Result result;

        public Builder() {
            this.match_times = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAllMatchTimesRes build() {
            return new GetAllMatchTimesRes(this.result, this.match_times, super.buildUnknownFields());
        }

        public Builder match_times(List<MatchTimes> r1) {
            Internal.checkElementsNotNull(r1);
            this.match_times = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetAllMatchTimesRes> r0 = ProtoAdapter.newMessageAdapter(GetAllMatchTimesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetAllMatchTimesRes(Result r2, List<MatchTimes> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetAllMatchTimesRes(Result r2, List<MatchTimes> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.match_times = Internal.immutableCopyOf("match_times", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAllMatchTimesRes) == true) goto L8;
        return false;
    L8:
        GetAllMatchTimesRes r6 = (GetAllMatchTimesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.match_times.equals(r6.match_times) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.match_times.hashCode();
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
        r0.match_times = Internal.copyOf(this.match_times);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
