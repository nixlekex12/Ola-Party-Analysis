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
public final class GetFlyQuickEntryInfoRes extends AndroidMessage<GetFlyQuickEntryInfoRes, Builder> {
    public static final ProtoAdapter<GetFlyQuickEntryInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFlyQuickEntryInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_OPEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> gift_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean open;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetFlyQuickEntryInfoRes, Builder> {
        public List<Long> gift_ids;
        public boolean open;
        public Result result;

        public Builder() {
            this.gift_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFlyQuickEntryInfoRes build() {
            return new GetFlyQuickEntryInfoRes(this.result, this.gift_ids, Boolean.valueOf(this.open), super.buildUnknownFields());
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
        ProtoAdapter<GetFlyQuickEntryInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetFlyQuickEntryInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN = Boolean.FALSE;
    }

    public GetFlyQuickEntryInfoRes(Result r2, List<Long> r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetFlyQuickEntryInfoRes(Result r2, List<Long> r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.gift_ids = Internal.immutableCopyOf("gift_ids", r3);
        this.open = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFlyQuickEntryInfoRes) == true) goto L8;
        return false;
    L8:
        GetFlyQuickEntryInfoRes r6 = (GetFlyQuickEntryInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.gift_ids.equals(r6.gift_ids) == false) goto L17;
        if (Internal.equals(this.open, r6.open) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.gift_ids.hashCode()) * 37;
        Boolean r6 = this.open;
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
        r0.gift_ids = Internal.copyOf(this.gift_ids);
        r0.open = this.open.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
