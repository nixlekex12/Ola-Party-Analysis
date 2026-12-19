package net.ihago.money.api.hitbymouth;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGameConfigRes extends AndroidMessage<GetGameConfigRes, Builder> {
    public static final ProtoAdapter<GetGameConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameConfigRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.hitbymouth.NumberConfig#ADAPTER", tag = 10)
    public final NumberConfig number;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.hitbymouth.WordConfig#ADAPTER", tag = 11)
    public final WordConfig word;

    public static final class Builder extends Message.Builder<GetGameConfigRes, Builder> {
        public NumberConfig number;
        public Result result;
        public WordConfig word;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameConfigRes build() {
            return new GetGameConfigRes(this.result, this.number, this.word, super.buildUnknownFields());
        }

        public Builder number(NumberConfig r1) {
            this.number = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder word(WordConfig r1) {
            this.word = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetGameConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGameConfigRes(Result r2, NumberConfig r3, WordConfig r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGameConfigRes(Result r2, NumberConfig r3, WordConfig r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.number = r3;
        this.word = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameConfigRes) == true) goto L8;
        return false;
    L8:
        GetGameConfigRes r6 = (GetGameConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.number, r6.number) == false) goto L17;
        if (Internal.equals(this.word, r6.word) == false) goto L17;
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
        NumberConfig r6 = this.number;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        WordConfig r9 = this.word;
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
        r0.number = this.number;
        r0.word = this.word;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
