package net.ihago.base.api.redpoint;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PullRedPointsRsp extends AndroidMessage<PullRedPointsRsp, Builder> {
    public static final ProtoAdapter<PullRedPointsRsp> ADAPTER = null;
    public static final Parcelable.Creator<PullRedPointsRsp> CREATOR = null;
    public static final Boolean DEFAULT_IS_BLANK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean is_blank;

    @WireField(adapter = "net.ihago.base.api.redpoint.RedPointInfo#ADAPTER", tag = 2)
    public final RedPointInfo red_point;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<PullRedPointsRsp, Builder> {
        public boolean is_blank;
        public RedPointInfo red_point;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullRedPointsRsp build() {
            return new PullRedPointsRsp(this.result, this.red_point, Boolean.valueOf(this.is_blank), super.buildUnknownFields());
        }

        public Builder is_blank(Boolean r1) {
            this.is_blank = r1.booleanValue();
            return this;
        }

        public Builder red_point(RedPointInfo r1) {
            this.red_point = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PullRedPointsRsp> r0 = ProtoAdapter.newMessageAdapter(PullRedPointsRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_BLANK = Boolean.FALSE;
    }

    public PullRedPointsRsp(Result r2, RedPointInfo r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PullRedPointsRsp(Result r2, RedPointInfo r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.red_point = r3;
        this.is_blank = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullRedPointsRsp) == true) goto L8;
        return false;
    L8:
        PullRedPointsRsp r6 = (PullRedPointsRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.red_point, r6.red_point) == false) goto L17;
        if (Internal.equals(this.is_blank, r6.is_blank) == false) goto L17;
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
        RedPointInfo r6 = this.red_point;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_blank;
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
        r0.red_point = this.red_point;
        r0.is_blank = this.is_blank.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
