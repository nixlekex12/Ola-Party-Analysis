package net.ihago.money.api.family;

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
public final class GetWeekTopFamiliesRes extends AndroidMessage<GetWeekTopFamiliesRes, Builder> {
    public static final ProtoAdapter<GetWeekTopFamiliesRes> ADAPTER = null;
    public static final Parcelable.Creator<GetWeekTopFamiliesRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.family.FamilyLvInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FamilyLvInfo> top_infos;

    public static final class Builder extends Message.Builder<GetWeekTopFamiliesRes, Builder> {
        public Result result;
        public List<FamilyLvInfo> top_infos;

        public Builder() {
            this.top_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetWeekTopFamiliesRes build() {
            return new GetWeekTopFamiliesRes(this.result, this.top_infos, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder top_infos(List<FamilyLvInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetWeekTopFamiliesRes> r0 = ProtoAdapter.newMessageAdapter(GetWeekTopFamiliesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetWeekTopFamiliesRes(Result r2, List<FamilyLvInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetWeekTopFamiliesRes(Result r2, List<FamilyLvInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.top_infos = Internal.immutableCopyOf("top_infos", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetWeekTopFamiliesRes) == true) goto L8;
        return false;
    L8:
        GetWeekTopFamiliesRes r6 = (GetWeekTopFamiliesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (this.top_infos.equals(r6.top_infos) == false) goto L15;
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
        int r4 = ((r1 + r3) * 37) + this.top_infos.hashCode();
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
        r0.top_infos = Internal.copyOf(this.top_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
