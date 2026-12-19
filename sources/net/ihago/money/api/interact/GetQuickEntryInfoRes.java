package net.ihago.money.api.interact;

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
public final class GetQuickEntryInfoRes extends AndroidMessage<GetQuickEntryInfoRes, Builder> {
    public static final ProtoAdapter<GetQuickEntryInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetQuickEntryInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_AB_TEST_FLAG = null;
    public static final Boolean DEFAULT_OPEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean ab_test_flag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> gift_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean open;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetQuickEntryInfoRes, Builder> {
        public boolean ab_test_flag;
        public List<Long> gift_ids;
        public boolean open;
        public Result result;

        public Builder() {
            this.gift_ids = Internal.newMutableList();
        }

        public Builder ab_test_flag(Boolean r1) {
            this.ab_test_flag = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetQuickEntryInfoRes build() {
            return new GetQuickEntryInfoRes(this.result, this.gift_ids, Boolean.valueOf(this.open), Boolean.valueOf(this.ab_test_flag), super.buildUnknownFields());
        }

        public Builder gift_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.gift_ids = r1;
            return this;
        }

        public Builder open(Boolean r1) {
            this.open = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetQuickEntryInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetQuickEntryInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_OPEN = r1;
        DEFAULT_AB_TEST_FLAG = r1;
    }

    public GetQuickEntryInfoRes(Result r7, List<Long> r8, Boolean r9, Boolean r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetQuickEntryInfoRes(Result r2, List<Long> r3, Boolean r4, Boolean r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.gift_ids = Internal.immutableCopyOf("gift_ids", r3);
        this.open = r4;
        this.ab_test_flag = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetQuickEntryInfoRes) == true) goto L8;
        return false;
    L8:
        GetQuickEntryInfoRes r6 = (GetQuickEntryInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.gift_ids.equals(r6.gift_ids) == false) goto L19;
        if (Internal.equals(this.open, r6.open) == false) goto L19;
        if (Internal.equals(this.ab_test_flag, r6.ab_test_flag) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.gift_ids.hashCode()) * 37;
        Boolean r6 = this.open;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.ab_test_flag;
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
        r0.gift_ids = Internal.copyOf(this.gift_ids);
        r0.open = this.open.booleanValue();
        r0.ab_test_flag = this.ab_test_flag.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
