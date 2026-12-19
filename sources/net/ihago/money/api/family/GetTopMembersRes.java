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
public final class GetTopMembersRes extends AndroidMessage<GetTopMembersRes, Builder> {
    public static final ProtoAdapter<GetTopMembersRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTopMembersRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.FamilyContribDetail#ADAPTER", tag = 3)
    public final FamilyContribDetail my_detail;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.family.FamilyContribDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FamilyContribDetail> top_infos;

    public static final class Builder extends Message.Builder<GetTopMembersRes, Builder> {
        public FamilyContribDetail my_detail;
        public Result result;
        public List<FamilyContribDetail> top_infos;

        public Builder() {
            this.top_infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTopMembersRes build() {
            return new GetTopMembersRes(this.result, this.top_infos, this.my_detail, super.buildUnknownFields());
        }

        public Builder my_detail(FamilyContribDetail r1) {
            this.my_detail = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder top_infos(List<FamilyContribDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetTopMembersRes> r0 = ProtoAdapter.newMessageAdapter(GetTopMembersRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetTopMembersRes(Result r2, List<FamilyContribDetail> r3, FamilyContribDetail r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetTopMembersRes(Result r2, List<FamilyContribDetail> r3, FamilyContribDetail r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.top_infos = Internal.immutableCopyOf("top_infos", r3);
        this.my_detail = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTopMembersRes) == true) goto L8;
        return false;
    L8:
        GetTopMembersRes r6 = (GetTopMembersRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.top_infos.equals(r6.top_infos) == false) goto L17;
        if (Internal.equals(this.my_detail, r6.my_detail) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.top_infos.hashCode()) * 37;
        FamilyContribDetail r6 = this.my_detail;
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
        r0.top_infos = Internal.copyOf(this.top_infos);
        r0.my_detail = this.my_detail;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
