package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class LikeRes extends AndroidMessage<LikeRes, Builder> {
    public static final ProtoAdapter<LikeRes> ADAPTER = null;
    public static final Parcelable.Creator<LikeRes> CREATOR = null;
    public static final Long DEFAULT_NUMS = null;
    public static final String DEFAULT_PID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long nums;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String pid;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<LikeRes, Builder> {
        public long nums;
        public String pid;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LikeRes build() {
            return new LikeRes(this.result, this.pid, Long.valueOf(this.nums), super.buildUnknownFields());
        }

        public Builder nums(Long r3) {
            this.nums = r3.longValue();
            return this;
        }

        public Builder pid(String r1) {
            this.pid = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LikeRes> r0 = ProtoAdapter.newMessageAdapter(LikeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NUMS = 0L;
    }

    public LikeRes(Result r2, String r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LikeRes(Result r2, String r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.pid = r3;
        this.nums = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LikeRes) == true) goto L8;
        return false;
    L8:
        LikeRes r6 = (LikeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.pid, r6.pid) == false) goto L17;
        if (Internal.equals(this.nums, r6.nums) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.pid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.nums;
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
        r0.result = this.result;
        r0.pid = this.pid;
        r0.nums = this.nums.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
