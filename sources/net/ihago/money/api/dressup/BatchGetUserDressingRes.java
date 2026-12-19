package net.ihago.money.api.dressup;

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
public final class BatchGetUserDressingRes extends AndroidMessage<BatchGetUserDressingRes, Builder> {
    public static final ProtoAdapter<BatchGetUserDressingRes> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetUserDressingRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.dressup.UserDressing#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserDressing> user_dressings;

    public static final class Builder extends Message.Builder<BatchGetUserDressingRes, Builder> {
        public Result result;
        public List<UserDressing> user_dressings;

        public Builder() {
            this.user_dressings = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetUserDressingRes build() {
            return new BatchGetUserDressingRes(this.result, this.user_dressings, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder user_dressings(List<UserDressing> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_dressings = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetUserDressingRes> r0 = ProtoAdapter.newMessageAdapter(BatchGetUserDressingRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetUserDressingRes(Result r2, List<UserDressing> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetUserDressingRes(Result r2, List<UserDressing> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.user_dressings = Internal.immutableCopyOf("user_dressings", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetUserDressingRes) == true) goto L8;
        return false;
    L8:
        BatchGetUserDressingRes r6 = (BatchGetUserDressingRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.user_dressings.equals(r6.user_dressings) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.user_dressings.hashCode();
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
        r0.user_dressings = Internal.copyOf(this.user_dressings);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
