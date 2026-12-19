package net.ihago.activity.srv.mpl;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IsMplValidRes extends AndroidMessage<IsMplValidRes, Builder> {
    public static final ProtoAdapter<IsMplValidRes> ADAPTER = null;
    public static final Parcelable.Creator<IsMplValidRes> CREATOR = null;
    public static final Integer DEFAULT_ACTIVITYERRCODE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer activityErrCode;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<IsMplValidRes, Builder> {
        public int activityErrCode;
        public Result result;

        public Builder() {
        }

        public Builder activityErrCode(Integer r1) {
            this.activityErrCode = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IsMplValidRes build() {
            return new IsMplValidRes(this.result, Integer.valueOf(this.activityErrCode), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IsMplValidRes> r0 = ProtoAdapter.newMessageAdapter(IsMplValidRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACTIVITYERRCODE = 0;
    }

    public IsMplValidRes(Result r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public IsMplValidRes(Result r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.activityErrCode = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IsMplValidRes) == true) goto L8;
        return false;
    L8:
        IsMplValidRes r6 = (IsMplValidRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.activityErrCode, r6.activityErrCode) == false) goto L15;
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
        Integer r6 = this.activityErrCode;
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
        r0.activityErrCode = this.activityErrCode.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
