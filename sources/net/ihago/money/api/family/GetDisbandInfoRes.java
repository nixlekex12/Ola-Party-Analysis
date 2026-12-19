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
public final class GetDisbandInfoRes extends AndroidMessage<GetDisbandInfoRes, Builder> {
    public static final ProtoAdapter<GetDisbandInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetDisbandInfoRes> CREATOR = null;
    public static final Integer DEFAULT_CONDITION_TYPE = null;
    public static final Boolean DEFAULT_OPEN_DISBAND = null;
    public static final Boolean DEFAULT_WILL_DISBAND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer condition_type;

    @WireField(adapter = "net.ihago.money.api.family.RequirementInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<RequirementInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean open_disband;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean will_disband;

    public static final class Builder extends Message.Builder<GetDisbandInfoRes, Builder> {
        public int condition_type;
        public List<RequirementInfo> infos;
        public boolean open_disband;
        public Result result;
        public boolean will_disband;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetDisbandInfoRes build() {
            return new GetDisbandInfoRes(this.result, Boolean.valueOf(this.open_disband), Boolean.valueOf(this.will_disband), Integer.valueOf(this.condition_type), this.infos, super.buildUnknownFields());
        }

        public Builder condition_type(Integer r1) {
            this.condition_type = r1.intValue();
            return this;
        }

        public Builder infos(List<RequirementInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder open_disband(Boolean r1) {
            this.open_disband = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder will_disband(Boolean r1) {
            this.will_disband = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetDisbandInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetDisbandInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_OPEN_DISBAND = r1;
        DEFAULT_WILL_DISBAND = r1;
        DEFAULT_CONDITION_TYPE = 0;
    }

    public GetDisbandInfoRes(Result r8, Boolean r9, Boolean r10, Integer r11, List<RequirementInfo> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetDisbandInfoRes(Result r2, Boolean r3, Boolean r4, Integer r5, List<RequirementInfo> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.open_disband = r3;
        this.will_disband = r4;
        this.condition_type = r5;
        this.infos = Internal.immutableCopyOf("infos", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetDisbandInfoRes) == true) goto L8;
        return false;
    L8:
        GetDisbandInfoRes r6 = (GetDisbandInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.open_disband, r6.open_disband) == false) goto L21;
        if (Internal.equals(this.will_disband, r6.will_disband) == false) goto L21;
        if (Internal.equals(this.condition_type, r6.condition_type) == false) goto L21;
        if (this.infos.equals(r6.infos) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.open_disband;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.will_disband;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.condition_type;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.infos.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.open_disband = this.open_disband.booleanValue();
        r0.will_disband = this.will_disband.booleanValue();
        r0.condition_type = this.condition_type.intValue();
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
