package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetRes extends AndroidMessage<GetRes, Builder> {
    public static final ProtoAdapter<GetRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.base.api.entry.EntryConf#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<EntryConf> entries;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetRes, Builder> {
        public List<EntryConf> entries;
        public Result result;

        public Builder() {
            this.entries = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRes build() {
            return new GetRes(this.result, this.entries, super.buildUnknownFields());
        }

        public Builder entries(List<EntryConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.entries = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRes> r0 = ProtoAdapter.newMessageAdapter(GetRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRes(Result r2, List<EntryConf> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRes(Result r2, List<EntryConf> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.entries = Internal.immutableCopyOf("entries", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRes) == true) goto L8;
        return false;
    L8:
        GetRes r6 = (GetRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.entries.equals(r6.entries) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.entries.hashCode();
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
        r0.entries = Internal.copyOf(this.entries);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
