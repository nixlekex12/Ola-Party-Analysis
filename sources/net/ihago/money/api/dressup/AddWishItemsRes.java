package net.ihago.money.api.dressup;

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
public final class AddWishItemsRes extends AndroidMessage<AddWishItemsRes, Builder> {
    public static final ProtoAdapter<AddWishItemsRes> ADAPTER = null;
    public static final Parcelable.Creator<AddWishItemsRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.ItemResult#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ItemResult> fail_list;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.dressup.ItemResult#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<ItemResult> success_list;

    public static final class Builder extends Message.Builder<AddWishItemsRes, Builder> {
        public List<ItemResult> fail_list;
        public Result result;
        public List<ItemResult> success_list;

        public Builder() {
            this.success_list = Internal.newMutableList();
            this.fail_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AddWishItemsRes build() {
            return new AddWishItemsRes(this.result, this.success_list, this.fail_list, super.buildUnknownFields());
        }

        public Builder fail_list(List<ItemResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.fail_list = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder success_list(List<ItemResult> r1) {
            Internal.checkElementsNotNull(r1);
            this.success_list = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AddWishItemsRes> r0 = ProtoAdapter.newMessageAdapter(AddWishItemsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public AddWishItemsRes(Result r2, List<ItemResult> r3, List<ItemResult> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AddWishItemsRes(Result r2, List<ItemResult> r3, List<ItemResult> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.success_list = Internal.immutableCopyOf("success_list", r3);
        this.fail_list = Internal.immutableCopyOf("fail_list", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AddWishItemsRes) == true) goto L8;
        return false;
    L8:
        AddWishItemsRes r6 = (AddWishItemsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.success_list.equals(r6.success_list) == false) goto L17;
        if (this.fail_list.equals(r6.fail_list) == false) goto L17;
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
        int r4 = ((((r1 + r3) * 37) + this.success_list.hashCode()) * 37) + this.fail_list.hashCode();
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
        r0.success_list = Internal.copyOf(this.success_list);
        r0.fail_list = Internal.copyOf(this.fail_list);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
