package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetCustomizedBackgroundImageInvalidRes extends AndroidMessage<SetCustomizedBackgroundImageInvalidRes, Builder> {
    public static final ProtoAdapter<SetCustomizedBackgroundImageInvalidRes> ADAPTER = null;
    public static final Parcelable.Creator<SetCustomizedBackgroundImageInvalidRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<SetCustomizedBackgroundImageInvalidRes, Builder> {
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetCustomizedBackgroundImageInvalidRes build() {
            return new SetCustomizedBackgroundImageInvalidRes(this.result, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetCustomizedBackgroundImageInvalidRes> r0 = ProtoAdapter.newMessageAdapter(SetCustomizedBackgroundImageInvalidRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SetCustomizedBackgroundImageInvalidRes(Result r2) {
        this(r2, ByteString.EMPTY);
    }

    public SetCustomizedBackgroundImageInvalidRes(Result r2, ByteString r3) {
        super(ADAPTER, r3);
        this.result = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetCustomizedBackgroundImageInvalidRes) == true) goto L8;
        return false;
    L8:
        SetCustomizedBackgroundImageInvalidRes r6 = (SetCustomizedBackgroundImageInvalidRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L13;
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
        int r4 = r1 + r3;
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
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
