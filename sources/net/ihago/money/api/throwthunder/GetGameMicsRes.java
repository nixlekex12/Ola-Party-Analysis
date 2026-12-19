package net.ihago.money.api.throwthunder;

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
public final class GetGameMicsRes extends AndroidMessage<GetGameMicsRes, Builder> {
    public static final ProtoAdapter<GetGameMicsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameMicsRes> CREATOR = null;
    public static final Boolean DEFAULT_STAND_UP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> mics;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean stand_up;

    public static final class Builder extends Message.Builder<GetGameMicsRes, Builder> {
        public List<Long> mics;
        public Result result;
        public boolean stand_up;

        public Builder() {
            this.mics = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameMicsRes build() {
            return new GetGameMicsRes(this.result, this.mics, Boolean.valueOf(this.stand_up), super.buildUnknownFields());
        }

        public Builder mics(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.mics = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder stand_up(Boolean r1) {
            this.stand_up = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameMicsRes> r0 = ProtoAdapter.newMessageAdapter(GetGameMicsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STAND_UP = Boolean.FALSE;
    }

    public GetGameMicsRes(Result r2, List<Long> r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGameMicsRes(Result r2, List<Long> r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.mics = Internal.immutableCopyOf("mics", r3);
        this.stand_up = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameMicsRes) == true) goto L8;
        return false;
    L8:
        GetGameMicsRes r6 = (GetGameMicsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.mics.equals(r6.mics) == false) goto L17;
        if (Internal.equals(this.stand_up, r6.stand_up) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.mics.hashCode()) * 37;
        Boolean r6 = this.stand_up;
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
        r0.mics = Internal.copyOf(this.mics);
        r0.stand_up = this.stand_up.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
