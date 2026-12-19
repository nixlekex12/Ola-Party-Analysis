package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTabRes extends AndroidMessage<GetTabRes, Builder> {
    public static final ProtoAdapter<GetTabRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTabRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.rrec.Tab#ADAPTER", tag = 2)
    public final Tab tab;

    @WireField(adapter = "net.ihago.room.api.rrec.V5Tab#ADAPTER", tag = 3)
    public final V5Tab v5_tab;

    public static final class Builder extends Message.Builder<GetTabRes, Builder> {
        public Result result;
        public Tab tab;
        public V5Tab v5_tab;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTabRes build() {
            return new GetTabRes(this.result, this.tab, this.v5_tab, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tab(Tab r1) {
            this.tab = r1;
            return this;
        }

        public Builder v5_tab(V5Tab r1) {
            this.v5_tab = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTabRes> r0 = ProtoAdapter.newMessageAdapter(GetTabRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTabRes(Result r2, Tab r3, V5Tab r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetTabRes(Result r2, Tab r3, V5Tab r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.tab = r3;
        this.v5_tab = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTabRes) == true) goto L8;
        return false;
    L8:
        GetTabRes r6 = (GetTabRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.tab, r6.tab) == false) goto L17;
        if (Internal.equals(this.v5_tab, r6.v5_tab) == false) goto L17;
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
        Tab r6 = this.tab;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        V5Tab r9 = this.v5_tab;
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
        r0.tab = this.tab;
        r0.v5_tab = this.v5_tab;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
