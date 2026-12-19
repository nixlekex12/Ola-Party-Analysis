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
public final class GetMemberLabelRes extends AndroidMessage<GetMemberLabelRes, Builder> {
    public static final ProtoAdapter<GetMemberLabelRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMemberLabelRes> CREATOR = null;
    public static final Boolean DEFAULT_CAN_SET = null;
    public static final Long DEFAULT_DAY_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean can_set;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long day_limit;

    @WireField(adapter = "net.ihago.money.api.family.MemberLabel#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<MemberLabel> member_labels;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetMemberLabelRes, Builder> {
        public boolean can_set;
        public long day_limit;
        public List<MemberLabel> member_labels;
        public Result result;

        public Builder() {
            this.member_labels = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMemberLabelRes build() {
            return new GetMemberLabelRes(this.result, Boolean.valueOf(this.can_set), this.member_labels, Long.valueOf(this.day_limit), super.buildUnknownFields());
        }

        public Builder can_set(Boolean r1) {
            this.can_set = r1.booleanValue();
            return this;
        }

        public Builder day_limit(Long r3) {
            this.day_limit = r3.longValue();
            return this;
        }

        public Builder member_labels(List<MemberLabel> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_labels = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetMemberLabelRes> r0 = ProtoAdapter.newMessageAdapter(GetMemberLabelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CAN_SET = Boolean.FALSE;
        DEFAULT_DAY_LIMIT = 0L;
    }

    public GetMemberLabelRes(Result r7, Boolean r8, List<MemberLabel> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetMemberLabelRes(Result r2, Boolean r3, List<MemberLabel> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.can_set = r3;
        this.member_labels = Internal.immutableCopyOf("member_labels", r4);
        this.day_limit = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMemberLabelRes) == true) goto L8;
        return false;
    L8:
        GetMemberLabelRes r6 = (GetMemberLabelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.can_set, r6.can_set) == false) goto L19;
        if (this.member_labels.equals(r6.member_labels) == false) goto L19;
        if (Internal.equals(this.day_limit, r6.day_limit) == false) goto L19;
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
        Boolean r6 = this.can_set;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.member_labels.hashCode()) * 37;
        Long r9 = this.day_limit;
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
        r0.can_set = this.can_set.booleanValue();
        r0.member_labels = Internal.copyOf(this.member_labels);
        r0.day_limit = this.day_limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
