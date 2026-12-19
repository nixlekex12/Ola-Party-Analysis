package net.ihago.money.api.medal;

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
public final class GetMedalsRes extends AndroidMessage<GetMedalsRes, Builder> {
    public static final ProtoAdapter<GetMedalsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMedalsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 11)
    public final List<Integer> ids;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMedalsRes, Builder> {
        public List<Integer> ids;
        public Result result;

        public Builder() {
            this.ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMedalsRes build() {
            return new GetMedalsRes(this.result, this.ids, super.buildUnknownFields());
        }

        public Builder ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.ids = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMedalsRes> r0 = ProtoAdapter.newMessageAdapter(GetMedalsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetMedalsRes(Result r2, List<Integer> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetMedalsRes(Result r2, List<Integer> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.ids = Internal.immutableCopyOf("ids", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMedalsRes) == true) goto L8;
        return false;
    L8:
        GetMedalsRes r6 = (GetMedalsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.ids.equals(r6.ids) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.ids.hashCode();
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
        r0.ids = Internal.copyOf(this.ids);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
