package net.ihago.act.api.luckygift;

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
public final class GetPropLevelsRes extends AndroidMessage<GetPropLevelsRes, Builder> {
    public static final ProtoAdapter<GetPropLevelsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPropLevelsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.act.api.luckygift.PropLevel#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<PropLevel> prop_levels;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPropLevelsRes, Builder> {
        public List<PropLevel> prop_levels;
        public Result result;

        public Builder() {
            this.prop_levels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPropLevelsRes build() {
            return new GetPropLevelsRes(this.result, this.prop_levels, super.buildUnknownFields());
        }

        public Builder prop_levels(List<PropLevel> r1) {
            Internal.checkElementsNotNull(r1);
            this.prop_levels = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPropLevelsRes> r0 = ProtoAdapter.newMessageAdapter(GetPropLevelsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetPropLevelsRes(Result r2, List<PropLevel> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetPropLevelsRes(Result r2, List<PropLevel> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.prop_levels = Internal.immutableCopyOf("prop_levels", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPropLevelsRes) == true) goto L8;
        return false;
    L8:
        GetPropLevelsRes r6 = (GetPropLevelsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.prop_levels.equals(r6.prop_levels) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.prop_levels.hashCode();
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
        r0.prop_levels = Internal.copyOf(this.prop_levels);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
