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
public final class GetUserTwoWayMatchHistoryRes extends AndroidMessage<GetUserTwoWayMatchHistoryRes, Builder> {
    public static final ProtoAdapter<GetUserTwoWayMatchHistoryRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserTwoWayMatchHistoryRes> CREATOR = null;
    public static final Long DEFAULT_CURSOR_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long cursor_time;

    @WireField(adapter = "net.ihago.ymicro.api.hmmatch.MatchHistoryItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<MatchHistoryItem> list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserTwoWayMatchHistoryRes, Builder> {
        public long cursor_time;
        public List<MatchHistoryItem> list;
        public Result result;

        public Builder() {
            this.list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserTwoWayMatchHistoryRes build() {
            return new GetUserTwoWayMatchHistoryRes(this.result, this.list, Long.valueOf(this.cursor_time), super.buildUnknownFields());
        }

        public Builder cursor_time(Long r3) {
            this.cursor_time = r3.longValue();
            return this;
        }

        public Builder list(List<MatchHistoryItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserTwoWayMatchHistoryRes> r0 = ProtoAdapter.newMessageAdapter(GetUserTwoWayMatchHistoryRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CURSOR_TIME = 0L;
    }

    public GetUserTwoWayMatchHistoryRes(Result r2, List<MatchHistoryItem> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUserTwoWayMatchHistoryRes(Result r2, List<MatchHistoryItem> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.list = Internal.immutableCopyOf("list", r3);
        this.cursor_time = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserTwoWayMatchHistoryRes) == true) goto L8;
        return false;
    L8:
        GetUserTwoWayMatchHistoryRes r6 = (GetUserTwoWayMatchHistoryRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.list.equals(r6.list) == false) goto L17;
        if (Internal.equals(this.cursor_time, r6.cursor_time) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.list.hashCode()) * 37;
        Long r6 = this.cursor_time;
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
        r0.result = this.result;
        r0.list = Internal.copyOf(this.list);
        r0.cursor_time = this.cursor_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
