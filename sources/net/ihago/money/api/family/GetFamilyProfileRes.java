package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import java.util.Map;
import moneycom.yy.hiyo.proto.User;
import net.ihago.recommend.api.family.Label;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyProfileRes extends AndroidMessage<GetFamilyProfileRes, Builder> {
    public static final ProtoAdapter<GetFamilyProfileRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyProfileRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Map<Integer, Boolean> family_functions;

    @WireField(adapter = "net.ihago.money.api.family.FamilyLvInfo#ADAPTER", tag = 2)
    public final FamilyLvInfo family_info;

    @WireField(adapter = "net.ihago.recommend.api.family.Label#ADAPTER", label = WireField.Label.REPEATED, tag = 9)
    public final List<Label> family_labels;

    @WireField(adapter = "moneycom.yy.hiyo.proto.User#ADAPTER", tag = 8)
    public final User owner_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.family.FamilyContribDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<FamilyContribDetail> top_infos;

    public static final class Builder extends Message.Builder<GetFamilyProfileRes, Builder> {
        public Map<Integer, Boolean> family_functions;
        public FamilyLvInfo family_info;
        public List<Label> family_labels;
        public User owner_info;
        public Result result;
        public List<FamilyContribDetail> top_infos;

        public Builder() {
            this.top_infos = Internal.newMutableList();
            this.family_labels = Internal.newMutableList();
            this.family_functions = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyProfileRes build() {
            return new GetFamilyProfileRes(this.result, this.family_info, this.top_infos, this.owner_info, this.family_labels, this.family_functions, super.buildUnknownFields());
        }

        public Builder family_functions(Map<Integer, Boolean> r1) {
            Internal.checkElementsNotNull(r1);
            this.family_functions = r1;
            return this;
        }

        public Builder family_info(FamilyLvInfo r1) {
            this.family_info = r1;
            return this;
        }

        public Builder family_labels(List<Label> r1) {
            Internal.checkElementsNotNull(r1);
            this.family_labels = r1;
            return this;
        }

        public Builder owner_info(User r1) {
            this.owner_info = r1;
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
        ProtoAdapter<GetFamilyProfileRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyProfileRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetFamilyProfileRes(Result r9, FamilyLvInfo r10, List<FamilyContribDetail> r11, User r12, List<Label> r13, Map<Integer, Boolean> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetFamilyProfileRes(Result r2, FamilyLvInfo r3, List<FamilyContribDetail> r4, User r5, List<Label> r6, Map<Integer, Boolean> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.family_info = r3;
        this.top_infos = Internal.immutableCopyOf("top_infos", r4);
        this.owner_info = r5;
        this.family_labels = Internal.immutableCopyOf("family_labels", r6);
        this.family_functions = Internal.immutableCopyOf("family_functions", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyProfileRes) == true) goto L8;
        return false;
    L8:
        GetFamilyProfileRes r6 = (GetFamilyProfileRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.family_info, r6.family_info) == false) goto L23;
        if (this.top_infos.equals(r6.top_infos) == false) goto L23;
        if (Internal.equals(this.owner_info, r6.owner_info) == false) goto L23;
        if (this.family_labels.equals(r6.family_labels) == false) goto L23;
        if (this.family_functions.equals(r6.family_functions) == false) goto L23;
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
        FamilyLvInfo r6 = this.family_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.top_infos.hashCode()) * 37;
        User r9 = this.owner_info;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((((r8 + r3) * 37) + this.family_labels.hashCode()) * 37) + this.family_functions.hashCode();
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
        r0.family_info = this.family_info;
        r0.top_infos = Internal.copyOf(this.top_infos);
        r0.owner_info = this.owner_info;
        r0.family_labels = Internal.copyOf(this.family_labels);
        r0.family_functions = Internal.copyOf(this.family_functions);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
