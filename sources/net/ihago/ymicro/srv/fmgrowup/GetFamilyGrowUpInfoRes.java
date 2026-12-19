package net.ihago.ymicro.srv.fmgrowup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyGrowUpInfoRes extends AndroidMessage<GetFamilyGrowUpInfoRes, Builder> {
    public static final ProtoAdapter<GetFamilyGrowUpInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyGrowUpInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_OFFICIAL = null;
    public static final Boolean DEFAULT_IS_SHOW = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.ymicro.srv.fmgrowup.GrowUpInfo#ADAPTER", tag = 10)
    public final GrowUpInfo growup_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_official;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean is_show;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFamilyGrowUpInfoRes, Builder> {
        public GrowUpInfo growup_info;
        public boolean is_official;
        public boolean is_show;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyGrowUpInfoRes build() {
            return new GetFamilyGrowUpInfoRes(this.result, this.growup_info, Boolean.valueOf(this.is_official), Boolean.valueOf(this.is_show), super.buildUnknownFields());
        }

        public Builder growup_info(GrowUpInfo r1) {
            this.growup_info = r1;
            return this;
        }

        public Builder is_official(Boolean r1) {
            this.is_official = r1.booleanValue();
            return this;
        }

        public Builder is_show(Boolean r1) {
            this.is_show = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyGrowUpInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyGrowUpInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_OFFICIAL = r1;
        DEFAULT_IS_SHOW = r1;
    }

    public GetFamilyGrowUpInfoRes(Result r7, GrowUpInfo r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetFamilyGrowUpInfoRes(Result r2, GrowUpInfo r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.growup_info = r3;
        this.is_official = r4;
        this.is_show = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyGrowUpInfoRes) == true) goto L8;
        return false;
    L8:
        GetFamilyGrowUpInfoRes r6 = (GetFamilyGrowUpInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.growup_info, r6.growup_info) == false) goto L19;
        if (Internal.equals(this.is_official, r6.is_official) == false) goto L19;
        if (Internal.equals(this.is_show, r6.is_show) == false) goto L19;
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
        GrowUpInfo r6 = this.growup_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_official;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_show;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.growup_info = this.growup_info;
        r0.is_official = this.is_official.booleanValue();
        r0.is_show = this.is_show.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
